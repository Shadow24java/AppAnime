package com.AppAnime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication(scanBasePackages = {"com.anime", "com.example.anime", "com.AppAnime"})
@EnableJpaRepositories(basePackages = {"com.anime.repository"})
@EntityScan(basePackages = {"com.example.anime.model"})
public class BuscaAnimeApplication {

	public static void main(String[] args) {
		SpringApplication.run(BuscaAnimeApplication.class, args);
	}

}
