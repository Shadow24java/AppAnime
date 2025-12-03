package com.anime.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.anime.repository.AnimeRepo;
import com.anime.repository.FavoritoRepo;
import com.anime.service.FavoritoService;
import com.example.anime.model.Anime;
import com.example.anime.model.Favorito;

@Service
public class FavoritoServiceImpl implements FavoritoService {

    @Autowired
    private FavoritoRepo favoritoRepo;

    @Autowired
    private AnimeRepo animeRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Anime> findAll() {
        return favoritoRepo.findAll().stream().map(Favorito::getAnime).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public boolean add(Long animeId) {
        if (animeId == null) return false;
        if (favoritoRepo.existsByAnimeId(animeId)) {
            return true;
        }
        Anime anime = animeRepo.findById(animeId).orElse(null);
        if (anime == null) {
            return false;
        }
        favoritoRepo.save(new Favorito(anime));
        return true;
    }

    @Override
    @Transactional
    public boolean remove(Long animeId) {
        if (animeId == null) return false;
        if (!favoritoRepo.existsByAnimeId(animeId)) {
            return false;
        }
        favoritoRepo.deleteByAnimeId(animeId);
        return true;
    }

    @Override
    public boolean isFavorite(Long animeId) {
        if (animeId == null) return false;
        return favoritoRepo.existsByAnimeId(animeId);
    }
}
