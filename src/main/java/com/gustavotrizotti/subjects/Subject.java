package com.gustavotrizotti.subjects;

import com.gustavotrizotti.annotations.Publish;
import com.gustavotrizotti.event.ApplicationEvent;
import com.gustavotrizotti.event.Event;
import com.gustavotrizotti.event.Notification;
import com.gustavotrizotti.interfaces.DeleteChannelSubscriber;
import com.gustavotrizotti.interfaces.NotifySubscriber;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private final List<String> channels = new ArrayList<>(List.of("Channel 1", "Channel 2"));

    @Publish(NotifySubscriber.class)
    public Event<Notification> send(String message) {
        Notification notification = new Notification(message);
        return new ApplicationEvent<>(notification, this);
    }

    @Publish(DeleteChannelSubscriber.class)
    public void deleteChannel() {
        channels.removeFirst();
    }
}
