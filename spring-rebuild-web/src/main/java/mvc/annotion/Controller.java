package mvc.annotion;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 【web 流程 · 第2步被扫描，第3步被映射】
 * 作用：第2步组件扫描识别出控制器并实例化入容器；第3步映射器据此收集其 @RequestMapping 方法。
 */
@Target(ElementType.TYPE) // 表示该注解只能标注类
@Retention(RetentionPolicy.RUNTIME) // 表示该注解可以被反射机制读取
public @interface Controller {
}

