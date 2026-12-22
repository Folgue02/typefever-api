package io.github.folgue02.typefeverapi.app.player.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import io.github.folgue02.typefeverapi.app.player.model.Player;
import io.github.folgue02.typefeverapi.app.player.repo.IPlayerRepository;
import io.github.folgue02.typefeverapi.app.steam.dto.SteamApiUserData;
import jakarta.transaction.Transactional;

@Service
public class PlayerService implements IPlayerService {
	private final IPlayerRepository playerRepo;

	public PlayerService(IPlayerRepository playerRepo) {
		this.playerRepo = playerRepo;
	}

	@Transactional
	@Override
	public Player findOrCreatePlayer(SteamApiUserData userData) {
		// Find
		long steamId = Long.valueOf(userData.steamId());
		var playerOpt = playerRepo.findBySteamId(steamId);
		if (playerOpt.isPresent())
			return playerOpt.get();

		// Or create
		Player player = new Player(steamId, userData.personaName(), userData.avatarFull());
		playerRepo.save(player);

		return player;
	}
}
