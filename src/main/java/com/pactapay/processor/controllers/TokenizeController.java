package com.pactapay.processor.controllers;

import com.pactapay.processor.models.Request;
import com.pactapay.processor.models.Response;
import com.pactapay.processor.models.tokenize.TokenizeReq;
import com.pactapay.processor.models.tokenize.TokenizeRes;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/tokenize")
public interface TokenizeController {

  @PostMapping
  Response<TokenizeRes> tokenize(@RequestBody final Request<TokenizeReq> request);
}
