package com.anime.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anime.dto.ApiResponse;
import com.anime.service.AnimeService;
import com.example.anime.model.Anime;

@RestController
@RequestMapping("/api/animes")
public class AnimeController{
	
	@Autowired
	private AnimeService animeService;
	
	public AnimeController(AnimeService animeService) {
		this.animeService = animeService;
	}
	
	@GetMapping
	public ApiResponse<List<Anime>> getAll(){
		return new ApiResponse<>(true, "Listado", animeService.findAll());
	}
	
	@GetMapping("/{id}")
	public ApiResponse<Anime> getById(@PathVariable Long id){
		Anime a = animeService.findById(id);
		if (a == null) return new ApiResponse<>(false, "No encontrado", null);
		return new ApiResponse<>(true, "Encontrado", a);
	}
	
	@GetMapping("/categoria/{categoria}")
	public ApiResponse<List<Anime>> getByCategoria(@PathVariable String categoria){
		return new ApiResponse<>(true, "Filtrado", animeService.findByCategoria(categoria));
	}

	@GetMapping("/anilist/{anilistId}")
	public ApiResponse<Anime> getByAnilist(@PathVariable Long anilistId){
		Anime a = animeService.findByAnilistId(anilistId);
		if (a == null) return new ApiResponse<>(false, "No encontrado", null);
		return new ApiResponse<>(true, "Encontrado", a);
	}

	@GetMapping("/emision")
	public ApiResponse<List<Anime>> getEnEmision(){
		return new ApiResponse<>(true, "En emision", animeService.findEnEmision());
	}

	
}
