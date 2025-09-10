package ru.steamwave.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories
@SpringBootApplication
public class SteamWaveWebSiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(SteamWaveWebSiteApplication.class, args);
	}

}
