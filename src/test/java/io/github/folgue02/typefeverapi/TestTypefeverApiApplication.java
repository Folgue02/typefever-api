package io.github.folgue02.typefeverapi;

import org.springframework.boot.SpringApplication;

public class TestTypefeverApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(TypefeverApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
