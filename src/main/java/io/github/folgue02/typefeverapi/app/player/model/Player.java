package io.github.folgue02.typefeverapi.app.player.model;

import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "players")
public class Player {

	public Player(long steamId, String displayName, String avatarUrl) {
		this.steamId = steamId;
		this.displayName = displayName;
		this.avatarUrl = avatarUrl;
		this.xp = 0L;
		this.secondsTyped = 0L;
		this.hiddenFromBoards = false;
		this.createdAt = Instant.now();
	}

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id;
	private Long steamId;
	private String displayName;
	private String avatarUrl;
	private Long xp;
	private Long secondsTyped;
	private Boolean hiddenFromBoards;
	private Instant createdAt;
}
