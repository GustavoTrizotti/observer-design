package com.gustavotrizotti.event;

import com.gustavotrizotti.annotations.Subscribe;
import com.gustavotrizotti.interfaces.Scanneable;
import com.gustavotrizotti.services.PublishClasspathScanner;
import com.gustavotrizotti.services.SubscribeClasspathScanner;
import org.reflections.Reflections;
import org.reflections.scanners.MethodAnnotationsScanner;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class EventBus {
    private static volatile EventBus instance;
    private final Map<Class<?>, Set<Consumer<Event<?>>>> observers = new ConcurrentHashMap<>();

    private final Scanneable autoPublishScanner;
    private final Scanneable autoSubscribeScanner;

    private EventBus() {
        autoPublishScanner = new PublishClasspathScanner();
        autoSubscribeScanner = new SubscribeClasspathScanner();
    }

    public static EventBus getInstance() {
        if (instance == null) {
            synchronized (EventBus.class) {
                if (instance == null) {
                    instance = new EventBus();
                }
            }
        }
        return instance;
    }

    public <E extends Event<?>> void publish(Class<?> topic, E event) {
        var list = observers.getOrDefault(topic, Set.of());
        EventLogger.add(event);
        list.forEach(consumer -> consumer.accept(event));
    }

    public void autoRegister(String packageName) {
        autoPublishScanner.scan(packageName);
        autoSubscribeScanner.scan(packageName);
    }

    public void register(Object observer) {
        for (Method method : observer.getClass().getDeclaredMethods()) {
            Subscribe annotation = method.getAnnotation(Subscribe.class);
            if (annotation == null) continue;

            Class<?> topic = annotation.value();

            validateSubscriberMethod(method);

            method.setAccessible(true);

            Consumer<Event<?>> consumer = event -> {
                try {
                    if (method.getParameterCount() == 0) {
                        method.invoke(observer);
                    } else {
                        method.invoke(observer, event);
                    }
                } catch (Exception ex) {
                    throw new RuntimeException("Failed to invoke @Subscribe method", ex);
                }
            };

            observers
                    .computeIfAbsent(topic, t -> ConcurrentHashMap.newKeySet())
                    .add(consumer);
        }
    }

    private void validateSubscriberMethod(Method method) {
        int count = method.getParameterCount();

        if (count == 0) {
            return;
        }

        if (count == 1) {
            Class<?> param = method.getParameterTypes()[0];

            if (!Event.class.isAssignableFrom(param)) {
                throw new IllegalArgumentException(
                        "@Subscribe method with one parameter must receive Event<?>"
                );
            }

            return;
        }

        throw new IllegalArgumentException(
                "@Subscribe method must have 0 or 1 parameter"
        );
    }
}
