package io.github.folgue02.typefeverapi.app.auth.dto;

public record AuthResponse(
	String accessToken,
	String expiresAt,
	/** Always Bearer */
	String tokenType,
	UserData player,
	String minGameVersion
) {}
