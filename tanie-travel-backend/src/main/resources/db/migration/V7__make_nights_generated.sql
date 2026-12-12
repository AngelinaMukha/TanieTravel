DROP INDEX IF EXISTS idx_travel_offer_search;

ALTER TABLE travel_offer
DROP CONSTRAINT IF EXISTS chk_travel_offer_nights;

ALTER TABLE travel_offer
DROP COLUMN nights;

ALTER TABLE travel_offer
ADD COLUMN nights INTEGER
GENERATED ALWAYS AS (return_date - departure_date)
STORED
NOT NULL;