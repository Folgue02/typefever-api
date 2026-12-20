package io.github.folgue02.typefeverapi.app.steam.service;

import java.util.List;

import io.github.folgue02.typefeverapi.app.steam.dto.SteamApiUserData;

public interface ISteamUserService {
	/**
	 * Fetches the information of the user.
	 *
	 * @param steamIds List of profiles to fetch.
	 * @return List of profiles found, if one or none of the profiles are found,
	 * no exception is thrown, the list just doesn't bring that profile.
	 */
	List<SteamApiUserData> steamUserData(List<Long> steamIds);
}
