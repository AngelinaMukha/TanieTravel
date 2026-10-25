ALTER TABLE hotel
    ALTER COLUMN rating TYPE NUMERIC(4, 2);

ALTER TABLE hotel
    ADD CONSTRAINT chk_hotel_rating
        CHECK (
            rating IS NULL
            OR (rating >= 0 AND rating <= 10)
        );