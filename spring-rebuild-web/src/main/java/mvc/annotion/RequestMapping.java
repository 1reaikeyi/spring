package mvc.annotion;

import mvc.controller.handle.RequestMethod;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 【web 流程 · 第3步：映射来源】
 * 作用：标注在类/方法上定义请求路径；第3步映射器读取它建立 url → HandlerMethod 映射。
 */
@Target({ElementType.TYPE, ElementType.METHOD}) // 表示该注解能标注类，也能标注方法
@Retention(RetentionPolicy.RUNTIME) // 表示该注解可以被反射机制读取
public @interface RequestMapping {

    /**
     * 支持多个请求路径
     * @return
     */
    String[] value();

    /**
     * 指定请求方式
     * @return
     */
    RequestMethod method();

}

