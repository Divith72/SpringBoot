package com.example.springdemo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Email implements Notification{
    @Override
    public void sent() {
        System.out.println("Email");
    }
}
