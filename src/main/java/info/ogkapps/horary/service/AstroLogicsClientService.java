package info.ogkapps.horary.service;

import java.time.Instant;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import info.ogkapps.horary.dto.Ascendant;
import info.ogkapps.horary.dto.AstroLogicsResponseDTO;
import info.ogkapps.horary.dto.FreeAstroRequestDTO;
import info.ogkapps.horary.dto.FreeAstroResponseDTO;
import info.ogkapps.horary.dto.Houses;
import info.ogkapps.horary.dto.Planets;

@Service
public class AstroLogicsClientService {

	
	final private RestClient horaryRestClient;
	final private RestClient natalRestClient;
	private static final Logger LOGGER = LoggerFactory.getLogger(AstroLogicsClientService.class);

	@Value("${restclienthorary.key:0}")
	private String KEYH;

	@Value("${restclientnatal.key:0}")
	private String KEYN;

	public AstroLogicsClientService(@Qualifier("horaryRestClient") RestClient horaryRestClient, @Qualifier("natalRestClient") RestClient natalRestClient) {
		super();
		this.horaryRestClient = horaryRestClient;
		this.natalRestClient = natalRestClient;
		
	}

	public AstroLogicsResponseDTO fetchHorary(int number, Instant datetime, double lat, double lon) {

		LOGGER.info("Firing AstroLogicsAPI to get horary ascendent");
		return horaryRestClient.get()
		        .uri(uriBuilder -> uriBuilder
		                .path("/v1/kp/horary")
		                .queryParam("number", number)
		                .queryParam("datetime", datetime)
		                .queryParam("lat", lat)
		                .queryParam("lon", lon)
		                .build())
		        .header(HttpHeaders.AUTHORIZATION, "Bearer " + KEYH)
		        .retrieve()
		        .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
		            LOGGER.error("Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
		            throw new RuntimeException(
		                    "Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
		        })
		        .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
		            LOGGER.error("Server failed with status: " + res.getStatusCode() + res.getStatusCode() + " ( "
		                    + req.getURI() + " )");
		            throw new RuntimeException("Server failed with status: " + res.getStatusCode()
		                    + " ( " + req.getURI() + " )");
		        })
		        .body(AstroLogicsResponseDTO.class);

	}
	
	public FreeAstroResponseDTO fetchNatal(FreeAstroRequestDTO freeAstroRequestDTO) {
		
		return new FreeAstroResponseDTO(new Ascendant(185.5706, "Libra", 7), 
				List.of(new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"),
						new Planets("Sun", 18.187, "Aries", 1, 18.187, 1 ,false, "Venus"))
				, 
				List.of(new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706),
						new Houses(1,"Libra", 7, 185.5706)));
		
		
		
		
		
		/*
		LOGGER.info("Firing FreeAstroAPI to get natal ascendent");	
		return natalRestClient.post()
		        .uri("/api/v2/vedic/chart")
		        .contentType(MediaType.APPLICATION_JSON)
		        .header("x-api-key", KEYN)
		        .body(freeAstroRequestDTO)
		        .retrieve()
		        .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
		            LOGGER.error("Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
		            throw new RuntimeException(
		                    "Request failed with status: " + res.getStatusCode() + " ( " + req.getURI() + " )");
		        })
		        .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
		            LOGGER.error("Server failed with status: " + res.getStatusCode() + res.getStatusCode() + " ( "
		                    + req.getURI() + " )");
		            throw new RuntimeException("Server failed with status: " + res.getStatusCode()
		                    + " ( " + req.getURI() + " )");
		        })
		        .body(FreeAstroResponseDTO.class);
		 */
	}
}