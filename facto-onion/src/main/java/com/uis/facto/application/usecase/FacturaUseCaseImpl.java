package com.uis.facto.application.usecase;

import com.uis.facto.application.port.in.FacturaUseCase;
import com.uis.facto.application.port.out.FacturaRepositoryPort;
import com.uis.facto.domain.exception.FacturaNotFoundException;
import com.uis.facto.domain.model.Factura;
import com.uis.facto.domain.service.FacturaDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de los casos de uso de Factura.
 * Orquesta la lógica de aplicación usando puertos de dominio y servicios de dominio.
 * Capa: Application (Onion Architecture)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FacturaUseCaseImpl implements FacturaUseCase {

    private final FacturaRepositoryPort facturaRepositoryPort;
    private final FacturaDomainService facturaDomainService;

    @Override
    public Factura crear(Factura factura) {
        log.info("Creando factura para cliente: {}", factura.getCliente().getId());

        facturaDomainService.validar(factura);

        factura.setNumero(generarNumeroFactura());
        factura.setFechaEmision(LocalDateTime.now());
        factura.setEstado("ACTIVA");

        if (factura.getFechaVencimiento() == null) {
            factura.setFechaVencimiento(LocalDateTime.now().plusDays(30));
        }

        factura.calcularTotales();

        Factura guardada = facturaRepositoryPort.guardar(factura);
        log.info("Factura creada con número: {}", guardada.getNumero());
        return guardada;
    }

    @Override
    public Optional<Factura> buscarPorId(Long id) {
        return facturaRepositoryPort.buscarPorId(id);
    }

    @Override
    public List<Factura> listarTodas() {
        return facturaRepositoryPort.buscarTodas();
    }

    @Override
    public List<Factura> listarPorCliente(Long clienteId) {
        return facturaRepositoryPort.buscarPorClienteId(clienteId);
    }

    @Override
    public Factura anular(Long id) {
        Factura factura = facturaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new FacturaNotFoundException(id));
        factura.setEstado("ANULADA");
        return facturaRepositoryPort.guardar(factura);
    }

    private String generarNumeroFactura() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "FACT-" + timestamp;
    }
}
