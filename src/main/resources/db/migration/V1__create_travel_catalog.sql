CREATE TABLE country (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100),
    name VARCHAR(150) NOT NULL
);

CREATE TABLE destination (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100),
    name VARCHAR(150) NOT NULL,

    country_id BIGINT NOT NULL,
    CONSTRAINT fk_destination_country
        FOREIGN KEY (country_id)
        REFERENCES country(id)
);

CREATE TABLE hotel(
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100),
    name VARCHAR(200) NOT NULL,
    description TEXT,
    stars INTEGER,
    rating NUMERIC(3, 2),
    address VARCHAR(300),
    latitude NUMERIC(9, 6),
    longitude NUMERIC(9, 6),

    destination_id BIGINT NOT NULL,
    CONSTRAINT fk_hotel_destination
        FOREIGN KEY (destination_id)
        REFERENCES destination(id)
);