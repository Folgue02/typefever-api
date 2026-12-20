package io.github.folgue02.typefeverapi.app.auth.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.folgue02.typefeverapi.app.auth.dto.AuthResponse;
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

	public AuthController(ITicketVerifierService ticketVerifier, ISteamUserService steamUserService) {
		this.ticketVerifier = ticketVerifier;
		this.steamUserService = steamUserService;
	}

	@PostMapping("steam")
	public AuthResponse steamAuth(String ticket, String gameVersion) throws UnknownSteamUserException {
		// TODO: Check game version, in the future

		long userSteamId = ticketVerifier.verifyTicket(ticket);
		List<SteamApiUserData> steamUserData = steamUserService.steamUserData(List.of(userSteamId));

		if (steamUserData.isEmpty()) {
			log.trace("Ticket verified for " + userSteamId + ", but no profile found for it in the API.");
			throw new UnknownSteamUserException();
		}

		return null;
	}
}
