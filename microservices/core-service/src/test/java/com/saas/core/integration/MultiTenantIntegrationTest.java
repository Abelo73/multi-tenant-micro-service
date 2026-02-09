package com.saas.core.integration;

import com.saas.core.domain.Product;
import com.saas.core.domain.Tenant;
import com.saas.core.web.ProductController;
import com.saas.core.web.TenantOnboardingController;
import com.saas.multitenancy.context.TenantContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class MultiTenantIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private TenantOnboardingController onboardingController;

    @Autowired
    private ProductController productController;

    @Test
    void shouldOnboardTenantAndMaintainIsolation() {
        // 1. Onboard Tenant A and Tenant B
        onboardingController.onboard(new TenantOnboardingController.OnboardingRequest("tenant_x", "Tenant X"));
        onboardingController.onboard(new TenantOnboardingController.OnboardingRequest("tenant_y", "Tenant Y"));

        // 2. Create Product in Tenant X
        TenantContext.setTenantId("tenant_x");
        productController.create(Product.builder()
                .name("Product X")
                .price(new BigDecimal("100.00"))
                .build());

        // 3. Create Product in Tenant Y
        TenantContext.setTenantId("tenant_y");
        productController.create(Product.builder()
                .name("Product Y")
                .price(new BigDecimal("200.00"))
                .build());

        // 4. Verify Tenant X only sees its product
        TenantContext.setTenantId("tenant_x");
        List<Product> productsX = productController.list();
        assertThat(productsX).hasSize(1);
        assertThat(productsX.get(0).getName()).isEqualTo("Product X");

        // 5. Verify Tenant Y only sees its product
        TenantContext.setTenantId("tenant_y");
        List<Product> productsY = productController.list();
        assertThat(productsY).hasSize(1);
        assertThat(productsY.get(0).getName()).isEqualTo("Product Y");
        
        TenantContext.clear();
    }
}
