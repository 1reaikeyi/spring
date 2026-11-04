package mvc.controller.view;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Map;

/**

 * Description: 内部资源视图（html 等静态资源）
 *
 * 【web 流程 · 第8步：渲染视图】
 * 作用：持有物理路径，渲染时转发到该资源，由容器输出响应内容。
 */
public class InternalResourceView implements View {

    /**
     * 物理视图名（解析后的完整路径）
     */
    private String path;

    public InternalResourceView() {
    }

    public InternalResourceView(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public String getContentType() {
        return "text/html;charset=UTF-8";
    }

    @Override
    public void render(Map<String, ?> model, HttpServletRequest request, HttpServletResponse response) throws Exception {
        // 转发到物理视图，由容器输出静态资源（本例为 html）
        request.getRequestDispatcher(path).forward(request, response);
    }
}

