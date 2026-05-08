package com.uis.facto.infrastructure.config;

import com.uis.facto.domain.service.FacturaDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración Spring: registra beans de la capa de dominio.
 * El dominio NO conoce Spring; la infraestructura hace el wiring.
 * Capa: Infrastructure/Config (Onion Architecture)
 */
@Configuration
public class DomainConfig {

    @Bean
    public FacturaDomainService facturaDomainService() {
        return new FacturaDomainService();
    }
}
