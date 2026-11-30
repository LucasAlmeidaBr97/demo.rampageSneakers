-- ==========================================
-- 1. Tabela: product
-- ==========================================
ALTER TABLE product
    MODIFY COLUMN product_name VARCHAR(255) NOT NULL,
    MODIFY COLUMN product_price DECIMAL(19, 2) NOT NULL,
    MODIFY COLUMN created_at DATETIME NOT NULL,
    MODIFY COLUMN brand VARCHAR(255) NOT NULL,
    MODIFY COLUMN gender VARCHAR(50) NOT NULL,
    ADD CONSTRAINT chk_product_name_not_blank CHECK (CHAR_LENGTH(TRIM(product_name)) > 0),
    ADD CONSTRAINT chk_product_price_positive CHECK (product_price > 0),
    ADD CONSTRAINT chk_product_brand_not_blank CHECK (CHAR_LENGTH(TRIM(brand)) > 0),
    ADD CONSTRAINT chk_product_avaliation_range CHECK (avaliation >= 0.0 AND avaliation <= 5.0),
    ADD CONSTRAINT chk_product_gender_not_blank CHECK (CHAR_LENGTH(TRIM(gender)) > 0);

-- ==========================================
-- 2. Tabela: sneakers
-- ==========================================
ALTER TABLE sneakers
    MODIFY COLUMN sole VARCHAR(255) NOT NULL,
    MODIFY COLUMN material VARCHAR(255) NOT NULL,
    MODIFY COLUMN suitable_for VARCHAR(255) NOT NULL,
    MODIFY COLUMN type VARCHAR(255) NOT NULL,
    MODIFY COLUMN sneaker_closing VARCHAR(50) NOT NULL,
    MODIFY COLUMN shaft_height VARCHAR(50) NOT NULL,
    ADD CONSTRAINT chk_sneaker_sole_not_blank CHECK (CHAR_LENGTH(TRIM(sole)) > 0),
    ADD CONSTRAINT chk_sneaker_material_not_blank CHECK (CHAR_LENGTH(TRIM(material)) > 0),
    ADD CONSTRAINT chk_sneaker_type_not_blank CHECK (CHAR_LENGTH(TRIM(type)) > 0);

-- ==========================================
-- 3. Tabela: product_variation
-- ==========================================
ALTER TABLE product_variation
    DROP FOREIGN KEY fk_variation_product;

ALTER TABLE product_variation
    MODIFY COLUMN color VARCHAR(100) NOT NULL,
    MODIFY COLUMN size VARCHAR(50) NOT NULL,
    MODIFY COLUMN product_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_variation_product_v2
        FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE,
    ADD CONSTRAINT chk_variation_color_not_blank CHECK (CHAR_LENGTH(TRIM(color)) > 0),
    ADD CONSTRAINT chk_variation_size_not_blank CHECK (CHAR_LENGTH(TRIM(size)) > 0),
    ADD CONSTRAINT chk_variation_stock_non_negative CHECK (quantity_in_stock >= 0);