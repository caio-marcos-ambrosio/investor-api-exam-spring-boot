package com.flora.investment.infrastructure.exceptions;

import org.springframework.http.HttpStatus;

public abstract class InvestmentException extends RuntimeException {
  public InvestmentException(String message){
    super(message);
  }

  public InvestmentException(String message, Throwable error){
    super(message, error);
  }

  public abstract HttpStatus getStatus();
}
