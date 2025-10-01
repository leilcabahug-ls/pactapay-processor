package com.pactapay.processor.models;

import lombok.Data;

/**
 * Amount request payload.
 */
@Data
public class Amount {
  /**
   * Amount currency. Based on ISO 4217 currency codes. See {@link java.util.Currency} for more details.
   */
  private String currency;
  /**
   * Amount value including cents. If actual payment is $12.34, this should be represented as 1234L.
   */
  private Long value;
}
