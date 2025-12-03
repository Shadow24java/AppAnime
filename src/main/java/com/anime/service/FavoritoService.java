package com.anime.service;

import java.util.List;

import com.example.anime.model.Anime;

public interface FavoritoService {
    List<Anime> findAll();
    boolean add(Long animeId);
    boolean remove(Long animeId);
    boolean isFavorite(Long animeId);
}
