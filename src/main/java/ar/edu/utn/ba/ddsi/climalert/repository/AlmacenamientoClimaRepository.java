package ar.edu.utn.ba.ddsi.climalert.repository;

import ar.edu.utn.ba.ddsi.climalert.entities.ClimaHistorico;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AlmacenamientoClimaRepository {
    private final List<ClimaHistorico> historico = new ArrayList<>();

    public void guardar(ClimaHistorico clima){
        historico.add(clima);
    }

    public List<ClimaHistorico> obtenerTodos(){
        return List.copyOf(historico);
    }

    public ClimaHistorico obtenerUltimo(){
        if (historico.isEmpty()) {
            return null;
        }
        return historico.getLast();
    }
}
