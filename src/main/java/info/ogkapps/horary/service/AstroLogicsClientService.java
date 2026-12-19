package info.ogkapps.horary.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import info.ogkapps.horary.dto.AstroLogicsResponseDTO;

@Service
public class AstroLogicsClientService {

	final private RestClient restClient;

	@Value("${restclienthorary.key:0}")
	private static String KEY;

	public AstroLogicsClientService(RestClient restClient) {
		super();
		this.restClient = restClient;
	}

	public AstroLogicsResponseDTO fetch(int number, String dateTime, double lat, double lon) {

		return restClient.get()
				.uri("/v1/kp/horary")
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + KEY)
				.retrieve()
				.onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
					throw new RuntimeException("Request failed with status: " + res.getStatusCode());
				})
				.onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
					throw new RuntimeException("Order service error: " + res.getStatusCode());
				})
				.body(AstroLogicsResponseDTO.class);
	}
}
