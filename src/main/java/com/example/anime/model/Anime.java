package com.example.anime.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "anime")
public class Anime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String categoria;

    @Column(name = "anilist_id")
    private Long anilistId;

    @Column(name = "estado")
    private String estado; 

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "proximo_ep_num")
    private Integer proximoEpNum;

    @Column(name = "proximo_ep_fecha")
    private LocalDateTime proximoEpFecha;

    @Column(name = "enlace_trailer")
    private String enlaceTrailer;

    @Column(name = "enlace_ver")
    private String enlaceVer;

    @Column(name = "cover_url")
    private String coverUrl;

    private Double valoracion;
    private String autor;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    private String miniatura;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "ultima_sincronizacion")
    private LocalDateTime ultimaSincronizacion;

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

    public Long getAnilistId() {
        return anilistId;
    }

    public void setAnilistId(Long anilistId) {
        this.anilistId = anilistId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Integer getProximoEpNum() {
        return proximoEpNum;
    }

    public void setProximoEpNum(Integer proximoEpNum) {
        this.proximoEpNum = proximoEpNum;
    }

    public LocalDateTime getProximoEpFecha() {
        return proximoEpFecha;
    }

    public void setProximoEpFecha(LocalDateTime proximoEpFecha) {
        this.proximoEpFecha = proximoEpFecha;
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

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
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

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getMiniatura() {
        return miniatura;
    }

    public void setMiniatura(String miniatura) {
        this.miniatura = miniatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getUltimaSincronizacion() {
        return ultimaSincronizacion;
    }

    public void setUltimaSincronizacion(LocalDateTime ultimaSincronizacion) {
        this.ultimaSincronizacion = ultimaSincronizacion;
    }
}
