CREATE TABLE tenants (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    schema_name VARCHAR(50) NOT NULL UNIQUE,
    active BOOLEAN DEFAULT TRUE
);

INSERT INTO tenants (id, name, schema_name) VALUES ('tenant_a', 'Tenant A Corp', 'tenant_a');
INSERT INTO tenants (id, name, schema_name) VALUES ('tenant_b', 'Tenant B Inc', 'tenant_b');
