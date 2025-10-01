package com.pactapay.processor.models;

import lombok.Data;

@Data
public class PaymentMethod {
  /**
   * Payment Method type. Accepted values: `scheme`.
   */
  private String type;

  /**
   * JWE Encrypted Card details.
   *
   * @see <a href= "https://docs.adyen.com/online-payments/card-encryption-with-jwe/">Card Encryption with JWE</a>
   */
  private String encryptedCard;

  /**
   * Card object containing encrypted fields.
   */
  private CardDetail encryptedCardDetail;
}
