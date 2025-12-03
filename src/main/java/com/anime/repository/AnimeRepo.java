package com.anime.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.anime.model.Anime;

import java.util.List;
import java.util.Optional;


public interface AnimeRepo extends JpaRepository<Anime, Long> {
    List<Anime> findByCategoriaIgnoreCase(String categoria);
    Optional<Anime> findByAnilistId(Long anilistId);
    List<Anime> findByEstado(String estado);
    List<Anime> findByEstadoIsNullOrEstado(String estado);

}
