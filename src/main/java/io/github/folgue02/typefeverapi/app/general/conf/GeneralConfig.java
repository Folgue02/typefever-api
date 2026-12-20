package io.github.folgue02.typefeverapi.app.general.conf;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeneralConfig {
	@Bean
	public Clock clock() {
		return Clock.systemUTC();
	}
}
