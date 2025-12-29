package com.example.greetingapp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class GreetingServiceImpl implements GreetingService {
	@Override
	public void getGreeting() {
		System.out.println("Welcome, This is Spring Boot");
	}
}
