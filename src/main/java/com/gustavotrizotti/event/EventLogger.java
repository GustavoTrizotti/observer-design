package com.gustavotrizotti.event;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class EventLogger {
    private static final List<Event<?>> events = new ArrayList<>();

    public static <E extends Event<?>> void add(E event) {
        events.add(event);
    }

    public static void log() {
        IntStream.range(0, events.size()).forEach(i -> {
            Event<?> event = events.get(i);

            System.out.printf("main.java.com.gustavotrizotti.event.Event %d\n", i + 1);
            logEvent(event);
        });
    }

    private static void logEvent(Event<?> event) {
        System.out.printf("-> Data: \"%s\"\n", event.getData());
        System.out.printf("-> Source: \"%s\"\n", event.getSource());
        System.out.printf("-> Timestamp: \"%s\"\n\n", event.getTimestamp());
    }
}
