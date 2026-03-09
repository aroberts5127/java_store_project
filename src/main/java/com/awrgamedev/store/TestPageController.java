package com.awrgamedev.store;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestPageController {

	
	@GetMapping("/test")
	public String index() {
		
		//System.out.println("appName: " + appName);
		return "test.html";
	}
}
