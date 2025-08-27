package com.example.demogradle.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
	@RestController
	public class HelloController {
		
		 @GetMapping("/hello")
		 public String CreateUser() {
			   return "User is Created";
			}
		 
	
	}