package com.anime.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.anime.model.Favorito;

public interface FavoritoRepo extends JpaRepository<Favorito, Long> {
    boolean existsByAnimeId(Long animeId);
    Optional<Favorito> findByAnimeId(Long animeId);
    void deleteByAnimeId(Long animeId);
}
