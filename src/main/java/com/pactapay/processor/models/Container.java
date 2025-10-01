package com.pactapay.processor.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Container<T> {

  private T data;
}
