package com.tanietravel.tanie_travel_backend.specification;

import com.tanietravel.tanie_travel_backend.dto.OfferSearchCriteria;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class TravelOfferSpecification {

    public static Specification<TravelOffer> withCriteria(OfferSearchCriteria criteria) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(criteriaBuilder.isTrue(root.get("active")));

            if (criteria.departureCityId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("departureCity").get("id"), criteria.departureCityId()));
            }

            if (criteria.destinationId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("hotel").get("destination").get("id"), criteria.destinationId()));
            }

            if (criteria.departureFrom() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("departureDate"), criteria.departureFrom()));
            }

            if (criteria.departureTo() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("departureDate"), criteria.departureTo()));
            }

            if (criteria.nights() != null) {
                predicates.add(criteriaBuilder.equal(root.get("nights"), criteria.nights()));
            }

            if (criteria.adults() != null) {
                predicates.add(criteriaBuilder.equal(root.get("adults"), criteria.adults()));
            }

            if (criteria.children() != null) {
                predicates.add(criteriaBuilder.equal(root.get("children"), criteria.children()));
            }

            if (criteria.minPrice() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), criteria.minPrice()));
            }

            if (criteria.maxPrice() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), criteria.maxPrice()));
            }

            if (criteria.minHotelStars() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("hotel").get("stars"), criteria.minHotelStars()));
            }

            if (criteria.minHotelRating() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("hotel").get("rating"), criteria.minHotelRating()));
            }

            if (criteria.tourOperatorId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("tourOperator").get("id"), criteria.tourOperatorId()));
            }

            if (criteria.mealTypeId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("mealType").get("id"), criteria.mealTypeId()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}