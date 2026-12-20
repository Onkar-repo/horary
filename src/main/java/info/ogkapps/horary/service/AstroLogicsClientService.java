package info.ogkapps.horary.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import info.ogkapps.horary.dto.AstroLogicsResponseDTO;

@Service
public class AstroLogicsClientService {

	final private RestClient restClient;
	private static final Logger LOGGER = LoggerFactory.getLogger(AstroLogicsClientService.class);

	@Value("${restclienthorary.key:0}")
	private static String KEY;

	public AstroLogicsClientService(RestClient restClient) {
		super();
		this.restClient = restClient;
	}

	public AstroLogicsResponseDTO fetch(int number, String dateTime, double lat, double lon) {

		LOGGER.info("Firing AstroLogicsAPI to get horary ascendent");

		return restClient.get().uri("/v1/kp/horary").header(HttpHeaders.AUTHORIZATION, "Bearer " + KEY).retrieve()
				.onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
					LOGGER.error("Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
					throw new RuntimeException(
							"Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
				}).onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
					LOGGER.error("Server failed with status: " + res.getStatusCode() + res.getStatusCode() + " ( "
							+ req.getURI() + " )");
					throw new RuntimeException("Server failed with status: " + res.getStatusCode() + res.getStatusCode()
							+ " ( " + req.getURI() + " )");
				}).body(AstroLogicsResponseDTO.class);
	}
}
