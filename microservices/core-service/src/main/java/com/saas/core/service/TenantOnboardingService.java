package com.saas.core.service;

import com.saas.core.domain.Tenant;
import com.saas.core.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;

@Service
@Slf4j
@RequiredArgsConstructor
public class TenantOnboardingService {

    private final TenantRepository tenantRepository;
    private final DataSource dataSource;

    @Transactional
    public Tenant onboardTenant(String id, String name) {
        log.info("Onboarding new tenant: {} ({})", name, id);
        
        String schemaName = id.toLowerCase().replaceAll("[^a-z0-9]", "_");
        
        Tenant tenant = Tenant.builder()
                .id(id)
                .name(name)
                .schemaName(schemaName)
                .active(true)
                .build();
        
        Tenant saved = tenantRepository.save(tenant);
        
        // Dynamically migrate the new schema
        migrateSchema(schemaName);
        
        return saved;
    }

    private void migrateSchema(String schemaName) {
        log.info("Initializing schema: {}", schemaName);
        Flyway.configure()
                .dataSource(dataSource)
                .schemas(schemaName)
                .locations("db/migration/tenant")
                .load()
                .migrate();
    }
}
