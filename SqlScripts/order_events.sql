CREATE TABLE order_events (
    event_id BIGINT IDENTITY(1,1) PRIMARY KEY,
    order_id BIGINT NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    payload NVARCHAR(MAX),
    status VARCHAR(50) NOT NULL,
    created_at DATETIME2 NOT NULL,

    CONSTRAINT fk_order_events_order
        FOREIGN KEY (order_id)
        REFERENCES orders(order_id)
);
