package com.example.springdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringdemoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(SpringdemoApplication.class, args);
		ApplicationContext context = SpringApplication.run(SpringdemoApplication.class,args);

		Student st1 = context.getBean(Student.class);
		st1.sentNotification();
	}
}
