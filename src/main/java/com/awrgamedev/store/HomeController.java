package com.awrgamedev.store;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.*;

@Controller
public class HomeController {
	
	@Value("${spring.application.name}")
	private String appName;
	
	
	@GetMapping("/")
	public String index() {
		
		//System.out.println("appName: " + appName);
		return "index.html";
	}
	
	@PostMapping("/orderLanding.html")
	public void onClickCreateOrder() {
		System.out.println("Placing Order Step 1");
		StoreApplication.placeNewOrder();
	}
}
