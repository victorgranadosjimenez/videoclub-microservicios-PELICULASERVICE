package com.videoclub.peliculas.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "pelicula")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPelicula;

    private String titulo;
    private String descripcion;

    @JsonFormat(pattern = "yyyy", shape = JsonFormat.Shape.STRING)
    private Date anyoLanzamiento;

    private int duracion;

    // Referencias a otros microservicios
    private Long idIdioma;

    @ElementCollection
    private Set<Long> categorias = new HashSet<>();
}
