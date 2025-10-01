package com.pactapay.processor.controllers;

import com.pactapay.processor.models.Request;
import com.pactapay.processor.models.Response;
import com.pactapay.processor.models.payments.PaymentReq;
import com.pactapay.processor.models.payments.PaymentRes;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/payments")
public interface PaymentController {

  @PostMapping("/pay")
  Response<PaymentRes> chargePayment(@RequestBody Request<PaymentReq> request);
}
