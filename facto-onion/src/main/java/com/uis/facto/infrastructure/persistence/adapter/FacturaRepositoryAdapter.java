package com.uis.facto.infrastructure.persistence.adapter;

import com.uis.facto.application.port.out.FacturaRepositoryPort;
import com.uis.facto.domain.model.Factura;
import com.uis.facto.infrastructure.persistence.entity.FacturaEntity;
import com.uis.facto.infrastructure.persistence.mapper.FacturaPersistenceMapper;
import com.uis.facto.infrastructure.persistence.repository.JpaFacturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador que implementa el puerto de salida (driven adapter).
 * Traduce entre el modelo de dominio y las entidades JPA.
 * Capa: Infrastructure (Onion Architecture)
 */
@Component
@RequiredArgsConstructor
public class FacturaRepositoryAdapter implements FacturaRepositoryPort {

    private final JpaFacturaRepository jpaFacturaRepository;
    private final FacturaPersistenceMapper mapper;

    @Override
    public Factura guardar(Factura factura) {
        FacturaEntity entity = mapper.toEntity(factura);
        return mapper.toDomain(jpaFacturaRepository.save(entity));
    }

    @Override
    public Optional<Factura> buscarPorId(Long id) {
        return jpaFacturaRepository.findByIdWithCliente(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Factura> buscarPorNumero(String numero) {
        return jpaFacturaRepository.findByNumero(numero).map(mapper::toDomain);
    }

    @Override
    public List<Factura> buscarTodas() {
        return mapper.toDomainList(jpaFacturaRepository.findAll());
    }

    @Override
    public List<Factura> buscarPorClienteId(Long clienteId) {
        return mapper.toDomainList(jpaFacturaRepository.findByClienteId(clienteId));
    }

    @Override
    public List<Factura> buscarPorEstado(String estado) {
        return mapper.toDomainList(jpaFacturaRepository.findByEstado(estado));
    }

    @Override
    public void eliminar(Long id) {
        jpaFacturaRepository.deleteById(id);
    }

    @Override
    public boolean existePorNumero(String numero) {
        return jpaFacturaRepository.existsByNumero(numero);
    }
}
