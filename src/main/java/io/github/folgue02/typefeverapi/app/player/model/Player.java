package io.github.folgue02.typefeverapi.app.player.model;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Player {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id;
}
