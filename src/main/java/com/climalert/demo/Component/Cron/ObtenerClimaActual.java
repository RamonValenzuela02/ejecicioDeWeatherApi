package com.climalert.demo.Component.Cron;

import com.climalert.demo.Component.ConsumoApi.ConsumoDeApiService;
import com.climalert.demo.Domain.Alertas.Alerta;
import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Exceptions.ExternalApiException;
import com.climalert.demo.Repository.ClimaRepository;
import com.climalert.demo.Service.IClimaService;
import com.climalert.demo.Service.Imp.ClimaService;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ObtenerClimaActual {
  private final ConsumoDeApiService consumoDeApiService;
  private final List<Alerta> alertas = new ArrayList<>();
  private final IClimaService climaService;
  private Logger logger = LoggerFactory.getLogger(ObtenerClimaActual.class);

  public ObtenerClimaActual(ConsumoDeApiService consumoDeApiService,
                            IClimaService climaService) {
    this.consumoDeApiService = consumoDeApiService;
    this.climaService = climaService;
  }

  @Scheduled(cron = "0 */5 * * * *")
  public void obtenerYActualizarClimaActual() {
    try {
      Clima clima = consumoDeApiService.getNuevoClima();
      climaService.save(clima);
    } catch (ExternalApiException e) {
      logger.error("No se pudo obtener el clima actual", e);
    }
  }
}
