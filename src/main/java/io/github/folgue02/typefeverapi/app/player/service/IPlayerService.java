package io.github.folgue02.typefeverapi.app.player.service;

import io.github.folgue02.typefeverapi.app.player.model.Player;
import io.github.folgue02.typefeverapi.app.steam.dto.SteamApiUserData;

public interface IPlayerService {
	public Player findOrCreatePlayer(SteamApiUserData userData);
}
