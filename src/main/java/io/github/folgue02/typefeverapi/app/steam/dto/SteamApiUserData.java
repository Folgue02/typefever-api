package io.github.folgue02.typefeverapi.app.steam.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SteamApiUserData(
	@JsonProperty("steamid") String steamId,
	@JsonProperty("communityvisibilitystate") int communityVisibilityState,
	@JsonProperty("profileState") int profileState,
	@JsonProperty("personaname") String personaName,
	@JsonProperty("lastlogoff") long lastLogoff,
	@JsonProperty("profileurl") String profileUrl,
	@JsonProperty("avatar") String avatar,
	@JsonProperty("avatarmedium") String avatarMedium,
	@JsonProperty("avatarfull") String avatarFull
) {}
