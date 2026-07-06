package ar.edu.utn.ba.ddsi.climalert.servicies;

import ar.edu.utn.ba.ddsi.climalert.entities.ClimaHistorico;
import ar.edu.utn.ba.ddsi.climalert.repository.AlmacenamientoClimaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ProcesamientoAlertas {

    private static final double temp_limite = 35.0;
    private static final int humedad_limite = 60;

    private AlmacenamientoClimaRepository almacenamiento;
    private NotificadorEmail notificador;

    public ProcesamientoAlertas(AlmacenamientoClimaRepository almacenamiento, NotificadorEmail notificador) {
        this.almacenamiento = almacenamiento;
        this.notificador = notificador;
    }
    @Scheduled(fixedRate = 60000) // 1 minuto
    public void analizarUltimoClima() {
        ClimaHistorico ultimoClima = almacenamiento.obtenerUltimo();

        if (ultimoClima == null) {
            return; // todavía no hay ningún registro guardado
        }

        boolean esAlerta = ultimoClima.getTemperatura() > temp_limite
                && ultimoClima.getHumedad() > humedad_limite;

        if (esAlerta) {
            notificador.enviarAlerta(ultimoClima);
        }
    }
}

