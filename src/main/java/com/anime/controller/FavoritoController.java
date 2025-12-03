package com.anime.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anime.dto.ApiResponse;
import com.anime.service.FavoritoService;
import com.example.anime.model.Anime;

@RestController
@RequestMapping("/api/favoritos")
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    @GetMapping
    public ApiResponse<List<Anime>> listar() {
        return new ApiResponse<>(true, "Favoritos", favoritoService.findAll());
    }

    @GetMapping("/check/{id}")
    public ApiResponse<Boolean> check(@PathVariable Long id) {
        return new ApiResponse<>(true, "Estado", favoritoService.isFavorite(id));
    }

    @PostMapping("/{id}")
    public ApiResponse<Boolean> add(@PathVariable Long id) {
        boolean ok = favoritoService.add(id);
        return new ApiResponse<>(ok, ok ? "Agregado" : "No se pudo agregar", ok);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> remove(@PathVariable Long id) {
        boolean ok = favoritoService.remove(id);
        return new ApiResponse<>(ok, ok ? "Eliminado" : "No se pudo eliminar", ok);
    }
}
