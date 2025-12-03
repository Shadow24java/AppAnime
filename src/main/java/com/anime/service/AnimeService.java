package com.anime.service;


import java.util.List;

import com.example.anime.model.Anime;


public interface AnimeService {
	List<Anime> findAll();
	Anime findById(Long id);
	List<Anime> findByCategoria(String categoria);
	Anime findByAnilistId(Long anilistId);
	List<Anime> findByEstado(String estado);
	List<Anime> findEnEmision();
	List<Anime> findEnEmisionIncluyendoNulos();
}
