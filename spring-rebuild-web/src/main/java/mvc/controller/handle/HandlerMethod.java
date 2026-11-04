package mvc.controller.handle;

import java.lang.reflect.Method;

/**
 *
 * 【web 流程 · 第3步产生，第5步使用】
 * 作用：第3步由映射器封装成映射项；第5步由适配器取出其中的实例和方法做反射调用。
 */
public class HandlerMethod {
    /**
     * 真正的处理器对象
     */
    private Object handler;
    /**
     * 处理器方法
     */
    private Method method;

    public Object getHandler() {
        return handler;
    }

    public void setHandler(Object handler) {
        this.handler = handler;
    }

    public Method getMethod() {
        return method;
    }

    public void setMethod(Method method) {
        this.method = method;
    }

    public HandlerMethod() {
    }

    public HandlerMethod(Object handler, Method method) {
        this.handler = handler;
        this.method = method;
    }
}

