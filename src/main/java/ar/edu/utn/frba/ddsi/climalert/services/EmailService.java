package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.entities.alertas.AlertaClima;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {
 private final JavaMailSender mailSender;

 public EmailService(JavaMailSender mailSender) {
     this.mailSender = mailSender;
 }

 public void enviarAlerta(List<String> destinatarios, String ciudad, Float temperatura, Integer humedad) {

     AlertaClima alerta = new AlertaClima(destinatarios, ciudad, temperatura, humedad);
     SimpleMailMessage mail = new SimpleMailMessage();

     mail.setTo(alerta.escribirDestinatarios().toArray(new String[0]));
     mail.setSubject(alerta.escribirAsunto());
     mail.setText(alerta.escribirMensaje());

     mailSender.send(mail);
 }
}
