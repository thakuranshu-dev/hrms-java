package com.hr.common.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Builder
@Data
public class ErrorResponse {
  private int status;
  private String message;
  private LocalDateTime timestamp;
  private Map<String, String> errors;
}
