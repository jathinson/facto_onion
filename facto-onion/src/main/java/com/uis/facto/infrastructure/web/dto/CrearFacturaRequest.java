package com.uis.facto.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de entrada para crear una factura (driving adapter).
 * Capa: Infrastructure/Web (Onion Architecture)
 * Aísla la API HTTP del modelo de dominio.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrearFacturaRequest {

    @NotNull(message = "El cliente es obligatorio")
    private ClienteRequest cliente;

    private EmpresaRequest empresa;
    private EmpleadoRequest empleado;

    @NotNull(message = "Los detalles son obligatorios")
    @Size(min = 1, message = "La factura debe tener al menos un detalle")
    @Valid
    private List<DetalleFacturaRequest> detalles;

    private String formaPago;
    private String observaciones;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaVencimiento;

    // ── Clases internas ──────────────────────────────────────────────────────

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class ClienteRequest {
        @NotNull private Long id;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class EmpresaRequest {
        private String nit;
        private String razonSocial;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class EmpleadoRequest {
        private String identificacion;
        private String nombre;
        private String apellido;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class DetalleFacturaRequest {
        private ProductoRequest producto;
        @NotNull private Integer cantidad;
        @NotNull private java.math.BigDecimal precioUnitario;
        private Double descuento;
        private Double iva;

        @Data @Builder @NoArgsConstructor @AllArgsConstructor
        public static class ProductoRequest {
            private String codigo;
            private String nombre;
        }
    }
}
