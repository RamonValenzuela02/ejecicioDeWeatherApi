package com.climalert.demo.Domain.Alertas;

import com.climalert.demo.Domain.Clima.Clima;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class HumedadAltaAlert implements Alerta {
  private Integer porcentajeMaximo;

  @Override
  public Boolean seTieneQueAlertarCon(Clima clima) {
    return clima.getHumedad() > porcentajeMaximo;
  }

  @Override
  public String getMensaje() {
    return "se supera el porcentaje de humedad maximo: " + porcentajeMaximo;
  }
}
