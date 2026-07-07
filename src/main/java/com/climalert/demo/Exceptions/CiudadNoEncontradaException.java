package com.climalert.demo.Exceptions;

public class CiudadNoEncontradaException extends RuntimeException {

  public CiudadNoEncontradaException(String ciudad, Throwable cause) {
    super("no se encontro la ciudad: " + ciudad, cause);
  }

}
