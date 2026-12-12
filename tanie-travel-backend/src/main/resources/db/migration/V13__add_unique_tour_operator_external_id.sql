CREATE UNIQUE INDEX unq_idx_tour_operator_external_id
ON tour_operator (external_id)
WHERE external_id IS NOT NULL;