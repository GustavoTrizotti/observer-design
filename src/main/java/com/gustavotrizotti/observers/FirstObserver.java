package com.gustavotrizotti.observers;

import com.gustavotrizotti.annotations.Subscribe;
import com.gustavotrizotti.event.Event;
import com.gustavotrizotti.event.Notification;
import com.gustavotrizotti.interfaces.NotifySubscriber;

public class FirstObserver implements NotifySubscriber {
    @Override
    @Subscribe(NotifySubscriber.class)
    public void notify(Event<Notification> data) {
        System.out.printf("First observer received: \"%s\"\n", data.getData().message());
    }
}