CREATE TABLE users_tb (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(80) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE products_tb (
    id BIGSERIAL PRIMARY KEY,
    name_product VARCHAR(80) NOT NULL,
    description VARCHAR(100),
    price NUMERIC(10, 2) NOT NULL,
    quantity INTEGER NOT NULL
);

CREATE TABLE orders_tb (
    id BIGSERIAL PRIMARY KEY,
    total_price NUMERIC(10, 2) NOT NULL
);

CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    unit_price NUMERIC(10, 2) NOT NULL,

    FOREIGN KEY (order_id) REFERENCES orders_tb (id),
    FOREIGN KEY (product_id) REFERENCES products_tb (id)
);
CREATE TABLE stock_movement_tb (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT,
    movement_type VARCHAR(20) NOT NULL,
    quantity INTEGER,
    created_at TIMESTAMP,

   FOREIGN KEY (product_id) REFERENCES products_tb (id)
);
