package com.tanietravel.tanie_travel_backend.entity;

import com.tanietravel.tanie_travel_backend.enums.FlightDirection;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "flight_segment")
@Getter
@Setter
@NoArgsConstructor
public class FlightSegment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "travel_path_id", nullable = false)
    private TravelPath travelPath;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FlightDirection direction;

    @Column(name = "segment_order", nullable = false)
    private Integer segmentOrder;

    @Column(name = "departure_airport_code", length = 10, nullable = false)
    private String departureAirportCode;

    @Column(name = "arrival_airport_code", length = 10, nullable = false)
    private String arrivalAirportCode;

    @Column(name = "departure_at", nullable = false)
    private LocalDateTime departureAt;

    @Column(name = "arrival_at", nullable = false)
    private LocalDateTime arrivalAt;

    @Column(name = "airline_code", length = 20)
    private String airlineCode;

    @Column(name = "flight_number", length = 30)
    private String flightNumber;
}