package com.anime.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anime.repository.AnimeRepo;
import com.anime.service.AnimeService;
import com.example.anime.model.Anime;

@Service
public class AnimeServiceImple implements AnimeService{

	@Autowired
	AnimeRepo animeRepositorio;
	
	@Override
	public List<Anime> findAll() {
		return animeRepositorio.findAll();
	}

	@Override
	public Anime findById(Long id) {
		return animeRepositorio.findById(id).orElse(null);
	}

	@Override
	public List<Anime> findByCategoria(String categoria) {
		return animeRepositorio.findByCategoriaIgnoreCase(categoria);
	}

	@Override
	public Anime findByAnilistId(Long anilistId) {
		return animeRepositorio.findByAnilistId(anilistId).orElse(null);
	}

	@Override
	public List<Anime> findByEstado(String estado) {
		return animeRepositorio.findByEstado(estado);
	}

	@Override
	public List<Anime> findEnEmision() {
		return animeRepositorio.findByEstado("RELEASING");
	}

	@Override
	public List<Anime> findEnEmisionIncluyendoNulos() {
		return animeRepositorio.findByEstadoIsNullOrEstado("RELEASING");
	}

}
