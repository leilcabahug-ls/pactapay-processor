package com.pactapay.processor.models;

import lombok.Data;

@Data
public class CardDetail {
  private String number;
  private String cvc;
  private String expiryYear;
  private String expiryMonth;
}
