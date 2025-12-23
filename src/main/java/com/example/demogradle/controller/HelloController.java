package com.example.demogradle.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
	@RestController
	public class HelloController {
		//System.out.println("check");
		 @GetMapping("/hello")
		 public String CreateUser() {
			   return "User is Created";
			}
		 @GetMapping("/helloInd")
		 public String CreateUser() {
			   return "UserInd is Created";
			}
		 
	
	}
