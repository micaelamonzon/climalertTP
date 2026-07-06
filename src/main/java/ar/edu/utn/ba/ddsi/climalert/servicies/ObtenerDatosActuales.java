package ar.edu.utn.ba.ddsi.climalert.servicies;

import ar.edu.utn.ba.ddsi.climalert.dto.RespuestaClimaDTO;
import ar.edu.utn.ba.ddsi.climalert.entities.ClimaHistorico;
import ar.edu.utn.ba.ddsi.climalert.repository.AlmacenamientoClimaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ObtenerDatosActuales {

    private BuscadorDeClimas buscadorDeClimas;
    private AlmacenamientoClimaRepository almacenamiento;

    private static final String CIUDAD = "CABA";

    public ObtenerDatosActuales(BuscadorDeClimas buscadorDeClimas, AlmacenamientoClimaRepository almacenamiento){
        this.buscadorDeClimas = buscadorDeClimas;
        this.almacenamiento = almacenamiento;
    }
    
    @Scheduled(fixedRate = 30000)
    public void obtenerYGuardarClima(){
        RespuestaClimaDTO respuesta = buscadorDeClimas.buscarPorCiudad(CIUDAD);

        ClimaHistorico registro = new ClimaHistorico(
                respuesta.getUbicacion().getNombre(),
                respuesta.getActual().getTemperatura(),
                respuesta.getActual().getHumedad(),
                LocalDateTime.now()
        );

        almacenamiento.guardar(registro);
    }

}
