package com.educonsultancy.service;

import org.springframework.stereotype.Service;

import com.educonsultancy.model.PaymentCallback;
import com.educonsultancy.model.PaymentDetail;



@Service
public interface PaymentService {
	public PaymentDetail proceedPayment(PaymentDetail paymentDetail);
	public 	String payuCallback(PaymentCallback paymentResponse);	
}

