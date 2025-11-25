package com.example.springApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/*What it is: It's an annotation used in Spring Boot applications to make them easier to set up.

What it does: It combines three key features:

Configuration: It allows you to define beans (like objects that Spring manages).
Auto-Configuration: It automatically sets up your application based on the libraries you have.
Component Scanning: It helps Spring find and register your classes automatically.
Where to use it: You typically put it on the main class that runs your application.*/

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		
	}

}
