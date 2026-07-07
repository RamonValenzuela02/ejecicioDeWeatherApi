package com.climalert.demo.Component.Cron;

import com.climalert.demo.Domain.Alertas.Alerta;
import com.climalert.demo.Domain.Alertas.CalurosidadAlert;
import com.climalert.demo.Domain.Alertas.HumedadAltaAlert;
import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Repository.ClimaRepository;
import com.climalert.demo.Service.IClimaService;
import com.climalert.demo.Service.INotificationService;
import com.climalert.demo.Service.Imp.ClimaService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AnalizadorDeClima {
  private final IClimaService climaService;
  private final INotificationService notificadorService;
  private final List<Alerta> alertas = new ArrayList<>();
  private Logger logger = LoggerFactory.getLogger(AnalizadorDeClima.class);

  public AnalizadorDeClima(IClimaService climaService,
                           INotificationService notificadorService) {
    this.climaService = climaService;
    this.notificadorService = notificadorService;
    this.alertas.add(new CalurosidadAlert(35));
    this.alertas.add(new HumedadAltaAlert(60));
  }


  @Scheduled(cron = "0 * * * * *")
  public void analizarClimaActual() {
    Optional<Clima> clima = climaService.getClima();
    if (clima.isEmpty()) {
      return; //todivia no hay datos
    }

    List<Alerta> alertasCumplidoras = alertas.stream()
      .filter(alerta -> alerta.seTieneQueAlertarCon(clima.get()))
      .toList();

    if (!alertasCumplidoras.isEmpty()) {
      try {
        notificadorService.notificar(clima.get(), alertasCumplidoras);
      } catch (Exception e) {
        logger.error("Error al enviar notificación de alerta climática", e);
      }
    }
  }
}
