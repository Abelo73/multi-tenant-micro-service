package com.saas.core.service;

import com.saas.core.domain.Product;
import com.saas.core.repository.ProductRepository;
import com.saas.multitenancy.context.TenantContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String NOTIFICATION_TOPIC = "product-notifications";

    @Transactional(readOnly = true)
    @org.springframework.cache.annotation.Cacheable(value = "products", key = "#root.target.getTenantKey()")
    public List<Product> getAllProducts() {
        log.info("Fetching all products for tenant: {}", TenantContext.getTenantId());
        return productRepository.findAll();
    }

    public String getTenantKey() {
        return TenantContext.getTenantId();
    }

    @Transactional
    @org.springframework.cache.annotation.CacheEvict(value = "products", key = "#root.target.getTenantKey()")
    public Product createProduct(Product product) {
        log.info("Creating product in tenant: {}", TenantContext.getTenantId());
        Product saved = productRepository.save(product);

        // Notify other services via Kafka
        kafkaTemplate.send(NOTIFICATION_TOPIC, "Product Created: " + saved.getName());

        return saved;
    }
}
