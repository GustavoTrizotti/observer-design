package com.gustavotrizotti;

import com.gustavotrizotti.event.EventBus;
import com.gustavotrizotti.subjects.Subject;

public class Main {
    static void main(String[] args) {
        EventBus.getInstance().autoRegister(Main.class.getPackageName().substring(0, Main.class.getPackageName().indexOf(".")));

        Subject subject = new Subject();
        subject.send("Olá mundo!");
        subject.deleteChannel();
    }
}
