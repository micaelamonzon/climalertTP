package ar.edu.utn.ba.ddsi.climalert.servicies;

import ar.edu.utn.ba.ddsi.climalert.entities.ClimaHistorico;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificadorEmail {

    private JavaMailSender enviarMail;

    private static List<String> Destinatarios =
            List.of(
                    "admin@clima.com",
                    "emergencias@clima.com",
                    "meteorologia@clima.com"
            );

    public NotificadorEmail(JavaMailSender enviarMail){
        this.enviarMail = enviarMail;
    }
    public void enviarAlerta(ClimaHistorico clima) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(Destinatarios.toArray(new String[0]));
        mensaje.setSubject("⚠ Alerta climática - " + clima.getCiudad());
        mensaje.setText(
                "Se detectó una condición climática crítica:\n\n" +
                        "Ciudad: " + clima.getCiudad() + "\n" +
                        "Temperatura: " + clima.getTemperatura() + "°C\n" +
                        "Humedad: " + clima.getHumedad() + "%\n" +
                        "Fecha y hora: " + clima.getFechaHora()
        );
        enviarMail.send(mensaje);
    }
}
