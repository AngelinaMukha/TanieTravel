package com.tanietravel.tanie_travel_backend.entity;

import com.tanietravel.tanie_travel_backend.enums.TravelRequestStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "travel_request")
@Getter
@Setter
@NoArgsConstructor
public class TravelRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "departure_city_id", nullable = false)
    private DepartureCity departureCity;

    @Column(name = "departure_date_from", nullable = false)
    private LocalDate departureDateFrom;

    @Column(name = "departure_date_to", nullable = false)
    private LocalDate departureDateTo;

    @Column(name = "nights_from", nullable = false)
    private Integer nightsFrom;

    @Column(name = "nights_to", nullable = false)
    private Integer nightsTo;

    @Column(nullable = false)
    private Integer adults;

    @Column(nullable = false)
    private Integer children = 0;

    @Column(name = "max_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal maxPrice;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Column(name = "agent_comment", columnDefinition = "TEXT")
    private String agentComment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TravelRequestStatus status = TravelRequestStatus.NEW;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}