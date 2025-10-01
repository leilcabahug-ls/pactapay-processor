package com.pactapay.processor.services;

import com.adyen.Client;
import com.adyen.model.checkout.PaymentRequest;
import com.adyen.model.checkout.PaymentResponse;
import com.adyen.service.checkout.PaymentsApi;
import com.adyen.service.exception.ApiException;
import com.pactapay.processor.mappers.PaymentMapper;
import com.pactapay.processor.models.payments.PaymentReq;
import com.pactapay.processor.models.payments.PaymentRes;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class PaymentService {

  private final PaymentsApi adyenPayment;
  private final PaymentMapper paymentMapper;

  public PaymentService(final Client client, final PaymentMapper paymentMapper) {
    this.adyenPayment = new PaymentsApi(client);
    this.paymentMapper = paymentMapper;
  }

  public PaymentRes chargePayment(PaymentReq paymentReq) {
    PaymentRequest paymentRequest = paymentMapper.toPaymentRequest(paymentReq);

    PaymentResponse response;
    try {
      response = adyenPayment.payments(paymentRequest);
    } catch (ApiException | IOException e) {
      throw new RuntimeException(e);
    }

    return paymentMapper.toPaymentResponse(response);
  }
}
