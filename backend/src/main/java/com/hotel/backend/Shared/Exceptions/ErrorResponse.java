package com.hotel.backend.Shared.Exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class ErrorResponse {
  private String message;
}
