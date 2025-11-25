package com.stelo.travel.backend.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String title;                 // ej. "Tour por Siena"
    private String location;              // ej. "Piazza del Campo"
    private LocalDateTime startDateTime;  // inicio
    private LocalDateTime endDateTime;    // fin

    @Column(columnDefinition = "TEXT")
    private String notes;                 // contenido del evento (como lo de tus capturas)

    @ManyToOne
    @JoinColumn(name = "day_id")
    private ItineraryDay day;             // día al que pertenece
}
