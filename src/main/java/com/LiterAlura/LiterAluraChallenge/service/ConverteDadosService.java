package com.LiterAlura.LiterAluraChallenge.service;

import com.LiterAlura.LiterAluraChallenge.dto.GutendexResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class ConverteDadosService {
    // ObjectMapper é a classe do Jackson que faz a "mágica" da conversão
    private final ObjectMapper objectMapper = new ObjectMapper();

    public GutendexResponse converterDados(String json) {
        try {
            return objectMapper.readValue(json, GutendexResponse.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erro ao converter JSON para o objeto: " + e.getMessage(), e);
        }
    }
}