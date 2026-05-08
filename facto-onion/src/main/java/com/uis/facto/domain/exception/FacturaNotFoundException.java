package com.uis.facto.domain.exception;

/**
 * Excepción de dominio para recursos no encontrados.
 * Capa: Domain Core (Onion Architecture)
 */
public class FacturaNotFoundException extends RuntimeException {
    public FacturaNotFoundException(Long id) {
        super("Factura no encontrada con ID: " + id);
    }

    public FacturaNotFoundException(String mensaje) {
        super(mensaje);
    }
}
