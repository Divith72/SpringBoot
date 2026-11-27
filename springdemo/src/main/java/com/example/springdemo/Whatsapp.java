package com.example.springdemo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Whatsapp implements Notification{
    @Override
    public void sent() {
        System.out.println("Whatsapp message");
    }
}
