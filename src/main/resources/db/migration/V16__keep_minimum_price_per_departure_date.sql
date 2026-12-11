-- removes higher historical prices for the same departure date and profile
DELETE
FROM price_record
WHERE id IN (SELECT id
             FROM (SELECT id,
                          ROW_NUMBER() OVER (
                         PARTITION BY offer_price_profile_id, departure_date
                         ORDER BY price ASC, recorded_at ASC, id ASC
                    ) AS row_number
                   FROM price_record
                   )ranked
             WHERE row_number > 1);


ALTER TABLE price_record
    ADD CONSTRAINT uq_price_record_profile_departure
        UNIQUE (offer_price_profile_id, departure_date);

-- recalculate profile statistics after deleting records
UPDATE offer_price_profile p
SET price_records_count = (SELECT COUNT(*)
                           FROM price_record r
                           WHERE r.offer_price_profile_id = p.id),
    min_price_all_time  = (SELECT MIN(r.price)
                           FROM price_record r
                           WHERE r.offer_price_profile_id = p.id);