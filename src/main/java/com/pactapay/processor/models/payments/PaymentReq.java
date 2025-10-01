package com.pactapay.processor.models.payments;

import com.pactapay.processor.models.Amount;
import com.pactapay.processor.models.PaymentMethod;
import com.pactapay.processor.models.PaymentType;
import lombok.Data;

@Data
public class PaymentReq {
  private PaymentType type;
  private Amount amount;
  private PaymentMethod paymentMethod;
  private String reference;
  private String returnUrl;
}
