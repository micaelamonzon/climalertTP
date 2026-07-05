package ar.edu.utn.ba.ddsi.climalert.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClimaHistorico {
    private String ciudad;
    private Double temperatura;
    private Integer humedad;
    private LocalDateTime fechaHora;
}
