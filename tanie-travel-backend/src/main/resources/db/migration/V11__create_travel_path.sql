CREATE TABLE travel_path (
    id BIGSERIAL PRIMARY KEY,
    external_id VARCHAR(100) UNIQUE
);

ALTER TABLE travel_offer
ADD COLUMN travel_path_id BIGINT;

ALTER TABLE travel_offer
ADD CONSTRAINT fk_travel_offer_travel_path
FOREIGN KEY (travel_path_id)
REFERENCES travel_path(id);

ALTER TABLE flight_segment
ADD COLUMN travel_path_id BIGINT;

ALTER TABLE flight_segment
ADD CONSTRAINT fk_flight_segment_travel_path
FOREIGN KEY (travel_path_id)
REFERENCES travel_path(id);

ALTER TABLE flight_segment
DROP CONSTRAINT IF EXISTS fk_flight_segment_travel_offer;

ALTER TABLE flight_segment
DROP COLUMN IF EXISTS travel_offer_id;

ALTER TABLE flight_segment
ALTER COLUMN travel_path_id SET NOT NULL;