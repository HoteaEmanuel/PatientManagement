CREATE TABLE patient
(
    id            UUID         NOT NULL,
    name          VARCHAR(100) NOT NULL,
    email         VARCHAR(100) NOT NULL,
    address       VARCHAR(255) NOT NULL,
    phone         VARCHAR(255) NOT NULL,
    date_or_birth DATE         NOT NULL,
    register_data DATE         NOT NULL,
    created_at    TIMESTAMP(6),
    updated_at    TIMESTAMP(6),
    PRIMARY KEY (id),
    CONSTRAINT uk_patient_email UNIQUE (email)
);
