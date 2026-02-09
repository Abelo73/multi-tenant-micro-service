package com.saas.core.config;

import com.saas.core.domain.Tenant;
import com.saas.core.repository.TenantRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class TenantFlywayConfig {

    private final DataSource dataSource;

    private final TenantRepository tenantRepository;

    @PostConstruct
    public void migrate() {
        // 1. Migrate public schema
        Flyway.configure()
                .dataSource(dataSource)
                .schemas("public")
                .locations("db/migration/public")
                .baselineOnMigrate(true)
                .baselineVersion("0")
                .load()
                .migrate();

        // 2. Migrate each tenant schema from the database
        List<Tenant> tenants = tenantRepository.findAllByActiveTrue();
        for (Tenant tenant : tenants) {
            String schema = tenant.getSchemaName();
            Flyway.configure()
                    .dataSource(dataSource)
                    .schemas(schema)
                    .locations("db/migration/tenant")
                    .load()
                    .migrate();
        }
    }
}
