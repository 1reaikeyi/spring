package mvc.context;

import jakarta.servlet.ServletContext;

/**

 * 【web 流程 · 第2步：加载上下文】
 * 作用：由 DispatcherServlet.init() 创建，承载 ApplicationContext 的加载过程，
 *      并把 ServletContext 交给后续步骤使用。
 */
public class WebApplication extends ApplicationContext{

    private ServletContext servletContext;
    private String contextPath;

    public ServletContext getServletContext() {
        return servletContext;
    }

    public void setServletContext(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    public String getContextPath() {
        return contextPath;
    }

    public void setContextPath(String contextPath) {
        this.contextPath = contextPath;
    }

    public WebApplication(ServletContext servletContext, String contextPath) {
        super(contextPath);
        this.servletContext = servletContext;
    }

}
