package com.uis.facto.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de salida para respuestas HTTP de Factura.
 * Capa: Infrastructure/Web (Onion Architecture)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacturaResponse {

    private Long id;
    private String numero;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaEmision;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaVencimiento;

    private ClienteResponse cliente;
    private String estado;
    private String formaPago;
    private String observaciones;
    private BigDecimal subtotal;
    private BigDecimal totalDescuentos;
    private BigDecimal totalIva;
    private BigDecimal total;
    private List<DetalleResponse> detalles;

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class ClienteResponse {
        private Long id;
        private String identificacion;
        private String nombre;
        private String apellido;
        private String email;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class DetalleResponse {
        private Long id;
        private String codigoProducto;
        private String nombreProducto;
        private Integer cantidad;
        private BigDecimal precioUnitario;
        private Double descuento;
        private Double iva;
        private BigDecimal subtotal;
        private BigDecimal total;
    }
}
