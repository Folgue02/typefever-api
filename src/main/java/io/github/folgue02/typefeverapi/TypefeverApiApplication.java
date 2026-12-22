package io.github.folgue02.typefeverapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@ConfigurationPropertiesScan
@SpringBootApplication
public class TypefeverApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TypefeverApiApplication.class, args);
	}

}
