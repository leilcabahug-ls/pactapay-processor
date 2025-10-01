package com.pactapay.processor.controllers.impl;

import com.pactapay.processor.controllers.TokenizeController;
import com.pactapay.processor.models.Request;
import com.pactapay.processor.models.Response;
import com.pactapay.processor.models.tokenize.TokenizeReq;
import com.pactapay.processor.models.tokenize.TokenizeRes;
import com.pactapay.processor.services.TokenizeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TokenizeControllerImpl implements TokenizeController {

  private final TokenizeService tokenizeService;

  @Override
  public Response<TokenizeRes> tokenize(Request<TokenizeReq> request) {
    return new Response<>(tokenizeService.tokenize(request.getData()));
  }
}
