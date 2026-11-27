package com.example.springdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")

public class Student {
    @Autowired
    @Qualifier("sms")
    Notification notify;

    public void sentNotification(){
        notify.sent();
    }
}