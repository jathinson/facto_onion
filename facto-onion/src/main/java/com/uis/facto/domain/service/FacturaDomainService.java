package com.uis.facto.domain.service;

import com.uis.facto.domain.model.Factura;

/**
 * Servicio de dominio: contiene reglas de negocio que no pertenecen
 * naturalmente a ninguna entidad individual.
 * Capa: Domain Core (Onion Architecture)
 */
public class FacturaDomainService {

    public void validar(Factura factura) {
        if (factura.getCliente() == null) {
            throw new IllegalArgumentException("La factura debe tener un cliente asociado");
        }
        if (factura.getDetalles() == null || factura.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("La factura debe tener al menos un detalle");
        }
        factura.getDetalles().forEach(detalle -> {
            if (detalle.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad del detalle debe ser mayor a cero");
            }
            if (detalle.getPrecioUnitario() == null || detalle.getPrecioUnitario().signum() <= 0) {
                throw new IllegalArgumentException("El precio unitario del detalle debe ser mayor a cero");
            }
        });
    }
}
