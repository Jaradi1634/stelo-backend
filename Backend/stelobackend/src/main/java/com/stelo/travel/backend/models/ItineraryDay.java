package com.stelo.travel.backend.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "itinerary_days")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItineraryDay {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private LocalDate date;          // fecha del día, ej. 2025-11-26

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;              // viaje al que pertenece este día

    @OneToMany(mappedBy = "day", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Event> events;     // lista de eventos de este día
}
