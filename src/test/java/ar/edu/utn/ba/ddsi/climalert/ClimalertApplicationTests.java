package ar.edu.utn.ba.ddsi.climalert;

import ar.edu.utn.ba.ddsi.climalert.dto.ClimasActuales;
import ar.edu.utn.ba.ddsi.climalert.servicies.BuscadorDeClimas;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.client.RestTemplate;

import java.net.URI;

import static org.mockito.Mockito
import static org.mockito.Mockito.when;*;

@SpringBootTest
class ClimalertApplicationTests {

	@MockitoBean
	private RestTemplate restTemplate; // MOCKEO EL CLIENTE HTTP

	@Autowired
	private BuscadorDeClimas buscadorDeClimas;

	@Test
	void buscarPorNombreDevuelveCABA() {

		// simulo rta de API
		ClimasActuales climaFicticio = new ClimasActuales("38.0", "70.0", "Buenos Aires");

		when(restTemplate.getForObject(any(URI.class), eq(ClimasActuales.class)))
				.thenReturn(climaFicticio);

		var opt = buscadorDeClimas.buscarPorCiudad("Buenos Aires");


		assertThat(opt).isPresent();
		assertThat(opt.get().getNombre()).isEqualTo("Buenos Aires");
		assertThat(Double.parseDouble(opt.get().getTemperatura())).isGreaterThan(35.0);
		assertThat(Double.parseDouble(opt.get().getHumedad())).isGreaterThan(60.0);
	}

}
