package com.climalert.demo.Domain.Alertas;

import com.climalert.demo.Domain.Clima.Clima;

public interface Alerta {
  Boolean seTieneQueAlertarCon(Clima clima);
  String getMensaje();
}
