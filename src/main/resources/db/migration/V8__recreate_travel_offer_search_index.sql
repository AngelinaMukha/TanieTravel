CREATE INDEX idx_travel_offer_search
    ON travel_offer (
        departure_city_id,
        departure_date,
        nights,
        adults,
        children
    );