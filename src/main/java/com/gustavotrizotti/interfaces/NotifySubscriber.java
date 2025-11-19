package com.gustavotrizotti.interfaces;

import com.gustavotrizotti.event.Event;
import com.gustavotrizotti.event.Notification;

public interface NotifySubscriber {
    void notify(Event<Notification> data);
}
