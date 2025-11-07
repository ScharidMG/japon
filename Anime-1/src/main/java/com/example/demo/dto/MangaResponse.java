package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MangaResponse {
    private Long id;
    private String nombre;
    private String fechaLanzamiento;
    private Integer temporadas;
    private String pais;
    private Boolean anime;
    private Boolean juego;
    private Boolean pelicula;
    private String tipo;
}

