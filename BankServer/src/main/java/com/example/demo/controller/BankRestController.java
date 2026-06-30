


package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.PaymentRestConsumer;

@RestController
public class BankRestController {
	@Autowired
private PaymentRestConsumer Pconsumer;
	@GetMapping("/bank/data")
	public String getBankData() {
		return "From Payment Service:"+Pconsumer.getPaymentData();
	}

}