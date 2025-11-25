package com.stelo.travel.backend.controllers;

import com.stelo.travel.backend.models.ItineraryDay;
import com.stelo.travel.backend.models.Trip;
import com.stelo.travel.backend.services.ItineraryDayService;
import com.stelo.travel.backend.services.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ItineraryDayController {

    private final ItineraryDayService itineraryDayService;
    private final TripService tripService;

    // Obtener los días de un viaje
    @GetMapping("/trips/{tripId}/days")
    public ResponseEntity<List<ItineraryDay>> getDaysByTrip(@PathVariable String tripId) {
        List<ItineraryDay> days = itineraryDayService.getDaysByTripId(tripId);
        return ResponseEntity.ok(days);
    }

    // Crear un día dentro de un viaje específico
    @PostMapping("/trips/{tripId}/days")
    public ResponseEntity<ItineraryDay> createDay(@PathVariable String tripId,
                                                  @RequestBody ItineraryDay day) {
        Trip trip = tripService.getTripById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        day.setTrip(trip);
        ItineraryDay saved = itineraryDayService.createDay(day);

        return ResponseEntity.ok(saved);
    }

    // Eliminar un día
    @DeleteMapping("/days/{dayId}")
    public ResponseEntity<Void> deleteDay(@PathVariable String dayId) {
        itineraryDayService.deleteDay(dayId);
        return ResponseEntity.noContent().build();
    }
}
