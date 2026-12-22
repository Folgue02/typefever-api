package io.github.folgue02.typefeverapi.app.player.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.folgue02.typefeverapi.app.player.model.Player;

@Repository
public interface IPlayerRepository extends JpaRepository<Player, Long> {
	Optional<Player> findBySteamId(long steamId);
}
