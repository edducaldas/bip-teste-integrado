package com.example.backend.exception;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpStatusCodeException;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpStatusCodeException.class)
    public ResponseEntity<?> handleHttpStatusCodeException(HttpStatusCodeException ex) {
        String mensagem = "Erro no serviço remoto.";

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(ex.getResponseBodyAsString());
            if (json.has("mensagem")) {
                mensagem = json.get("mensagem").asText();
            }
        } catch (Exception ignored) {
        }

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(Map.of("mensagem", mensagem));
    }
}