package com.joange.cineapp.model;

import java.io.Serializable;

public class Anime implements Serializable {
    private Long id;
    private String nombre;
    private String categoria;
    private Double valoracion;
    private String autor;
    private String enlaceTrailer;
    private String enlaceVer;
    private String miniatura;
    private String coverUrl;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Double getValoracion() {
        return valoracion;
    }
    public void setValoracion(Double valoracion) {
        this.valoracion = valoracion;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public String getEnlaceTrailer() {
        return enlaceTrailer;
    }
    public void setEnlaceTrailer(String enlaceTrailer) {
        this.enlaceTrailer = enlaceTrailer;
    }
    public String getEnlaceVer() {
        return enlaceVer;
    }
    public void setEnlaceVer(String enlaceVer) {
        this.enlaceVer = enlaceVer;
    }
    public String getMiniatura() {
        return miniatura;
    }
    public void setMiniatura(String miniatura) {
        this.miniatura = miniatura;
    }
    public String getCoverUrl() {
        return coverUrl;
    }
    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }
}
