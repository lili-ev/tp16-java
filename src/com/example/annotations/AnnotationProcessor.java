
package com.example.annotations;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    private LoggerProxy loggerProxy = new LoggerProxy();

    public Object execute(Object target, String methodName,
                          Class<?>[] parameterTypes, Object... args)
            throws Exception {

        Method method = target.getClass()
                              .getMethod(methodName, parameterTypes);

        if (method.isAnnotationPresent(Loggable.class)) {
            return loggerProxy.invoke(target, method, args);
        }

        return method.invoke(target, args);
    }
}
