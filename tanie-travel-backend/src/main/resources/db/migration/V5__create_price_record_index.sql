CREATE INDEX idx_price_record_offer_history
    ON price_record (
        travel_offer_id,
        recorded_at
    );