package com.saas.core.config;

import com.saas.multitenancy.context.TenantContext;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.config.MeterFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;

@Configuration
public class MetricsConfig {

    @Bean
    public MeterFilter tenantMeterFilter() {
        return new MeterFilter() {
            @Override
            public Meter.Id map(Meter.Id id) {
                String tenantId = TenantContext.getTenantId();
                if (tenantId == null) {
                    tenantId = "unknown";
                }
                return id.withTag(Tag.of("tenant", tenantId));
            }
        };
    }
}
