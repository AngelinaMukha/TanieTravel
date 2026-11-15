package com.tanietravel.tanie_travel_backend.entity;

import com.tanietravel.tanie_travel_backend.enums.AirlineType;
import com.tanietravel.tanie_travel_backend.enums.YesNoUnknown;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "travel_path")
@Getter
@Setter
@NoArgsConstructor
public class TravelPath {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_id", unique = true, length = 100)
    private String externalId;

    @Enumerated(EnumType.STRING)
    @Column(name = "airline_type", length = 20)
    private AirlineType airlineType;

    @Enumerated(EnumType.STRING)
    @Column(name = "luggage", length = 20)
    private YesNoUnknown luggage;

    @Enumerated(EnumType.STRING)
    @Column(name = "stops", length = 20)
    private YesNoUnknown stops;

    @Column(name = "seat_map_available")
    private Boolean seatMapAvailable;
}