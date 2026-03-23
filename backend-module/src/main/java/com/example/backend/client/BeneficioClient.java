package com.example.backend.client;

import com.example.backend.dto.BeneficioDto;
import com.example.backend.dto.TransferenciaDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;

@Component
public class BeneficioClient {

    private final RestTemplate restTemplate;

    @Value("${integration.ejb.base-url}")
    private String baseUrl;

    public BeneficioClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<BeneficioDto> listar() {
        String url = baseUrl + "/v1/beneficios";

        ResponseEntity<List<BeneficioDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<BeneficioDto>>() {}
        );

        return response.getBody();
    }

    public BeneficioDto buscarPorId(Long id) {
        String url = baseUrl + "/v1/beneficios/" + id;
        return restTemplate.getForObject(url, BeneficioDto.class);
    }

    public BeneficioDto criar(BeneficioDto dto) {
        String url = baseUrl + "/v1/beneficios";
        return restTemplate.postForObject(url, dto, BeneficioDto.class);
    }

    public void atualizar(Long id, BeneficioDto dto) {
        String url = baseUrl + "/v1/beneficios/" + id;
        restTemplate.put(url, dto);
    }

    public void deletar(Long id) {
        String url = baseUrl + "/v1/beneficios/" + id;
        restTemplate.delete(url);
    }

    public void transfer(TransferenciaDto request) {
        String url = baseUrl + "/v1/beneficios/transferir";
        restTemplate.postForEntity(url, request, String.class);
    }
}