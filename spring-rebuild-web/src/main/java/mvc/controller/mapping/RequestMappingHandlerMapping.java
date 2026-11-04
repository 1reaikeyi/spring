package mvc.controller.mapping;

import jakarta.servlet.http.HttpServletRequest;
import mvc.annotion.Controller;
import mvc.annotion.RequestMapping;
import mvc.controller.handle.HandlerMethod;
import mvc.controller.interceptor.HandlerExecutionChain;
import mvc.controller.interceptor.HandlerInterceptor;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ClassName: web.RequestMappingHandlerMapping
 * Description: 处理器映射器，扫描 @Controller 中的 @RequestMapping 方法，建立 url -> HandlerMethod 映射
 *
 * 【web 流程 · 第3步：找处理器】
 * 作用：创建时反射扫描 @Controller/@RequestMapping 建立 url→HandlerMethod 映射表；
 *      getHandler() 按请求 url 查表，取出 HandlerMethod 并组装带拦截器的执行链返回。
 */
public class RequestMappingHandlerMapping implements HandlerMapping {

    /**
     * url -> 处理器方法
     */
    private final Map<String, HandlerMethod> handlerMethodMap = new HashMap<>();

    /**
     * 本次请求需要执行的拦截器
     */
    private final List<HandlerInterceptor> interceptors;

    public RequestMappingHandlerMapping(Map<String, Object> beans, List<HandlerInterceptor> interceptors) {
        this.interceptors = interceptors;
        initHandlerMethods(beans);
    }

    /**
     * 反射扫描容器中所有 @Controller 的 bean，读取方法上的 @RequestMapping，建立映射关系。
     * @param beans IoC 容器中已注册的 bean
     */
    private void initHandlerMethods(Map<String, Object> beans) {
        for (Object bean : beans.values()) {
            Class<?> clazz = bean.getClass();
            // 只处理被 @Controller 标注的处理器
            if (!clazz.isAnnotationPresent(Controller.class)) {
                continue;
            }
            // 类上的路径，例如 @RequestMapping("/user")
            String basePath = "";
            RequestMapping classMapping = clazz.getAnnotation(RequestMapping.class);
            if (classMapping != null && classMapping.value().length > 0) {
                basePath = classMapping.value()[0];
            }
            // 方法上的路径
            for (Method method : clazz.getDeclaredMethods()) {
                RequestMapping methodMapping = method.getAnnotation(RequestMapping.class);
                if (methodMapping == null) {
                    continue;
                }
                // 一个方法支持多个路径
                for (String path : methodMapping.value()) {
                    handlerMethodMap.put(basePath + path, new HandlerMethod(bean, method));
                }
            }
        }
    }

    @Override
    public HandlerExecutionChain getHandler(HttpServletRequest request) throws Exception {
        // 去掉上下文路径，得到映射表中使用的 url
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        if (contextPath != null && !contextPath.isEmpty()) {
            uri = uri.substring(contextPath.length());
        }
        HandlerMethod handlerMethod = handlerMethodMap.get(uri);
        if (handlerMethod == null) {
            return null;
        }
        // 处理器 + 拦截器 = 执行链
        return new HandlerExecutionChain(handlerMethod, interceptors);
    }
}
