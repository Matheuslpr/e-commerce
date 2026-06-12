ALTER TABLE orders_tb
    ADD COLUMN IF NOT EXISTS created_at TIMESTAMP NOT NULL DEFAULT NOW();

ALTER TABLE stock_movement_tb
    ALTER COLUMN product_id    SET NOT NULL,
    ALTER COLUMN quantity      SET NOT NULL,
    ALTER COLUMN created_at    SET NOT NULL;