package com.stelo.travel.backend.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "trips")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String title;

    private LocalDate startDate;

    private LocalDate endDate;

    private String coverImageUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    // Relación 1:N con los días del itinerario
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItineraryDay> days;

}
