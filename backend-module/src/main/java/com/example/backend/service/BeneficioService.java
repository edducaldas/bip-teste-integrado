package com.example.backend.service;

import com.example.backend.client.BeneficioClient;
import com.example.backend.dto.BeneficioDto;
import com.example.backend.dto.TransferenciaDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BeneficioService {

    private final BeneficioClient client;

    public BeneficioService(BeneficioClient client) {
        this.client = client;
    }

    public List<BeneficioDto> listar() {
        return client.listar();
    }

    public BeneficioDto buscarPorId(Long id) {
        return client.buscarPorId(id);
    }

    public BeneficioDto criar(BeneficioDto dto) {
        return client.criar(dto);
    }

    public void atualizar(Long id, BeneficioDto dto) {
        client.atualizar(id, dto);
    }

    public void deletar(Long id) {
        client.deletar(id);
    }

    public void transferir(TransferenciaDto transferenciaDto) {
        client.transfer(transferenciaDto);
    }
}