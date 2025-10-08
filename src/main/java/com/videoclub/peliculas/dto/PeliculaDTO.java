package com.videoclub.peliculas.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PeliculaDTO {
    private Long idPelicula;
    private String titulo;
    private String descripcion;
    private Integer duracion;
    private Integer anyoLanzamiento;
    private CategoriaDTO categoria;
    private IdiomaDTO idioma;
}
