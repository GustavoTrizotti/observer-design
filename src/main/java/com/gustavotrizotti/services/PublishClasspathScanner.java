package com.gustavotrizotti.services;

import com.gustavotrizotti.annotations.Publish;
import com.gustavotrizotti.event.Event;
import com.gustavotrizotti.event.EventBus;
import com.gustavotrizotti.interfaces.Scanneable;
import org.reflections.Reflections;
import org.reflections.scanners.MethodAnnotationsScanner;
import org.reflections.scanners.Scanners;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;

import java.lang.reflect.Method;
import java.util.Objects;

public class PublishClasspathScanner implements Scanneable {
    @Override
    public void scan() {
        scan(null);
    }

    @Override
    public void scan(String packageName) {
        Reflections reflections = new Reflections(packageName, Scanners.MethodsAnnotated);

        var methods = reflections.getMethodsAnnotatedWith(Publish.class);

        for (Method method : methods) {
            Publish publishAnn = method.getAnnotation(Publish.class);
            Class<?> topic = publishAnn.value();
            Class<?> declaringClass = method.getDeclaringClass();

            method.setAccessible(true);

            try {
                Object instance = declaringClass.getDeclaredConstructor().newInstance();
                MethodInvokerRegistry.register(method, args -> {
                    Object result = method.invoke(instance, args);

                    if (result instanceof Event<?> ev) {
                        EventBus.getInstance().publish(topic, ev);
                    }

                    return result;
                });

                System.out.println(
                        "[AutoDiscover] Registered publisher: " +
                                declaringClass.getSimpleName() + "." + method.getName() +
                                " -> topic=" + topic.getSimpleName()
                );

            } catch (Exception e) {
                throw new RuntimeException(
                        "Failed to auto-register @Publish method " + method, e);
            }
        }
    }
}
