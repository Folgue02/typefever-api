package io.github.folgue02.typefeverapi.app.steam.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import io.github.folgue02.typefeverapi.app.steam.conf.SteamConfiguration;
import io.github.folgue02.typefeverapi.app.steam.conf.SteamProperties;
import io.github.folgue02.typefeverapi.app.steam.dto.SteamApiUserData;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@Service
public class SteamUserService implements ISteamUserService {
	public static final String PLAYER_DATA_ENDPOINT = "/ISteamUser/GetPlayerSummaries/v2";

	private final SteamProperties steamProperties;
	private final SteamConfiguration steamConfiguration;
	private final RestClient steamRestClient;
	private final JsonMapper jsonMapper;

	public SteamUserService(
		SteamProperties steamProperties,
		SteamConfiguration steamConfiguration,
		RestClient steamRestClient,
		JsonMapper jsonMapper
	) {
		this.steamProperties = steamProperties;
		this.steamConfiguration = steamConfiguration;
		this.steamRestClient = steamRestClient;
		this.jsonMapper = jsonMapper;
	}

	@Override
	public List<SteamApiUserData> steamUserData(List<Long> steamIds) {
		String steamIdList = steamIds.stream()
			.map(String::valueOf)
			.collect(Collectors.joining(","));

		var body = steamRestClient.method(HttpMethod.GET)
			.uri(uri -> uri.path(PLAYER_DATA_ENDPOINT)
				.queryParam("key", steamProperties.getApi())
				.queryParam("steamids", steamIdList)
				.build()
			)
			.retrieve()
			.body(JsonNode.class);
		body.at("/response/players");
		return jsonMapper.convertValue(body.at("/response/players"), new TypeReference<List<SteamApiUserData>>() {});
	}
}
