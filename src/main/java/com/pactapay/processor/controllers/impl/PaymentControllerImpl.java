package com.pactapay.processor.controllers.impl;

import com.pactapay.processor.controllers.PaymentController;
import com.pactapay.processor.models.Request;
import com.pactapay.processor.models.Response;
import com.pactapay.processor.models.payments.PaymentReq;
import com.pactapay.processor.models.payments.PaymentRes;
import com.pactapay.processor.services.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentControllerImpl implements PaymentController {

  private final PaymentService paymentService;

  @Override
  public Response<PaymentRes> chargePayment(Request<PaymentReq> request) {
    return new Response<>(paymentService.chargePayment(request.getData()));
  }
}
