package com.awrgamedev.store;

import org.springframework.stereotype.Service;

@Service
public class PaypalPaymentService implements PaymentService {
	public void processPayment(double amount) {
		System.out.println("Paypal");
		System.out.println("Amount: " + amount);
	}
}
