package com.awrgamedev.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

	static OrderService orderService;
	
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
		orderService = context.getBean(OrderService.class);
		//orderService = new OrderService(new PaypalPaymentService());
		//orderService.setPaymentService(new PaypalPaymentService());
		//orderService.placeOrder();
	}
	
	public static void placeNewOrder() {
		System.out.println("Placing New Order");
		orderService.placeOrder();
	}

}
