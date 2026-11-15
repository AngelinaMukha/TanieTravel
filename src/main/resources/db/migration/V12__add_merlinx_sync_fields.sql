ALTER TABLE hotel
ADD COLUMN thumbnail_url TEXT;

-- logical_offer_key, as merlinX id is not stable, plus to avoid duplicates
-- availability_status - should customer see that offer?
-- last_seen_at - when merlinaX last time returned that offer, so we will if it still should be active
--MerlinX availability_status values: available, onrequest, notavailable, unknown
ALTER TABLE travel_offer
ADD COLUMN logical_offer_key VARCHAR(64),
ADD COLUMN last_seen_at TIMESTAMP,
ADD COLUMN availability_status VARCHAR(20);


-- Flight data returned by MerlinX
-- airline_type: gds, lowcost, unspecified
-- luggage:yes, no, unspecified
-- stops: yes,no, unspecified
ALTER TABLE travel_path
ADD COLUMN airline_type VARCHAR(20),
ADD COLUMN luggage VARCHAR(20),
ADD COLUMN stops VARCHAR(20),
ADD COLUMN seat_map_available BOOLEAN;


-- external_id should identify one destination and 1 hotel
CREATE UNIQUE INDEX unq_idx_destination_external_id
ON destination (external_id)
WHERE external_id IS NOT NULL;

CREATE UNIQUE INDEX unq_idx_hotel_external_id
ON hotel (external_id)
WHERE external_id IS NOT NULL;

-- our own stable id for offers from merlinX
CREATE UNIQUE INDEX unq_idx_travel_offer_logical_offer_key
ON travel_offer (logical_offer_key)
WHERE logical_offer_key IS NOT NULL;