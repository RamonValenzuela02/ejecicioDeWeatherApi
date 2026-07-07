package com.climalert.demo.Service;

import com.climalert.demo.Domain.Alertas.Alerta;
import com.climalert.demo.Domain.Clima.Clima;
import java.util.List;

public interface INotificationService {
  void notificar(Clima clima, List<Alerta> alertasCumplidas);
}
