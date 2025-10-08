package com.videoclub.peliculas.service;

import com.videoclub.peliculas.client.CategoriaClient;
import com.videoclub.peliculas.client.IdiomaClient;
import com.videoclub.peliculas.dto.CategoriaDTO;
import com.videoclub.peliculas.dto.IdiomaDTO;
import com.videoclub.peliculas.dto.PeliculaDTO;
import com.videoclub.peliculas.model.Pelicula;
import com.videoclub.peliculas.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PeliculaService {

    private final PeliculaRepository repo;
    private final CategoriaClient categoriaClient;
    private final IdiomaClient idiomaClient;

    public PeliculaService(PeliculaRepository repo, CategoriaClient categoriaClient, IdiomaClient idiomaClient) {
        this.repo = repo;
        this.categoriaClient = categoriaClient;
        this.idiomaClient = idiomaClient;
    }

    public List<Pelicula> all() {
        return repo.findAll();
    }

    public Pelicula one(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Pelicula save(Pelicula p) {
        return repo.save(p);
    }

    public Pelicula replace(Long id, Pelicula nueva) {
        return repo.findById(id)
                .map(p -> {
                    p.setTitulo(nueva.getTitulo());
                    p.setDescripcion(nueva.getDescripcion());
                    p.setDuracion(nueva.getDuracion());
                    p.setAnyoLanzamiento(nueva.getAnyoLanzamiento());
                    p.setIdIdioma(nueva.getIdIdioma());
                    p.setCategorias(nueva.getCategorias());
                    return repo.save(p);
                })
                .orElseGet(() -> {
                    nueva.setIdPelicula(id);
                    return repo.save(nueva);
                });
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    // ✅ Nuevo metodo: devuelve películas enriquecidas con datos de otros servicios
    public List<PeliculaDTO> allWithDetails() {
        return repo.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private PeliculaDTO mapToDTO(Pelicula p) {
        CategoriaDTO categoria = null;
        IdiomaDTO idioma = null;

        if (p.getCategorias() != null && !p.getCategorias().isEmpty()) {
            Long idCategoria = p.getCategorias().iterator().next();
            categoria = categoriaClient.getById(idCategoria);
        }


        if (p.getIdIdioma() != null) {
            idioma = idiomaClient.getById(p.getIdIdioma());
        }

        Integer anyo = null;
        if (p.getAnyoLanzamiento() != null) {
            anyo = p.getAnyoLanzamiento().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .getYear();
        }

        return PeliculaDTO.builder()
                .idPelicula(p.getIdPelicula())
                .titulo(p.getTitulo())
                .descripcion(p.getDescripcion())
                .duracion(p.getDuracion())
                .anyoLanzamiento(anyo)
                .categoria(categoria)
                .idioma(idioma)
                .build();

    }
}
