package com.uis.facto.infrastructure.web.mapper;

import com.uis.facto.domain.model.*;
import com.uis.facto.infrastructure.web.dto.CrearFacturaRequest;
import com.uis.facto.infrastructure.web.dto.FacturaResponse;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper web: convierte entre DTOs HTTP y modelos de dominio.
 * Capa: Infrastructure/Web (Onion Architecture)
 */
@Component
public class FacturaWebMapper {

    public Factura toDomain(CrearFacturaRequest request) {
        if (request == null) return null;

        Cliente cliente = request.getCliente() != null
                ? Cliente.builder().id(request.getCliente().getId()).build()
                : null;

        Empresa empresa = null;
        if (request.getEmpresa() != null) {
            empresa = Empresa.builder()
                    .nit(request.getEmpresa().getNit())
                    .razonSocial(request.getEmpresa().getRazonSocial())
                    .build();
        }

        Empleado empleado = null;
        if (request.getEmpleado() != null) {
            empleado = Empleado.builder()
                    .identificacion(request.getEmpleado().getIdentificacion())
                    .nombre(request.getEmpleado().getNombre())
                    .apellido(request.getEmpleado().getApellido())
                    .build();
        }

        List<DetalleFactura> detalles = request.getDetalles() == null
                ? Collections.emptyList()
                : request.getDetalles().stream().map(this::toDetalleDomain).collect(Collectors.toList());

        return Factura.builder()
                .cliente(cliente)
                .empresa(empresa)
                .empleado(empleado)
                .detalles(detalles)
                .formaPago(request.getFormaPago())
                .observaciones(request.getObservaciones())
                .fechaVencimiento(request.getFechaVencimiento())
                .build();
    }

    public FacturaResponse toResponse(Factura factura) {
        if (factura == null) return null;

        FacturaResponse.ClienteResponse clienteResponse = null;
        if (factura.getCliente() != null) {
            clienteResponse = FacturaResponse.ClienteResponse.builder()
                    .id(factura.getCliente().getId())
                    .identificacion(factura.getCliente().getIdentificacion())
                    .nombre(factura.getCliente().getNombre())
                    .apellido(factura.getCliente().getApellido())
                    .email(factura.getCliente().getEmail())
                    .build();
        }

        List<FacturaResponse.DetalleResponse> detallesResponse = factura.getDetalles() == null
                ? Collections.emptyList()
                : factura.getDetalles().stream().map(this::toDetalleResponse).collect(Collectors.toList());

        return FacturaResponse.builder()
                .id(factura.getId())
                .numero(factura.getNumero())
                .fechaEmision(factura.getFechaEmision())
                .fechaVencimiento(factura.getFechaVencimiento())
                .cliente(clienteResponse)
                .estado(factura.getEstado())
                .formaPago(factura.getFormaPago())
                .observaciones(factura.getObservaciones())
                .subtotal(factura.getSubtotal())
                .totalDescuentos(factura.getTotalDescuentos())
                .totalIva(factura.getTotalIva())
                .total(factura.getTotal())
                .detalles(detallesResponse)
                .build();
    }

    public List<FacturaResponse> toResponseList(List<Factura> facturas) {
        if (facturas == null) return Collections.emptyList();
        return facturas.stream().map(this::toResponse).collect(Collectors.toList());
    }

    private DetalleFactura toDetalleDomain(CrearFacturaRequest.DetalleFacturaRequest req) {
        Producto producto = null;
        if (req.getProducto() != null) {
            producto = Producto.builder()
                    .codigo(req.getProducto().getCodigo())
                    .nombre(req.getProducto().getNombre())
                    .build();
        }
        return DetalleFactura.builder()
                .producto(producto)
                .cantidad(req.getCantidad())
                .precioUnitario(req.getPrecioUnitario())
                .descuento(req.getDescuento())
                .iva(req.getIva())
                .build();
    }

    private FacturaResponse.DetalleResponse toDetalleResponse(DetalleFactura d) {
        return FacturaResponse.DetalleResponse.builder()
                .id(d.getId())
                .codigoProducto(d.getProducto() != null ? d.getProducto().getCodigo() : null)
                .nombreProducto(d.getProducto() != null ? d.getProducto().getNombre() : null)
                .cantidad(d.getCantidad())
                .precioUnitario(d.getPrecioUnitario())
                .descuento(d.getDescuento())
                .iva(d.getIva())
                .subtotal(d.getSubtotal())
                .total(d.getTotal())
                .build();
    }
}
