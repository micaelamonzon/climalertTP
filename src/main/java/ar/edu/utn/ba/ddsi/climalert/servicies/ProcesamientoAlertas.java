package ar.edu.utn.ba.ddsi.climalert.servicies;

import ar.edu.utn.ba.ddsi.climalert.repository.AlmacenamientoClima;
import org.springframework.stereotype.Component;

@Component
public class ProcesamientoAlertas {

    private static final double temp_limite = 35.0;
    private static final int humedad_limite = 60;

    private AlmacenamientoClima almacenamiento;
    private NotificadorEmail notificador;
}
