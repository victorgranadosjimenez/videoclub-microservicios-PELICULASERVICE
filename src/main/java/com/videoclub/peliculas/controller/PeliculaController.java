package com.videoclub.peliculas.controller;

import com.videoclub.peliculas.dto.PeliculaDTO;
import com.videoclub.peliculas.model.Pelicula;
import com.videoclub.peliculas.service.PeliculaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
@CrossOrigin(origins = "*")
public class PeliculaController {

    private final PeliculaService service;

    public PeliculaController(PeliculaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pelicula> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Pelicula one(@PathVariable Long id) {
        return service.one(id);
    }

    @PostMapping
    public Pelicula newPelicula(@RequestBody Pelicula p) {
        return service.save(p);
    }

    @PutMapping("/{id}")
    public Pelicula replace(@PathVariable Long id, @RequestBody Pelicula p) {
        return service.replace(id, p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Nuevo endpoint: devuelve películas enriquecidas con categoría e idioma
    @GetMapping("/detalles")
    public List<PeliculaDTO> allWithDetails() {
        return service.allWithDetails();
    }
}
