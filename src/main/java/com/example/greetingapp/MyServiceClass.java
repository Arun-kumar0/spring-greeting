package com.example.greetingapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyServiceClass implements GreetingService {
	@Autowired
	private GreetingService greetingservice;
	
	public void greeting() {
		greetingservice.getGreeting();
	}
	
	@Override
	public void getGreeting() {
		
	}
}
