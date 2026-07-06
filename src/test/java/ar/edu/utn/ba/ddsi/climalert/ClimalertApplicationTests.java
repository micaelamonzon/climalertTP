package ar.edu.utn.ba.ddsi.climalert;

import ar.edu.utn.ba.ddsi.climalert.dto.ClimasActuales;
import ar.edu.utn.ba.ddsi.climalert.dto.RespuestaClimaDTO;
import ar.edu.utn.ba.ddsi.climalert.dto.UbicacionDTO;
import ar.edu.utn.ba.ddsi.climalert.entities.ClimaHistorico;
import ar.edu.utn.ba.ddsi.climalert.servicies.BuscadorDeClimas;
import ar.edu.utn.ba.ddsi.climalert.servicies.NotificadorEmail;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@SpringBootTest
class ClimalertApplicationTests {

	@MockitoBean
	private RestTemplate restTemplate; // MOCKEO EL CLIENTE HTTP

	@Autowired
	private BuscadorDeClimas buscadorDeClimas;

	@Test
	void buscarPorCiudadDevuelveClimaConAlerta() {

		// simulo rta de API
		UbicacionDTO ubicacionFicticia = new UbicacionDTO("Buenos Aires");
		ClimasActuales climaFicticio = new ClimasActuales(38.0, 70);
		RespuestaClimaDTO respuestaFicticia = new RespuestaClimaDTO(ubicacionFicticia, climaFicticio);

		when(restTemplate.getForObject(any(URI.class), eq(RespuestaClimaDTO.class)))
				.thenReturn(respuestaFicticia);

		RespuestaClimaDTO respuesta = buscadorDeClimas.buscarPorCiudad("Buenos Aires");

		assertThat(respuesta).isNotNull();
		assertThat(respuesta.getUbicacion().getNombre()).isEqualTo("Buenos Aires");
		assertThat(respuesta.getActual().getTemperatura()).isGreaterThan(35.0);
		assertThat(respuesta.getActual().getHumedad()).isGreaterThan(60);
	}
	@MockitoBean
	private JavaMailSender mailSender; // mockeo el mailSender, no se manda nada real

	@Autowired
	private NotificadorEmail notificadorEmail;

	@Test
	void enviarAlertaLlamaAlMailSender() {
		ClimaHistorico clima = new ClimaHistorico("Buenos Aires", 38.0, 70, LocalDateTime.now());

		notificadorEmail.enviarAlerta(clima);

		Mockito.verify(mailSender).send(Mockito.any(SimpleMailMessage.class));
	}
}