CREATE TABLE departure_city (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100),
    name VARCHAR(150) NOT NULL
);
CREATE TABLE meal_type (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100),
    name VARCHAR(100) NOT NULL
);
CREATE TABLE tour_operator (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100),
    name VARCHAR(150) NOT NULL
);

CREATE TABLE travel_offer (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100) NOT NULL UNIQUE,

    hotel_id BIGINT NOT NULL,
    departure_city_id BIGINT NOT NULL,
    tour_operator_id BIGINT NOT NULL,
    meal_type_id BIGINT NOT NULL,

    departure_date DATE NOT NULL,
    return_date DATE NOT NULL,
    nights INTEGER NOT NULL,
    adults INTEGER NOT NULL,
    children INTEGER NOT NULL DEFAULT 0,
    price NUMERIC(12, 2) NOT NULL,
    available_places INTEGER,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_travel_offer_hotel
        FOREIGN KEY (hotel_id)
        REFERENCES hotel(id),

    CONSTRAINT fk_travel_offer_departure_city
        FOREIGN KEY (departure_city_id)
        REFERENCES departure_city(id),

    CONSTRAINT fk_travel_offer_meal_type
        FOREIGN KEY (meal_type_id)
        REFERENCES meal_type(id),

    CONSTRAINT fk_travel_offer_tour_operator
               FOREIGN KEY (tour_operator_id)
               REFERENCES tour_operator(id),

    CONSTRAINT chk_travel_offer_nights
        CHECK (nights > 0),

    CONSTRAINT chk_travel_offer_adults
        CHECK (adults > 0),

    CONSTRAINT chk_travel_offer_children
        CHECK (children >= 0),

    CONSTRAINT chk_travel_offer_price
        CHECK (price >= 0),

    CONSTRAINT chk_travel_offer_available_places
        CHECK (available_places IS NULL OR available_places >= 0),

    CONSTRAINT chk_travel_offer_dates
        CHECK (return_date > departure_date)
);

CREATE TABLE price_record (
    id BIGSERIAL PRIMARY KEY,
    external_offer_id VARCHAR(100),

    hotel_id BIGINT NOT NULL,
        departure_city_id BIGINT NOT NULL,
        tour_operator_id BIGINT NOT NULL,
        meal_type_id BIGINT NOT NULL,

    departure_date DATE NOT NULL,
    nights INTEGER NOT NULL,
    adults INTEGER NOT NULL,
    children INTEGER NOT NULL DEFAULT 0,
    price NUMERIC(12, 2) NOT NULL,
    recorded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_price_record_hotel
        FOREIGN KEY (hotel_id)
        REFERENCES hotel(id),

    CONSTRAINT fk_price_record_departure_city
        FOREIGN KEY (departure_city_id)
        REFERENCES departure_city(id),

    CONSTRAINT fk_price_record_tour_operator
        FOREIGN KEY (tour_operator_id)
        REFERENCES tour_operator(id),

    CONSTRAINT fk_price_record_meal_type
        FOREIGN KEY (meal_type_id)
        REFERENCES meal_type(id),

    CONSTRAINT chk_price_record_nights
        CHECK (nights > 0),

    CONSTRAINT chk_price_record_adults
        CHECK (adults > 0),

    CONSTRAINT chk_price_record_children
        CHECK (children >= 0),

    CONSTRAINT chk_price_record_price
        CHECK (price >= 0)
);