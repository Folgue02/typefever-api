package io.github.folgue02.typefeverapi.app.auth.conf;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Validated
@ConfigurationProperties("typefever.auth.jwt")
public record JwtProperties(
	@NotBlank String issuer,
	@NotNull Duration ttl,
	@NotBlank String secret
) {}
