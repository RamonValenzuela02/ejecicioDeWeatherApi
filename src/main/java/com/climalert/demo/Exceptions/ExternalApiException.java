package com.climalert.demo.Exceptions;

public class ExternalApiException extends RuntimeException {

  public ExternalApiException(String mensaje) {
    super(mensaje);
  }

  public ExternalApiException(String mensaje, Throwable cause) {
    super(mensaje, cause);
  }
}
