-- Flyway V1: initial schema
-- Creates the url_mappings table that backs the UrlMapping entity.

CREATE TABLE url_mappings (
    id          BIGSERIAL PRIMARY KEY,
    slug        VARCHAR(10)   NOT NULL UNIQUE,
    original_url VARCHAR(2048) NOT NULL,
    created_at  TIMESTAMPTZ   NOT NULL DEFAULT NOW(),
    click_count BIGINT        NOT NULL DEFAULT 0
);

-- Index on slug since every redirect hits this column.
CREATE INDEX idx_url_mappings_slug ON url_mappings (slug);
