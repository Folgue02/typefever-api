package io.github.folgue02.typefeverapi.app.steam.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class SteamConfiguration {
	@Bean
	public RestClient steamRestClient(RestClient.Builder builder) {
		return builder.baseUrl("https://partner.steam-api.com")
			.build();
	}
}
