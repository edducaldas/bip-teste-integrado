package com.example.ejb.resource;

import com.example.ejb.dto.TransferenciaDto;
import com.example.ejb.entity.Beneficio;
import com.example.ejb.service.BeneficioEjbService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.math.BigDecimal;
import java.util.List;

@Path("/v1/beneficios")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BeneficioResource {

    @Inject
    private BeneficioEjbService service;

    @GET
    public List<Beneficio> listar() {
        return service.listar();
    }

    @GET
    @Path("/{id}")
    public Beneficio buscarPorId(@PathParam("id") Long id) {
        return service.buscarPorId(id);
    }

    @POST
    public Beneficio criar(Beneficio beneficio) {
        return service.criar(beneficio);
    }

    @PUT
    @Path("/{id}")
    public Beneficio atualizar(@PathParam("id") Long id, Beneficio beneficio) {
        return service.atualizar(id, beneficio);
    }

    @DELETE
    @Path("/{id}")
    public void deletar(@PathParam("id") Long id) {
        service.deletar(id);
    }

    @POST
    @Path("/transferir")
    @Consumes(MediaType.APPLICATION_JSON)
    public String transferir(TransferenciaDto request) {
        service.transfer(request.getFromId(), request.getToId(), request.getAmount());
        return "Transferência realizada com sucesso!";
    }
}