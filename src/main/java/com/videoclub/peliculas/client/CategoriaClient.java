package com.videoclub.peliculas.client;

import com.videoclub.peliculas.dto.CategoriaDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CategoriaClient {

    private final RestTemplate restTemplate;
    private final String baseUrl = "https://videoclub-microservicios-categoriaservice.onrender.com/categorias";


    public CategoriaClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CategoriaDTO getById(Long id) {
        try {
            return restTemplate.getForObject(baseUrl + "/" + id, CategoriaDTO.class);
        } catch (Exception e) {
            System.err.println("Error al obtener categoría: " + e.getMessage());
            return null;
        }
    }
}
