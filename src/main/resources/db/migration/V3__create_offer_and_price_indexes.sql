CREATE INDEX idx_travel_offer_search
    ON travel_offer (
        departure_city_id,
        departure_date,
        nights,
        adults,
        children
    );

CREATE INDEX idx_travel_offer_hotel
    ON travel_offer (hotel_id);

CREATE INDEX idx_price_record_history
    ON price_record (
        hotel_id,
        adults,
        children,
        nights,
        departure_date
    );