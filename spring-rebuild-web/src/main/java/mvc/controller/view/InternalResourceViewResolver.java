package mvc.controller.view;

import java.util.Locale;

/**
 * ClassName: InternalResourceViewResolver
 * Description: 内部资源视图解析器
 *
 * 【web 流程 · 第7步：解析视图】
 * 作用：按 prefix + 逻辑视图名 + suffix 拼出物理路径，创建 InternalResourceView 返回。
 */
public class InternalResourceViewResolver implements ViewResolver {

    private String prefix;
    private String suffix;

    public InternalResourceViewResolver() {
    }

    public InternalResourceViewResolver(String prefix, String suffix) {
        this.prefix = prefix;
        this.suffix = suffix;
    }

    @Override
    public View resolveViewName(String viewName, Locale locale) throws Exception {
        // 逻辑视图名 -> 物理视图名（prefix + 逻辑视图名 + suffix）
        return new InternalResourceView(prefix + viewName + suffix);
    }
}
