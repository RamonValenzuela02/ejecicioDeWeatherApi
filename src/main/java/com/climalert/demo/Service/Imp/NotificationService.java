package com.climalert.demo.Service.Imp;

import com.climalert.demo.Domain.Alertas.Alerta;
import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Service.INotificationService;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService implements INotificationService {
  private final JavaMailSender mailSender;

  @Value("${climalert.email.destinatarios}")
  private String[] destinatarios;

  public NotificationService(JavaMailSender mailSender) {
    this.mailSender = mailSender;
  }

  @Override
  public void notificar(Clima clima, List<Alerta> alertasCumplidas) {
    SimpleMailMessage mensaje = new SimpleMailMessage();
    mensaje.setTo(destinatarios);
    mensaje.setSubject("ClimAlert - Condiciones climáticas peligrosas detectadas");
    mensaje.setText(construirCuerpo(clima, alertasCumplidas));

    mailSender.send(mensaje);
  }

  private String construirCuerpo(Clima clima, List<Alerta> alertasCumplidas) {
    StringBuilder texto = new StringBuilder();

    texto.append("Se detectaron las siguientes alertas de clima:\n\n");
    alertasCumplidas.forEach(alerta -> texto.append("-").append(alerta.getMensaje()).append("\n"));

    texto.append("\nDetalle completo del clima:\n");
    texto.append("Ciudad: ").append(clima.getCiudad()).append("\n");
    texto.append("Temperatura: ").append(clima.getTemperaturaCelsius()).append(" °C\n");
    texto.append("Humedad: ").append(clima.getHumedad()).append(" %\n");
    texto.append("Fecha/hora de medición: ").append(clima.getFechaHora()).append("\n");

    return texto.toString();
  }

}
