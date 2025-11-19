package com.gustavotrizotti.event;

import java.time.Instant;

public interface Event<T> {
    T getData();
    Object getSource();
    Instant getTimestamp();
}
