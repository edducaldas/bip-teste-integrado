package com.example.ejb.service;

import com.example.ejb.entity.Beneficio;
import com.example.ejb.exception.NegocioException;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.LockModeType;
import javax.persistence.PersistenceContext;
import java.math.BigDecimal;
import java.util.List;

@Stateless
public class BeneficioEjbService {

    @PersistenceContext(unitName = "defaultPU")
    private EntityManager em;

    public List<Beneficio> listar() {
        return em.createQuery("FROM Beneficio", Beneficio.class).getResultList();
    }

    public Beneficio buscarPorId(Long id) {
        return em.find(Beneficio.class, id);
    }

    public Beneficio criar(Beneficio beneficio) {
        em.persist(beneficio);
        return beneficio;
    }

    public Beneficio atualizar(Long id, Beneficio beneficio) {
        Beneficio existente = em.find(Beneficio.class, id);

        if (existente == null) {
            throw new IllegalArgumentException("Benefício não encontrado.");
        }

        existente.setNome(beneficio.getNome());
        existente.setDescricao(beneficio.getDescricao());
        existente.setValor(beneficio.getValor());
        existente.setAtivo(beneficio.getAtivo());
        existente.setVersion(beneficio.getVersion());

        return em.merge(existente);
    }

    public void deletar(Long id) {
        Beneficio existente = em.find(Beneficio.class, id);

        if (existente == null) {
            throw new NegocioException("Benefício não encontrado.");
        }

        em.remove(existente);
    }

    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        if (fromId == null || toId == null) {
            throw new NegocioException("IDs não podem ser nulos.");
        }

        if (fromId.equals(toId)) {
            throw new NegocioException("Origem e destino não podem ser iguais.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new NegocioException("O valor da transferência deve ser maior que zero.");
        }

        Beneficio origem = em.find(Beneficio.class, fromId, LockModeType.PESSIMISTIC_WRITE);
        if (origem == null) {
            throw new NegocioException("Benefício de origem não encontrado.");
        }

        Beneficio destino = em.find(Beneficio.class, toId, LockModeType.PESSIMISTIC_WRITE);
        if (destino == null) {
            throw new NegocioException("Benefício de destino não encontrado.");
        }

        if (origem.getValor().compareTo(amount) < 0) {
            throw new NegocioException("Saldo insuficiente para transferência.");
        }

        origem.setValor(origem.getValor().subtract(amount));
        destino.setValor(destino.getValor().add(amount));

        em.merge(origem);
        em.merge(destino);
        em.flush();
    }
}