package mvc.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mvc.context.WebApplication;
import mvc.controller.adapter.HandlerAdapter;
import mvc.controller.interceptor.HandlerExecutionChain;
import mvc.controller.mapping.HandlerMapping;
import mvc.controller.view.View;
import mvc.controller.view.ViewResolver;
import mvc.model.ModelAndView;

import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 *
 * 【web 流程 · 第1步：启动入口 / 全流程调度】
 * 作用：容器启动时 init() 读取 contextConfigLocation，创建 WebApplication 加载上下文（第2步）；
 *      请求到达后由 doDispatch() 依次调度第3~9步，是整个流程的中枢。
 */
public class DispatcherServlet extends HttpServlet {
    private static final String FILE_PREFIX = "classpath:";
    @Override
    public void init() throws ServletException {
        String contextConfigLocation = super.getServletConfig().getInitParameter("contextConfigLocation");
        if (contextConfigLocation.trim().startsWith(FILE_PREFIX)) {
            URL url = Thread.currentThread().getContextClassLoader().getResource(
                    contextConfigLocation.substring(FILE_PREFIX.length()));
            if(url == null){
                throw new ServletException("资源找不到：" + contextConfigLocation);
            }
            //解码，解决%xx乱码，指定UTF‑8编码
            String path = URLDecoder.decode(url.getPath(), StandardCharsets.UTF_8);
            System.out.println("path = " + path);
            WebApplication webApplication = new WebApplication(super.getServletContext(),path);
            this.getServletContext().setAttribute("webApplication", webApplication);
        }

    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doDispatch(req, resp);
    }

    /**
     * 处理请求的核心方法
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    private void doDispatch(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 第2步的产物：从 ServletContext 中取出启动时加载好的 WebApplication
        WebApplication webApplication = (WebApplication) getServletContext().getAttribute("webApplication");

        try {
            // 第3步：找处理器。映射器按 url 查出 HandlerMethod，并组装带拦截器的执行链
            HandlerMapping handlerMapping = (HandlerMapping) webApplication.getBean("handlerMapping");
            HandlerExecutionChain mappedHandler = handlerMapping.getHandler(request);
            System.out.println("【第3步】handlerMapping.getHandler -> " + mappedHandler);
            if (mappedHandler == null) {
                // 没有匹配的处理器
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            // 第4步：前置拦截。返回 false 表示被拦截，流程中断
            System.out.println("【第4步】applyPreHandle");
            if (!mappedHandler.applyPreHandle(request, response)) {
                return;
            }

            // 第5步：执行处理器。适配器反射调用 Controller 方法，返回 ModelAndView
            HandlerAdapter handlerAdapter = (HandlerAdapter) webApplication.getBean("handlerAdapter");
            ModelAndView mv = handlerAdapter.handle(request, response, mappedHandler.getHandler());
            System.out.println("【第5步】handlerAdapter.handle -> 视图名：" + mv.getView());

            // 第6步：后置拦截
            System.out.println("【第6步】applyPostHandle");
            mappedHandler.applyPostHandle(request, response, mv);

            // 第7步：解析视图。逻辑视图名 -> 物理视图
            ViewResolver viewResolver = (ViewResolver) webApplication.getBean("viewResolver");
            View view = viewResolver.resolveViewName((String) mv.getView(), Locale.getDefault());
            System.out.println("【第7步】viewResolver.resolveViewName -> " + view);

            // 第8步：渲染视图，输出响应
            System.out.println("【第8步】view.render");
            view.render(mv.getModel(), request, response);

            // 第9步：最终拦截
            System.out.println("【第9步】triggerAfterCompletion");
            mappedHandler.triggerAfterCompletion(request, response, null);
        } catch (Exception e) {
            throw new ServletException("请求处理失败", e);
        }
    }
}

