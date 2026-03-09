package com.awrgamedev.store;

//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
	
	private PaymentService paymentService;
	
//	public void setPaymentService(PaymentService ps) {
//		this.paymentService = ps;
//	}

	public OrderService(PaymentService ps) {
		paymentService = ps;
	}
	
	public void placeOrder() {
		paymentService.processPayment(10);
	}
}
