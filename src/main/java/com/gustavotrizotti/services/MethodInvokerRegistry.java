package com.gustavotrizotti.services;

import com.gustavotrizotti.interfaces.MethodInvoker;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public final class MethodInvokerRegistry {
    private static final Map<Method, MethodInvoker> registry = new HashMap<>();

    public static void register(Method method, MethodInvoker invoker) {
        registry.put(method, invoker);
    }

    public static Object invoke(Object instance, String methodName, Object... args)
            throws Exception {

        for (var entry : registry.entrySet()) {
            Method m = entry.getKey();
            if (m.getDeclaringClass().equals(instance.getClass())
                    && m.getName().equals(methodName)) {
                return entry.getValue().invoke(args);
            }
        }
        throw new IllegalStateException("Method not registered: " + methodName);
    }
}