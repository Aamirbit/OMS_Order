CREATE TABLE order_items (
    id          BIGINT IDENTITY PRIMARY KEY,
    order_id    BIGINT NOT NULL,
    product_id  VARCHAR(50) NOT NULL,
    quantity    INT NOT NULL,
    price       DECIMAL(12,2) NOT NULL,

    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES orders(order_id)
);
