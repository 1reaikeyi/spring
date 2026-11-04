package mvc.controller.view;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Map;

/**

 * Description: 视图接口
 *
 * 【web 流程 · 第8步：渲染视图】
 * 作用：把模型数据渲染成响应内容写入 response；由 ViewResolver（第7步）产出。
 */
public interface View {
    /**
     * 获取响应的内容类型
     * @return
     */
    String getContentType();

    /**
     * 渲染
     * @param model
     * @param request
     * @param response
     * @throws Exception
     */
    void render(Map<String, ?> model, HttpServletRequest request, HttpServletResponse response)
            throws Exception;
}

