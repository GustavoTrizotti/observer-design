package com.gustavotrizotti.observers;

import com.gustavotrizotti.annotations.Subscribe;
import com.gustavotrizotti.event.Event;
import com.gustavotrizotti.event.Notification;
import com.gustavotrizotti.interfaces.DeleteChannelSubscriber;
import com.gustavotrizotti.interfaces.NotifySubscriber;

public class SecondObserver implements NotifySubscriber, DeleteChannelSubscriber {
    @Override
    @Subscribe(NotifySubscriber.class)
    public void notify(Event<Notification> data) {
        System.out.printf("Second observer received: \"%s\"\n", data.getData().message());
    }

    @Override
    @Subscribe(DeleteChannelSubscriber.class)
    public void delete() {
        System.out.println("Deleted channel for second observer!");
    }
}
