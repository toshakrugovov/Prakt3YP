-- Создать БД ShopDB (выполнить под суперпользователем, например postgres)
-- Если БД уже существует, этот блок можно пропустить
DO $$
BEGIN
   IF NOT EXISTS (
      SELECT FROM pg_database WHERE datname = 'ShopDB'
   ) THEN
      PERFORM dblink_exec('dbname=' || current_database(), '');
   END IF;
END$$;

-- Альтернатива без dblink: просто выполните следующую команду вручную, если надо
-- CREATE DATABASE "ShopDB" WITH ENCODING = 'UTF8' TEMPLATE = template0;

\connect ShopDB

-- Схема
CREATE TABLE IF NOT EXISTS categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500),
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS suppliers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(150),
    phone VARCHAR(20),
    address VARCHAR(300),
    inn VARCHAR(20),
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    sku VARCHAR(50) NOT NULL UNIQUE,
    price NUMERIC(18,2) NOT NULL CHECK (price >= 0),
    stock INT NOT NULL CHECK (stock >= 0),
    category_id BIGINT NOT NULL,
    supplier_id BIGINT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories(id),
    CONSTRAINT fk_products_supplier FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);

CREATE TABLE IF NOT EXISTS product_details (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL UNIQUE,
    description VARCHAR(1000),
    weight_grams INT,
    calories INT,
    origin_country VARCHAR(100),
    expiration_days INT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    CONSTRAINT fk_product_details_product FOREIGN KEY (product_id) REFERENCES products(id)
);

CREATE TABLE IF NOT EXISTS customers (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(20),
    address VARCHAR(300),
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS orders (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    order_date TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    status VARCHAR(30) NOT NULL,
    total_amount NUMERIC(18,2) NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    CONSTRAINT fk_orders_customer FOREIGN KEY (customer_id) REFERENCES customers(id)
);

CREATE TABLE IF NOT EXISTS order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(18,2) NOT NULL CHECK (unit_price >= 0),
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    deleted BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ,
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_items_product FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Данные
INSERT INTO categories (name, description) VALUES
('Овощи и фрукты', 'Свежие овощи и фрукты') ON CONFLICT DO NOTHING;
INSERT INTO categories (name, description) VALUES
('Молочные продукты', 'Молоко, сыр, йогурты') ON CONFLICT DO NOTHING;
INSERT INTO categories (name, description) VALUES
('Мясо и птица', 'Свежие мясные продукты') ON CONFLICT DO NOTHING;
INSERT INTO categories (name, description) VALUES
('Бакалея', 'Крупы, макароны, мука') ON CONFLICT DO NOTHING;
INSERT INTO categories (name, description) VALUES
('Напитки', 'Соки, вода, лимонады') ON CONFLICT DO NOTHING;

INSERT INTO suppliers (name, email, phone, address, inn) VALUES
('ООО Фермерские продукты', 'info@farm.ru', '+7(495)111-11-11', 'Московская обл., д. Зеленая, 1', '7701234567');
INSERT INTO suppliers (name, email, phone, address, inn) VALUES
('ООО Молоко', 'sales@milk.ru', '+7(495)222-22-22', 'г. Москва, ул. Молочная, 5', '7702345678');

-- Привязки категорий/поставщиков по именам
WITH c AS (
    SELECT id FROM categories WHERE name = 'Овощи и фрукты'
), s AS (
    SELECT id FROM suppliers WHERE name = 'ООО Фермерские продукты'
)
INSERT INTO products (name, sku, price, stock, category_id, supplier_id)
SELECT 'Яблоки', 'FR-APL-001', 99.90, 500, c.id, s.id FROM c, s
ON CONFLICT DO NOTHING;

WITH c AS (
    SELECT id FROM categories WHERE name = 'Молочные продукты'
), s AS (
    SELECT id FROM suppliers WHERE name = 'ООО Молоко'
)
INSERT INTO products (name, sku, price, stock, category_id, supplier_id)
SELECT 'Молоко 2.5%', 'DA-MLK-025', 69.90, 300, c.id, s.id FROM c, s
ON CONFLICT DO NOTHING;

WITH c AS (
    SELECT id FROM categories WHERE name = 'Мясо и птица'
), s AS (
    SELECT id FROM suppliers WHERE name = 'ООО Фермерские продукты'
)
INSERT INTO products (name, sku, price, stock, category_id, supplier_id)
SELECT 'Куриное филе', 'MT-CHK-001', 329.00, 200, c.id, s.id FROM c, s
ON CONFLICT DO NOTHING;

WITH c AS (
    SELECT id FROM categories WHERE name = 'Бакалея'
), s AS (
    SELECT id FROM suppliers WHERE name = 'ООО Фермерские продукты'
)
INSERT INTO products (name, sku, price, stock, category_id, supplier_id)
SELECT 'Гречка', 'GR-BCK-001', 129.00, 400, c.id, s.id FROM c, s
ON CONFLICT DO NOTHING;

WITH c AS (
    SELECT id FROM categories WHERE name = 'Напитки'
), s AS (
    SELECT id FROM suppliers WHERE name = 'ООО Молоко'
)
INSERT INTO products (name, sku, price, stock, category_id, supplier_id)
SELECT 'Минеральная вода', 'DR-WTR-001', 49.90, 1000, c.id, s.id FROM c, s
ON CONFLICT DO NOTHING;

-- Детали товаров (примерно)
INSERT INTO product_details (product_id, description, weight_grams, calories, origin_country, expiration_days)
SELECT id, 'Свежие яблоки сезонные', 1000, 520, 'Россия', 14 FROM products WHERE sku = 'FR-APL-001'
ON CONFLICT DO NOTHING;
INSERT INTO product_details (product_id, description, weight_grams, calories, origin_country, expiration_days)
SELECT id, 'Молоко пастеризованное 2.5%', 930, 600, 'Россия', 10 FROM products WHERE sku = 'DA-MLK-025'
ON CONFLICT DO NOTHING;

-- Покупатели
INSERT INTO customers (first_name, last_name, email, phone, address) VALUES
('Иван', 'Петров', 'ivan.petrov@example.com', '+7(900)111-11-11', 'Москва, ул. Ленина, 1')
ON CONFLICT DO NOTHING;
INSERT INTO customers (first_name, last_name, email, phone, address) VALUES
('Анна', 'Сидорова', 'anna.sidorova@example.com', '+7(900)222-22-22', 'Москва, ул. Пушкина, 10')
ON CONFLICT DO NOTHING;

-- Заказы
INSERT INTO orders (customer_id, status, total_amount)
SELECT id, 'NEW', 0 FROM customers WHERE email = 'ivan.petrov@example.com';
INSERT INTO orders (customer_id, status, total_amount)
SELECT id, 'NEW', 0 FROM customers WHERE email = 'anna.sidorova@example.com';

-- Позиции заказа
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT o.id, p.id, 2, p.price FROM orders o CROSS JOIN products p WHERE o.customer_id = (SELECT id FROM customers WHERE email = 'ivan.petrov@example.com') AND p.sku = 'FR-APL-001' LIMIT 1;
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT o.id, p.id, 1, p.price FROM orders o CROSS JOIN products p WHERE o.customer_id = (SELECT id FROM customers WHERE email = 'ivan.petrov@example.com') AND p.sku = 'DA-MLK-025' LIMIT 1;
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT o.id, p.id, 1, p.price FROM orders o CROSS JOIN products p WHERE o.customer_id = (SELECT id FROM customers WHERE email = 'anna.sidorova@example.com') AND p.sku = 'MT-CHK-001' LIMIT 1;

-- Пересчёт сумм
UPDATE orders o
SET total_amount = s.sum_amount
FROM (
    SELECT order_id, SUM(quantity * unit_price) AS sum_amount
    FROM order_items
    GROUP BY order_id
) s
WHERE s.order_id = o.id;


