package mvc.controller.adapter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mvc.controller.handle.HandlerMethod;
import mvc.model.ModelAndView;
import mvc.model.ModelMap;

import java.lang.reflect.Method;

/**
 * ClassName: web.RequestMappingHandlerAdapter
 * Description: 处理器适配器，反射调用 @RequestMapping 方法并包装成 ModelAndView
 *
 * 【web 流程 · 第5步：执行处理器】
 * 作用：把 handler 还原为 HandlerMethod，取出 Controller 实例与目标方法，
 *      反射 invoke 执行并返回视图名，包装成 ModelAndView 交回 DispatcherServlet。
 */
public class RequestMappingHandlerAdapter implements HandlerAdapter {
    @Override
    public ModelAndView handle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 映射器返回的 handler 实际是 HandlerMethod
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        // Controller 实例
        Object bean = handlerMethod.getHandler();
        // 目标方法
        Method method = handlerMethod.getMethod();
        // 反射调用，返回值就是逻辑视图名
        Object viewName = method.invoke(bean);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setView(viewName);
        modelAndView.setModel(new ModelMap());
        return modelAndView;
    }
}
