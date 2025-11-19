package com.gustavotrizotti.event;

import java.time.Instant;

public class ApplicationEvent<T> implements Event<T> {
    private final T data;
    private final Object source;
    private final Instant timestamp;

    public ApplicationEvent(T data, Object source) {
        this.data = data;
        this.source = source;
        this.timestamp = Instant.now();
    }

    @Override
    public T getData() {
        return data;
    }

    @Override
    public Object getSource() {
        return source;
    }

    @Override
    public Instant getTimestamp() {
        return timestamp;
    }
}
