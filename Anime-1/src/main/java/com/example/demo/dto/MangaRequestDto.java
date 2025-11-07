package com.example.demo.dto;


import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class MangaRequestDto {
    @NotBlank(message = "El campo nombre es obligatorio")
    private String nombre;

    @NotNull(message = "El campo fechaLanzamiento es obligatorio")
    private String fechaLanzamiento;

    @NotNull(message = "El campo temporadas es obligatorio")
    private Integer temporadas;

    @NotNull(message = "El campo paisId es obligatorio")
    private Long paisId;

    @NotNull(message = "El campo tipoId es obligatorio")
    private Long tipoId;

    @NotNull(message = "El campo anime es obligatorio")
    private Boolean anime;

    @NotNull(message = "El campo juego es obligatorio")
    private Boolean juego;

    @NotNull(message = "El campo pelicula es obligatorio")
    private Boolean pelicula;
}
