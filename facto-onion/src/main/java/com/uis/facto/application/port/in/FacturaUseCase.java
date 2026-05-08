package com.uis.facto.application.port.in;

import com.uis.facto.domain.model.Factura;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada (driving port): define los casos de uso disponibles.
 * Capa: Application (Onion Architecture)
 */
public interface FacturaUseCase {

    Factura crear(Factura factura);

    Optional<Factura> buscarPorId(Long id);

    List<Factura> listarTodas();

    List<Factura> listarPorCliente(Long clienteId);

    Factura anular(Long id);
}
