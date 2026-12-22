package io.github.folgue02.typefeverapi.app.auth.controller;

import java.util.List;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.folgue02.typefeverapi.app.Globals;
import io.github.folgue02.typefeverapi.app.auth.dto.AuthResponse;
import io.github.folgue02.typefeverapi.app.auth.dto.UserData;
import io.github.folgue02.typefeverapi.app.auth.model.AccessToken;
import io.github.folgue02.typefeverapi.app.auth.service.AccessTokenService;
import io.github.folgue02.typefeverapi.app.player.model.Player;
import io.github.folgue02.typefeverapi.app.player.service.IPlayerService;
import io.github.folgue02.typefeverapi.app.steam.dto.SteamApiUserData;
import io.github.folgue02.typefeverapi.app.steam.exceptions.UnknownSteamUserException;
import io.github.folgue02.typefeverapi.app.steam.service.ISteamUserService;
import io.github.folgue02.typefeverapi.app.steam.service.ITicketVerifierService;
import io.github.folgue02.typefeverapi.framework.controller.BaseController;

@RestController
@RequestMapping("/v1/auth/")
public class AuthController extends BaseController{
	private final ITicketVerifierService ticketVerifier;
	private final ISteamUserService steamUserService;
	private final IPlayerService playerService;
	private final AccessTokenService accessTokenService;

	public AuthController(ITicketVerifierService ticketVerifier,
			ISteamUserService steamUserService,
			IPlayerService playerService,
			AccessTokenService accessTokenService) {
		this.ticketVerifier = ticketVerifier;
		this.steamUserService = steamUserService;
		this.playerService = playerService;
		this.accessTokenService = accessTokenService;
	}

	@PostMapping("steam")
	public AuthResponse steamAuth(long ticket, String gameVersion) throws UnknownSteamUserException {
		// TODO: Check game version, in the future

		long userSteamId = ticketVerifier.verifyTicket(ticket);
		List<SteamApiUserData> steamUserData = steamUserService.steamUserData(List.of(userSteamId));

		if (steamUserData.isEmpty()) {
			log.trace("Ticket verified for " + userSteamId + ", but no profile found for it in the API.");
			throw new UnknownSteamUserException();
		}

		Player player = playerService.findOrCreatePlayer(steamUserData.get(0));
		AccessToken accessToken = accessTokenService.issue(player.getSteamId());
		return new AuthResponse(
			accessToken.value(),
			Long.toString(accessToken.expiresAt().getEpochSecond()),
			"Bearer",
			new UserData(player.getSteamId(), player.getDisplayName(), player.getAvatarUrl()),
			Globals.MIN_GAME_VERSION_ALLOWED
		);
	}
}
