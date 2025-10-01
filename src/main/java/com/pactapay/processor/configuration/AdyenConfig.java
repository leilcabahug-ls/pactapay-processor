package com.pactapay.processor.configuration;

import com.adyen.Client;
import com.adyen.enums.Environment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdyenConfig {

  @Value("${adyen.api-key.default}")
  private String apiKey;

  @Value("${adyen.environment}")
  private String environment;

  @Bean
  public Client adyenClient() {
    return new Client(this.apiKey, getEnvironment());
  }

  private Environment getEnvironment() {
    return switch (environment) {
      case "TEST" -> Environment.TEST;
      case "LIVE" -> Environment.LIVE;
      default -> throw new IllegalArgumentException(String.format("Adyen Environment `%s` not supported", environment));
    };
  }
}
