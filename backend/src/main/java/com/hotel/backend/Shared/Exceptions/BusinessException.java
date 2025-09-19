package com.hotel.backend.Shared.Exceptions;

public class BusinessException extends RuntimeException {
  public BusinessException(String message) { super(message); }
}