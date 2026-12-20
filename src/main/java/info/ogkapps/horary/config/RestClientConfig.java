package info.ogkapps.horary.config;

import java.net.http.HttpClient;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

	@Bean("horaryRestClient")
	public RestClient doConfigAndReturn(@Value("${restclienthorary.base-url}") String baseUrl,
			@Value("${restclienthorary.connect-timeout}") Duration connectTimeout,
			@Value("${restclienthorary.read-timeout}") Duration readTimeout) {

		HttpClient httpClient = HttpClient.newBuilder().connectTimeout(connectTimeout).build();

		JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
		requestFactory.setReadTimeout(readTimeout);

		return RestClient.builder().baseUrl(baseUrl).requestFactory(requestFactory)
				.defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE).build();
	}
	@Bean("natalRestClient")
	public RestClient doConfigAndReturn2(@Value("${restclientnatal.base-url}") String baseUrl,
			@Value("${restclientnatal.connect-timeout}") Duration connectTimeout,
			@Value("${restclientnatal.read-timeout}") Duration readTimeout) {

		HttpClient httpClient = HttpClient.newBuilder().connectTimeout(connectTimeout).build();

		JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
		requestFactory.setReadTimeout(readTimeout);

		return RestClient.builder().baseUrl(baseUrl).requestFactory(requestFactory)
				.defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE).build();
	}

}
