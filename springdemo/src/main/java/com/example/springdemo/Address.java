package com.example.springdemo;

import org.springframework.stereotype.Component;

@Component
public class Address {
    public Address() {
        System.out.println("Inside Address ");
    }

    public  void message(){
        System.out.println("in address message");
    }
}