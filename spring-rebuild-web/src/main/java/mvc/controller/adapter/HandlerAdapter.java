package mvc.controller.adapter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mvc.model.ModelAndView;

/**

 *
 * 【web 流程 · 第5步：执行处理器】
 * 作用：DispatcherServlet 不直接调用处理器，而是交给适配器；适配器负责反射调用目标方法，
 *      执行核心业务并返回 ModelAndView。新增处理器类型只需新增适配器，调度方无需改动。
 */
public interface HandlerAdapter {

    /**
     * 调用处理器方法（底层会真正的调用处理器方法，执行核心业务。）
     * @param request
     * @param response
     * @param handler
     * @return 数据和视图对象。
     * @throws Exception
     */
    ModelAndView handle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception;
}

