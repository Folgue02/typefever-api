package io.github.folgue02.typefeverapi.app.steam.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;

@Validated
@ConfigurationProperties("typefever.steam")
public class SteamProperties {
	@NotBlank
	public String api;
}
