CREATE TABLE offer_price_profile
(
    id                  BIGSERIAL PRIMARY KEY,

    hotel_id            BIGINT         NOT NULL,
    departure_city_id   BIGINT         NOT NULL,
    meal_type_id        BIGINT         NOT NULL,

    nights              INTEGER        NOT NULL,
    adults              INTEGER        NOT NULL,
    children            INTEGER        NOT NULL,
    min_price_all_time  NUMERIC(10, 2),
    price_records_count BIGINT         NOT NULL DEFAULT 0,
    created_at          TIMESTAMP      NOT NULL DEFAULT NOW(),
    updated_at          TIMESTAMP      NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_offer_price_profile_hotel
    FOREIGN KEY (hotel_id)
    REFERENCES hotel (id),

    CONSTRAINT fk_offer_price_profile_departure_city
    FOREIGN KEY (departure_city_id)
    REFERENCES departure_city (id),

    CONSTRAINT fk_offer_price_profile_meal_type
    FOREIGN KEY (meal_type_id)
    REFERENCES meal_type (id),

    CONSTRAINT uq_offer_price_profile
        UNIQUE (
            hotel_id,
            departure_city_id,
            meal_type_id,
            nights,
            adults,
            children
        )
);


ALTER TABLE travel_offer
ADD COLUMN offer_price_profile_id BIGINT;

ALTER TABLE price_record
ADD COLUMN offer_price_profile_id BIGINT;

ALTER TABLE price_record
ADD COLUMN departure_date DATE;


-- Create profiles from all existing offers
INSERT INTO offer_price_profile(
    hotel_id,
    departure_city_id,
    meal_type_id,
    nights,
    adults,
    children)
SELECT DISTINCT
    hotel_id,
    departure_city_id,
    meal_type_id,
    nights,
    adults,
    children
FROM travel_offer;


--  Connect existing TravelOffer rows to their profile
UPDATE travel_offer travel_offer
SET offer_price_profile_id = profile.id
FROM offer_price_profile profile
WHERE profile.hotel_id = travel_offer.hotel_id
AND profile.departure_city_id = travel_offer.departure_city_id
AND profile.meal_type_id = travel_offer.meal_type_id
AND profile.nights = travel_offer.nights
AND profile.adults = travel_offer.adults
AND profile.children = travel_offer.children;


-- Move existing price history from TravelOffer to OfferPriceProfile
UPDATE price_record price_record
SET offer_price_profile_id = travel_offer.offer_price_profile_id,
departure_date = travel_offer.departure_date
FROM travel_offer travel_offer
WHERE price_record.travel_offer_id = travel_offer.id;


-- Calculate current minimum and count from existing history
UPDATE offer_price_profile profile
SET min_price_all_time = stats.min_price,
    price_records_count = stats.records_count,
    updated_at = NOW()
    FROM
    (SELECT
        offer_price_profile_id,
        MIN(price) AS min_price,
        COUNT(*) AS records_count
    FROM price_record
    WHERE offer_price_profile_id IS NOT NULL
    GROUP BY offer_price_profile_id
    ) stats
WHERE profile.id = stats.offer_price_profile_id;


-- Now every existing offer/profile relation should exist.
ALTER TABLE travel_offer
ALTER COLUMN offer_price_profile_id SET NOT NULL;

ALTER TABLE price_record
ALTER COLUMN offer_price_profile_id SET NOT NULL;

ALTER TABLE price_record
ALTER COLUMN departure_date SET NOT NULL;


ALTER TABLE travel_offer
ADD CONSTRAINT fk_travel_offer_price_profile
FOREIGN KEY (offer_price_profile_id)
REFERENCES offer_price_profile (id);


ALTER TABLE price_record
ADD CONSTRAINT fk_price_record_price_profile
FOREIGN KEY (offer_price_profile_id)
REFERENCES offer_price_profile (id);


CREATE INDEX idx_travel_offer_price_profile
ON travel_offer (offer_price_profile_id);

CREATE INDEX idx_price_record_profile_recorded
ON price_record (
         offer_price_profile_id,
         recorded_at
    );

CREATE INDEX idx_price_record_profile_departure
ON price_record (
        offer_price_profile_id,
        departure_date
    );


-- PriceRecord no longer belongs to one concrete TravelOffer, so drop connection
ALTER TABLE price_record
DROP COLUMN travel_offer_id;