package com.example.impl;

import com.example.services.GreetingService;

public class HelloGreetingService implements GreetingService{

	@Override
	public String greet(String name) {
		return "Hello, " + name;
	}
	

}
