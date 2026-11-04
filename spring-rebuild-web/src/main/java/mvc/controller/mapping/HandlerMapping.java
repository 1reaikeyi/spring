package mvc.controller.mapping;

import jakarta.servlet.http.HttpServletRequest;
import mvc.controller.interceptor.HandlerExecutionChain;

/**

 *
 * 【web 流程 · 第3步：找处理器】
 * 作用：根据 request 找到对应的处理器，并包成 HandlerExecutionChain
 *      （含 HandlerMethod + 拦截器）返回给 DispatcherServlet。
 */
public interface HandlerMapping {

    /**
     * 根据请求返回处理器执行链对象。
     * @param request 请求对象
     * @return 处理器执行链对象
     * @throws Exception
     */
    HandlerExecutionChain getHandler(HttpServletRequest request) throws Exception;
}

