package mvc.context;

import mvc.annotion.Controller;
import mvc.controller.adapter.RequestMappingHandlerAdapter;
import mvc.controller.interceptor.HandlerInterceptor;
import mvc.controller.mapping.RequestMappingHandlerMapping;
import mvc.controller.view.InternalResourceViewResolver;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;

import java.io.File;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 【web 流程 · 第2步：加载上下文】
 * 作用：启动时解析 XML，组件扫描出 @Controller 实例，创建 viewResolver、interceptors、
 *      handlerMapping、handlerAdapter，统一注册到 IoC 容器 map 中供后续步骤取用。
 */
public class ApplicationContext {

    private Map<String,Object> map = new HashMap<>();

    /**
     * 按名称从 IoC 容器中取组件（DispatcherServlet 等后续步骤通过它取 handlerMapping 等）
     */
    public Object getBean(String beanName) {
        return map.get(beanName);
    }

    public ApplicationContext(String contextPath) {
        SAXReader reader = new SAXReader();
        Document document = null;
        try {
            // 注意：必须接收 read 的返回值，否则 document 一直是 null
            document = reader.read(new File(contextPath));
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }
        Node root = document.getRootElement();
        Element element1 = (Element) root.selectSingleNode("/beans/component-scan");
        try {
            componentScan(element1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println("ioc加载的bean" + map);
        Element element2 = (Element) root.selectSingleNode("/beans/bean");
        createViewResolver(element2);
        Element element3 = (Element) root.selectSingleNode("/beans/interceptors");
        createInterceptor(element3);
        createHandlerMapping("mvc/controller");
        createHandlerAdapter("mvc/controller");
    }
    private void componentScan(Element element1) throws Exception {
        String basePackage = element1.attributeValue("base-package");
        String path = basePackage.replace(".","/");
        URL url = Thread.currentThread().getContextClassLoader().getResource(path);
        if(url == null){
            throw new RuntimeException("资源找不到：" + basePackage);
        }
        //解码，解决%xx乱码，指定UTF‑8编码
        String absolite = URLDecoder.decode(url.getPath(), StandardCharsets.UTF_8);
        File[] files = new File(absolite).listFiles();
        for (File file : files) {
            String className = file.getName().substring(0,file.getName().lastIndexOf("."));
            // 简单类名必须拼上包名，Class.forName 需要的是全限定名
            Class<?> clazz = Class.forName(basePackage + "." + className);
            if (clazz.isAnnotationPresent(Controller.class)) {
                Object object = clazz.newInstance();
                map.put(className.charAt(0) + "".toLowerCase()+className.substring(1), object);
            };
        }

    }
    private void createViewResolver(Element element2) {
        // <bean> 下有两个 <property>，分别用 name 区分 prefix 和 suffix
        String prefix = null;
        String suffix = null;
        List<Node> properties = element2.selectNodes("property");
        for (Node node : properties) {
            Element property = (Element) node;
            String name = property.attributeValue("name");
            String value = property.attributeValue("value");
            if ("prefix".equals(name)) {
                prefix = value;
            } else if ("suffix".equals(name)) {
                suffix = value;
            }
        }
        map.put("viewResolver", new InternalResourceViewResolver(prefix, suffix));
    }

    private void createInterceptor(Element element3) {
        // <interceptors> 下每个 <bean> 就是一个拦截器，反射实例化后收集成 List
        List<HandlerInterceptor> interceptors = new ArrayList<>();
        List<Node> beans = element3.selectNodes("bean");
        for (Node node : beans) {
            Element bean = (Element) node;
            String className = bean.attributeValue("class");
            try {
                Class<?> clazz = Class.forName(className);
                interceptors.add((HandlerInterceptor) clazz.getDeclaredConstructor().newInstance());
            } catch (Exception e) {
                throw new RuntimeException("拦截器创建失败：" + className, e);
            }
        }
        map.put("interceptors", interceptors);
    }

    private void createHandlerMapping(String s) {
        // 取出容器中已加载的拦截器，连同容器里的 bean 一起交给映射器去扫描、组装执行链
        @SuppressWarnings("unchecked")
        List<HandlerInterceptor> interceptors = (List<HandlerInterceptor>) map.get("interceptors");
        map.put("handlerMapping", new RequestMappingHandlerMapping(map, interceptors));
    }

    private void createHandlerAdapter(String s) {
        map.put("handlerAdapter", new RequestMappingHandlerAdapter());
    }

}
/**
 * <!--    组件扫描-->
 *     <component-scan base-package="use"/>
 * <!--    视图-->
 *     <bean class="mvc.view">
 *         <property name="prefix" value="web/"/>
 *         <property name="suffix" value=".html"/>
 *     </bean>
 * <!--    拦截器-->
 *     <interceptors>
 *         <bean class="mvc.interceptor.Interceptor1.java"/>
 *         <bean class="mvc.interceptor.Interceptor2.java"/>
 *     </interceptors>
 */
