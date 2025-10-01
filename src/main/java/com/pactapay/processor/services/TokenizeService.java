package com.pactapay.processor.services;

import com.pactapay.processor.models.tokenize.TokenizeReq;
import com.pactapay.processor.models.tokenize.TokenizeRes;
import org.springframework.stereotype.Service;

@Service
public class TokenizeService {

  public TokenizeRes tokenize(TokenizeReq request) {
    return new TokenizeRes();
  }
}
