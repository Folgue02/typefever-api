package io.github.folgue02.typefeverapi.app.general.controller;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.github.folgue02.typefeverapi.app.general.dto.ProblemDetail;
import io.github.folgue02.typefeverapi.app.steam.exceptions.UnknownSteamUserException;

@RestControllerAdvice
public class ExceptionsHandler {
	@ExceptionHandler(UnknownSteamUserException.class)
	ProblemDetail unknownSteamUser(UnknownSteamUserException ex) {
		return new ProblemDetail(
			"Steam user not found",
			ex.getMessage()
		);
	}
}
