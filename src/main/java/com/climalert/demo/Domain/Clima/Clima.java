package com.climalert.demo.Domain.Clima;

import java.time.LocalDateTime;
import lombok.Getter;

@Getter
public class Clima {
  private String ciudad;
  private Integer humedad;
  private double temperaturaCelsius;
  private LocalDateTime fechaHora;

  public Clima(String ciudad,
               Integer humedad,
               double temperaturaCelsius) {
    this.ciudad = ciudad;
    this.humedad = humedad;
    this.temperaturaCelsius = temperaturaCelsius;
    this.fechaHora = LocalDateTime.now();

  }
}
