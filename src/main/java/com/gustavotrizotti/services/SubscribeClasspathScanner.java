package com.gustavotrizotti.services;

import com.gustavotrizotti.annotations.Subscribe;
import com.gustavotrizotti.event.EventBus;
import com.gustavotrizotti.interfaces.Scanneable;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

public class SubscribeClasspathScanner implements Scanneable {
    @Override
    public void scan() {
        scan(null);
    }

    @Override
    public void scan(String packageName) {
        Reflections reflections = new Reflections(packageName, Scanners.MethodsAnnotated);

        Set<Method> methods = reflections.getMethodsAnnotatedWith(Subscribe.class);
        Set<Class<?>> visited = new HashSet<>();
        for (Method method : methods) {
            Class<?> clazz = method.getDeclaringClass();
            if (!visited.add(clazz))
                continue;

            try {
                Object instance = clazz.getDeclaredConstructor().newInstance();
                EventBus.getInstance().register(instance);
                System.out.println("[LOG]: Registered \"" + clazz.getSimpleName() + "\"");
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to auto-register " + clazz.getSimpleName());
            }
        }
    }
}
