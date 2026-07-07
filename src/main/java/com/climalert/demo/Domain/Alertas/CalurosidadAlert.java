package com.climalert.demo.Domain.Alertas;

import com.climalert.demo.Domain.Clima.Clima;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CalurosidadAlert implements Alerta {
  private double temperaturaMaxima;

  @Override
  public Boolean seTieneQueAlertarCon(Clima clima) {
    return clima.getTemperaturaCelsius() > temperaturaMaxima;
  }

  @Override
  public String getMensaje() {
    return "se supera la temperatura maxima: " + temperaturaMaxima;
  }
}
