CREATE TABLE orders (
    order_id        BIGINT IDENTITY PRIMARY KEY,
    order_number    VARCHAR(50) UNIQUE NOT NULL,
    customer_id     VARCHAR(50) NOT NULL,
    status          VARCHAR(30) NOT NULL,   -- CREATED, PAID, CANCELLED, COMPLETED
    total_amount    DECIMAL(12,2) NOT NULL,
    created_at      DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    updated_at      DATETIME2 NULL
);