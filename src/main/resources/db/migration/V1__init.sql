CREATE TABLE mcs_tenant (
                        id CHAR(36) NOT NULL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        default_currency CHAR(3) NOT NULL,
                        billing_email VARCHAR(255),
                        cut_percent DECIMAL(5,2) DEFAULT 10.00,
                        cut_fixed_amount_cents BIGINT DEFAULT 0,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE TABLE mcs_app_user (
                          id CHAR(36) NOT NULL PRIMARY KEY,
                          tenant_id CHAR(36) NOT NULL,
                          email VARCHAR(255) NOT NULL,
                          password_hash VARCHAR(255),
                          roles VARCHAR(255) NOT NULL,
                          first_name VARCHAR(100),
                          last_name VARCHAR(100),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          UNIQUE KEY ux_tenant_email (tenant_id, email),
                          CONSTRAINT fk_user_tenant FOREIGN KEY (tenant_id) REFERENCES mcs_tenant(id)
) ENGINE=InnoDB;

CREATE TABLE mcs_plan (
                      id CHAR(36) NOT NULL PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      price_cents BIGINT NOT NULL,
                      currency CHAR(3) NOT NULL,

                      billing_period VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB;

CREATE TABLE mcs_subscription (
                              id CHAR(36) NOT NULL PRIMARY KEY,
                              tenant_id CHAR(36) NOT NULL,
                              plan_id CHAR(36) NOT NULL,
                              status VARCHAR(50) NOT NULL,
                              start_date DATE,
                              current_period_end DATE,
                              next_billing_date DATE,
                              external_subscription_id VARCHAR(255),
                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT fk_sub_tenant FOREIGN KEY (tenant_id) REFERENCES mcs_tenant(id),
                              CONSTRAINT fk_sub_plan FOREIGN KEY (plan_id) REFERENCES mcs_plan(id)
) ENGINE=InnoDB;
CREATE TABLE mcs_invoice (
                         id CHAR(36) NOT NULL PRIMARY KEY,
                         tenant_id CHAR(36) NOT NULL,
                         subscription_id CHAR(36),
                         amount_cents BIGINT NOT NULL,
                         currency CHAR(3) NOT NULL,
                         tax_cents BIGINT DEFAULT 0,
                         platform_cut_cents BIGINT NOT NULL,
                         tenant_amount_cents BIGINT NOT NULL,
                         status VARCHAR(50) NOT NULL,
                         external_invoice_id VARCHAR(255),
                         issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         CONSTRAINT fk_invoice_tenant FOREIGN KEY (tenant_id) REFERENCES mcs_tenant(id)
) ENGINE=InnoDB;

CREATE TABLE mcs_payment (
                         id CHAR(36) NOT NULL PRIMARY KEY,
                         invoice_id CHAR(36) NOT NULL,
                         amount_cents BIGINT NOT NULL,
                         provider VARCHAR(50) NOT NULL,
                         provider_payment_id VARCHAR(255),
                         status VARCHAR(50) NOT NULL,
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         CONSTRAINT fk_payment_invoice FOREIGN KEY (invoice_id) REFERENCES
                             mcs_invoice(id)
) ENGINE=InnoDB;
CREATE TABLE mcs_processed_webhook_event (
                                         event_id VARCHAR(255) NOT NULL PRIMARY KEY,
                                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;


--
-- CREATE TABLE tenants (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(255) NOT NULL UNIQUE,
--     api_key VARCHAR(255) NOT NULL UNIQUE
-- );
-- CREATE TABLE client_users (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     username VARCHAR(100) NOT NULL,
--     password VARCHAR(255) NOT NULL,
--     tenant_id BIGINT,
--     FOREIGN KEY (tenant_id) REFERENCES tenants(id)
-- );
-- CREATE TABLE subscriptions (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     tenant_id BIGINT,
--     plan VARCHAR(100) NOT NULL,
--     status VARCHAR(50) NOT NULL,
--     start_date DATE,
--     end_date DATE,
--     FOREIGN KEY (tenant_id) REFERENCES tenants(id)
-- );