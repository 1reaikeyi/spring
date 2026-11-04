package mvc.controller.handle;

/**

 *
 * 【web 流程 · 第3步：映射来源】
 * 作用：配合 @RequestMapping.method 指定请求方式（GET/POST…），供匹配使用。
 */
public enum RequestMethod {
    GET("GET"), POST("POST"), PUT("PUT"), DELETE("DELETE");

    private String description;

    RequestMethod(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}

