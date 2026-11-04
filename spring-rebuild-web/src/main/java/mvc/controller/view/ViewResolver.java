package mvc.controller.view;

import java.util.Locale;

/**

 *
 * 【web 流程 · 第7步：解析视图】
 * 作用：把逻辑视图名（如 "use"）解析为具体 View 对象，交给第8步渲染。
 */
public interface ViewResolver {
    /**
     * 解视图解析，将逻辑视图名转换为物理视图名，并且返回视图对象。
     * @param viewName
     * @param locale
     * @return
     * @throws Exception
     */
    View resolveViewName(String viewName, Locale locale) throws Exception;
}

