package com.example.backend.service;

import com.example.backend.client.BeneficioClient;

import com.example.backend.dto.TransferenciaDto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

class BeneficioServiceTest {

    @Test
    void deveChamarClientTransfer() {

        BeneficioClient client = Mockito.mock(BeneficioClient.class);
        BeneficioService service = new BeneficioService(client);

        TransferenciaDto request = new TransferenciaDto();
        request.setFromId(1L);
        request.setToId(2L);
        request.setAmount(new BigDecimal("10"));

        service.transfer(request);

        Mockito.verify(client).transfer(Mockito.any());
    }
}