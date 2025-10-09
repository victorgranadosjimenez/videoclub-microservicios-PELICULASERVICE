package com.videoclub.peliculas.client;

import com.videoclub.peliculas.dto.IdiomaDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IdiomaClient {

    private final RestTemplate restTemplate;
    private final String baseUrl = "https://videoclub-microservicios-idiomaservice.onrender.com/idiomas";


    public IdiomaClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public IdiomaDTO getById(Long id) {
        try {
            return restTemplate.getForObject(baseUrl + "/" + id, IdiomaDTO.class);
        } catch (Exception e) {
            System.err.println("Error al obtener idioma: " + e.getMessage());
            return null;
        }
    }
}
