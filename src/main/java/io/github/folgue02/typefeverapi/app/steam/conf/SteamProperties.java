package io.github.folgue02.typefeverapi.app.steam.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Validated
@ConfigurationProperties("typefever.steam")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SteamProperties {
	@NotBlank
	private String api;
}
