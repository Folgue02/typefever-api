package io.github.folgue02.typefeverapi.app.steam.exceptions;

public class UnknownSteamUserException extends Exception {
	public UnknownSteamUserException() {
		super("No such user found using the Steam API.");
	}
}
