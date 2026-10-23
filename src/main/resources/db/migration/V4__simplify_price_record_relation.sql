ALTER TABLE price_record
    DROP CONSTRAINT fk_price_record_hotel,
    DROP CONSTRAINT fk_price_record_departure_city,
    DROP CONSTRAINT fk_price_record_tour_operator,
    DROP CONSTRAINT fk_price_record_meal_type;

ALTER TABLE price_record
    DROP CONSTRAINT chk_price_record_nights,
    DROP CONSTRAINT chk_price_record_adults,
    DROP CONSTRAINT chk_price_record_children;

ALTER TABLE price_record
    DROP COLUMN external_offer_id,
    DROP COLUMN hotel_id,
    DROP COLUMN departure_city_id,
    DROP COLUMN tour_operator_id,
    DROP COLUMN meal_type_id,
    DROP COLUMN departure_date,
    DROP COLUMN nights,
    DROP COLUMN adults,
    DROP COLUMN children;

ALTER TABLE price_record
    ADD COLUMN travel_offer_id BIGINT NOT NULL;

ALTER TABLE price_record
    ADD CONSTRAINT fk_price_record_travel_offer
        FOREIGN KEY (travel_offer_id)
        REFERENCES travel_offer(id);