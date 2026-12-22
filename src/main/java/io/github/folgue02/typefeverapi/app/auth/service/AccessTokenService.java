package io.github.folgue02.typefeverapi.app.auth.service;

import java.time.Clock;
import java.time.Instant;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import io.github.folgue02.typefeverapi.app.auth.conf.JwtProperties;
import io.github.folgue02.typefeverapi.app.auth.model.AccessToken;

@Service
public class AccessTokenService {
	private final JwtEncoder jwtEncoder;
	private final JwtProperties jwtProperties;
	private final Clock clock;

	public AccessTokenService(JwtEncoder encoder, JwtProperties properties, Clock clock) {
		this.jwtEncoder = encoder;
		this.jwtProperties = properties;
		this.clock = clock;
	}

	/**
	 * Creates a new token for a client.
	 *
	 * @param steamId ID of the user
	 * @return Valid JWT token.
	 */
	public AccessToken issue(Long steamId) {
		Instant issuedAt = clock.instant();
		Instant expiresAt = issuedAt.plus(jwtProperties.ttl());

		JwtClaimsSet claims = JwtClaimsSet.builder()
			.issuer(jwtProperties.issuer())
			.subject(steamId.toString())
			.issuedAt(issuedAt)
			.expiresAt(expiresAt)
			.build();

		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();

		return new AccessToken(token, expiresAt);
	}
}
