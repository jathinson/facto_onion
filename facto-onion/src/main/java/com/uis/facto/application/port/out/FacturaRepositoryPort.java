package com.uis.facto.application.port.out;

import com.uis.facto.domain.model.Factura;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida (driven port): abstracción del repositorio.
 * La infraestructura implementa esta interfaz; la aplicación solo la conoce.
 * Capa: Application (Onion Architecture)
 */
public interface FacturaRepositoryPort {

    Factura guardar(Factura factura);

    Optional<Factura> buscarPorId(Long id);

    Optional<Factura> buscarPorNumero(String numero);

    List<Factura> buscarTodas();

    List<Factura> buscarPorClienteId(Long clienteId);

    List<Factura> buscarPorEstado(String estado);

    void eliminar(Long id);

    boolean existePorNumero(String numero);
}
