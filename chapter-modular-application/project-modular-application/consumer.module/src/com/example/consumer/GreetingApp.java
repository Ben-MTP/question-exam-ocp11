package com.example.consumer;

import java.util.ServiceLoader;

import com.example.services.GreetingService;

public class GreetingApp {
	public static void main(String[] args) {
		System.out.println("Execute Greeting App Service...");
		ServiceLoader<GreetingService> loader = ServiceLoader.load(GreetingService.class);
		for(GreetingService service : loader) {
			System.out.println(service.greet("ManhKM"));
		}
	}
}
