package io.github.folgue02.typefeverapi.app.auth.dto;

public record UserData(
	long steamId,
	String displayName,
	String avatarUrl
) {
}
