package com.example.backend.controller;

import com.example.backend.dto.BeneficioDto;

import com.example.backend.dto.TransferenciaDto;
import com.example.backend.service.BeneficioService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/beneficios")
public class BeneficioController {

    private final BeneficioService service;

    public BeneficioController(BeneficioService service) {
        this.service = service;
    }

    @Operation(summary = "Lista benefícios")
    @GetMapping
    public List<BeneficioDto> listar() {
        return service.listar();
    }

    @Operation(summary = "Busca benefício por id")
    @GetMapping("/{id}")
    public BeneficioDto buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Busca benefício por id")
    @PostMapping
    public BeneficioDto criar(@RequestBody BeneficioDto dto) {
        return service.criar(dto);
    }

    @Operation(summary = "Atualiza um benefício")
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody BeneficioDto dto) {
        service.atualizar(id, dto);
        return ResponseEntity.ok().body(Map.of("mensagem", "Benefício atualizado com sucesso."));
    }

    @Operation(summary = "Remove um benefício")
    @DeleteMapping("/{id}")
    public ResponseEntity<?>  deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok().body(Map.of("mensagem", "Benefício removido com sucesso!"));
    }

    @Operation(summary = "Realiza transferência entre benefícios")
    @PostMapping("/transferir")
    public ResponseEntity<?> transferir(@RequestBody TransferenciaDto request) {
        service.transferir(request);
        return ResponseEntity.ok(Map.of("mensagem", "Transferência realizada com sucesso."));
    }


}