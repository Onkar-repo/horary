package info.ogkapps.horary.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import info.ogkapps.horary.dto.AstroLogicsResponseDTO;
import info.ogkapps.horary.dto.FreeAstroRequestDTO;
import info.ogkapps.horary.dto.FreeAstroResponseDTO;

@Service
public class AstroLogicsClientService {

	
	final private RestClient horaryRestClient;
	final private RestClient natalRestClient;
	private static final Logger LOGGER = LoggerFactory.getLogger(AstroLogicsClientService.class);

	@Value("${restclienthorary.key:0}")
	private String KEY;

	public AstroLogicsClientService(@Qualifier("horaryRestClient") RestClient horaryRestClient, @Qualifier("natalRestClient") RestClient natalRestClient) {
		super();
		this.horaryRestClient = horaryRestClient;
		this.natalRestClient = natalRestClient;
		
	}

	public AstroLogicsResponseDTO fetchHorary(int number, String dateTime, double lat, double lon) {

		LOGGER.info("Firing AstroLogicsAPI to get horary ascendent");
		System.out.println(KEY);
		
		return horaryRestClient.get()
		        .uri(uriBuilder -> uriBuilder
		                .path("/v1/kp/horary")
		                .queryParam("number", number)
		                .queryParam("datetime", dateTime)
		                .queryParam("lat", lat)
		                .queryParam("lon", lon)
		                .build())
		        .header(HttpHeaders.AUTHORIZATION, "Bearer " + KEY)
		        .retrieve()
		        .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
		            LOGGER.error("Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
		            throw new RuntimeException(
		                    "Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
		        })
		        .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
		            LOGGER.error("Server failed with status: " + res.getStatusCode() + res.getStatusCode() + " ( "
		                    + req.getURI() + " )");
		            throw new RuntimeException("Server failed with status: " + res.getStatusCode() + res.getStatusCode()
		                    + " ( " + req.getURI() + " )");
		        })
		        .body(AstroLogicsResponseDTO.class);

	}
	
	public FreeAstroResponseDTO fetchNatal(FreeAstroRequestDTO freeAstroRequestDTO) {
		return null;
	}
}