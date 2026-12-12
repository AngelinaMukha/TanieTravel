CREATE TABLE flight_segment (
    id BIGSERIAL PRIMARY KEY,
    travel_offer_id BIGINT NOT NULL,

    direction VARCHAR(20) NOT NULL,
    segment_order INTEGER NOT NULL,
    departure_airport_code VARCHAR(10) NOT NULL,
    arrival_airport_code VARCHAR(10) NOT NULL,
    departure_at TIMESTAMP NOT NULL,
    arrival_at TIMESTAMP NOT NULL,
    airline_code VARCHAR(20),
    flight_number VARCHAR(30),

    CONSTRAINT fk_flight_segment_travel_offer
        FOREIGN KEY (travel_offer_id)
        REFERENCES travel_offer(id),

    CONSTRAINT chk_flight_segment_direction
        CHECK (direction IN ('OUTBOUND', 'RETURN')),

    CONSTRAINT chk_flight_segment_order
        CHECK (segment_order > 0),

    CONSTRAINT chk_flight_segment_dates
        CHECK (arrival_at > departure_at)
);