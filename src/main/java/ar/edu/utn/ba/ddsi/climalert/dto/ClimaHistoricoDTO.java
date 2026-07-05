package ar.edu.utn.ba.ddsi.climalert.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClimaHistoricoDTO {
    private String ciudad;
    private Double temperatura;
    private Integer humedad;
    private LocalDateTime fechaHora;
}
