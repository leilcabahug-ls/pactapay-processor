package com.pactapay.processor.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Response<T> extends Container<T> {

  private String status;
  private String message;
  private List<String> errors;

  public Response(T t) {
    setData(t);
  }
}
