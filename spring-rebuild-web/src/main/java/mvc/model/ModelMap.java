package mvc.model;

import java.util.LinkedHashMap;

/**
 * 【web 流程 · 第5步：模型数据载体】
 * 作用：随 ModelAndView 一起返回，作为第8步渲染视图时要输出到页面的数据。
 */
public class ModelMap extends LinkedHashMap<String, Object> {
    public ModelMap() {
    }

    /**
     * 向域当中绑定数据
     * @param name
     * @param value
     * @return
     */
    public ModelMap addAttribute(String name, String value){
        this.put(name, value);
        return this;
    }
}

