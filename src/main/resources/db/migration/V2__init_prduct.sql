CREATE SEQUENCE IF NOT EXISTS Product_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE Product
(
    id          BIGINT           NOT NULL,
    name        VARCHAR(255),
    description VARCHAR(255),
    price       DOUBLE PRECISION NOT NULL,
    CONSTRAINT pk_product PRIMARY KEY (id)
);
