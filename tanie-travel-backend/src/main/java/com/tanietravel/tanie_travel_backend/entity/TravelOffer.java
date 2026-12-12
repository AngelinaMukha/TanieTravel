package com.tanietravel.tanie_travel_backend.entity;

import com.tanietravel.tanie_travel_backend.enums.CurrencyCode;
import com.tanietravel.tanie_travel_backend.enums.OfferAvailabilityStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "travel_offer")
@Getter
@Setter
@NoArgsConstructor
public class TravelOffer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_id", nullable = false, unique = true, length = 800)
    private String externalId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departure_city_id", nullable = false)
    private DepartureCity departureCity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_operator_id", nullable = false)
    private TourOperator tourOperator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "meal_type_id", nullable = false)
    private MealType mealType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "travel_path_id")
    private TravelPath travelPath;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "offer_price_profile_id", nullable = false)
    private OfferPriceProfile offerPriceProfile;

    @Column(name = "departure_date", nullable = false)
    private LocalDate departureDate;

    @Column(name = "return_date", nullable = false)
    private LocalDate returnDate;

    @Column(nullable = false, insertable = false, updatable = false)
    private Integer nights;

    @Column(nullable = false)
    private Integer adults;

    @Column(nullable = false)
    private Integer children;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "available_places")
    private Integer availablePlaces;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "room_type", length = 200, nullable = false)
    private String roomType = "Standard";

    @Column(name = "currency", length = 3, nullable = false)
    @Enumerated(EnumType.STRING)
    private CurrencyCode currency = CurrencyCode.PLN;

    @Column(name = "logical_offer_key", length = 64)
    private String logicalOfferKey;

    @Column(name = "last_seen_at")
    private LocalDateTime lastSeenAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "availability_status", length = 20)
    private OfferAvailabilityStatus availabilityStatus;

    @PrePersist //before inserts
    public void onCreate() {
        LocalDateTime now = LocalDateTime.now();

        if (createdAt == null) {
            createdAt = now;
        }

        if (updatedAt == null) {
            updatedAt = now;
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}