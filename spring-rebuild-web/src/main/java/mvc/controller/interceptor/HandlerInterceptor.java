package mvc.controller.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mvc.model.ModelAndView;

/**
 *
 * 【web 流程 · 第4/6/9步：拦截器】
 * 作用：定义三个回调：preHandle（第4步，调用处理器前）、postHandle（第6步，调用后、渲染前）、
 *      afterCompletion（第9步，最终收尾）；实现类由 XML 配置、容器实例化。
 */
public interface HandlerInterceptor {
    default boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        return true;
    }

    default void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
    }

    default void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
    }
}

