package com.uis.facto.infrastructure.web.controller;

import com.uis.facto.application.port.in.FacturaUseCase;
import com.uis.facto.domain.model.Factura;
import com.uis.facto.infrastructure.web.dto.CrearFacturaRequest;
import com.uis.facto.infrastructure.web.dto.FacturaResponse;
import com.uis.facto.infrastructure.web.mapper.FacturaWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST: adaptador de entrada (driving adapter).
 * Recibe HTTP, delega al puerto de entrada y devuelve DTOs.
 * NO conoce el modelo de dominio directamente — usa el WebMapper.
 * Capa: Infrastructure/Web (Onion Architecture)
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaUseCase facturaUseCase;
    private final FacturaWebMapper mapper;

    @PostMapping
    public ResponseEntity<FacturaResponse> crear(@Valid @RequestBody CrearFacturaRequest request) {
        log.info("POST /api/v1/facturas - Creando nueva factura");
        Factura factura = mapper.toDomain(request);
        Factura creada = facturaUseCase.crear(factura);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(creada));
    }

    @GetMapping
    public ResponseEntity<List<FacturaResponse>> listarTodas() {
        log.info("GET /api/v1/facturas - Listando todas las facturas");
        return ResponseEntity.ok(mapper.toResponseList(facturaUseCase.listarTodas()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaResponse> buscarPorId(@PathVariable Long id) {
        log.info("GET /api/v1/facturas/{} - Buscando factura", id);
        return facturaUseCase.buscarPorId(id)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<FacturaResponse>> buscarPorCliente(@PathVariable Long clienteId) {
        log.info("GET /api/v1/facturas/cliente/{} - Buscando facturas por cliente", clienteId);
        return ResponseEntity.ok(mapper.toResponseList(facturaUseCase.listarPorCliente(clienteId)));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<FacturaResponse> anular(@PathVariable Long id) {
        log.info("PATCH /api/v1/facturas/{}/anular - Anulando factura", id);
        try {
            Factura anulada = facturaUseCase.anular(id);
            return ResponseEntity.ok(mapper.toResponse(anulada));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
