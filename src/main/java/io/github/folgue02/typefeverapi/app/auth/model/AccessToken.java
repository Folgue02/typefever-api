package io.github.folgue02.typefeverapi.app.auth.model;

import java.time.Instant;

public record AccessToken(
	String value,
	Instant expiresAt
) {}
