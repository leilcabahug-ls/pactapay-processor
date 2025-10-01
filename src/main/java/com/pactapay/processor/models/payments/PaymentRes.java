package com.pactapay.processor.models.payments;

import lombok.Data;

@Data
public class PaymentRes {
  private String pspReference;
  private String resultCode;
  private String merchantReference;
}
