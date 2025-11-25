package com.example.springApplication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1") // In future
public class HelloController {

	@GetMapping("/greet")
	public ResponseEntity<String> getHello() {
		return ResponseEntity.ok().body("welcome to my world");
	}

	@GetMapping("/good")
	public ResponseEntity<String> getHello1() {
		return ResponseEntity.ok().body("welcome");
	}

	@GetMapping("/hellojsp")
	public String getHelloJSP() {
		System.out.println("Inside");
		return "hello";
	}

	@GetMapping("/goodjsp")
	public String getHelloJSP1() {
		System.out.println("Inside");
		return "good";
	}
}
