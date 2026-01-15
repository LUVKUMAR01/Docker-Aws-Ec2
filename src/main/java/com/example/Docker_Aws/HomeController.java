package com.example.Docker_Aws;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@RequestMapping("/test")
	public String home() {
		return "Hello World! This is a test endpoint.";
	}

}
