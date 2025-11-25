package com.stelo.travel.backend.controllers;

import com.stelo.travel.backend.models.Event;
import com.stelo.travel.backend.models.ItineraryDay;
import com.stelo.travel.backend.services.EventService;
import com.stelo.travel.backend.services.ItineraryDayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    private final ItineraryDayService itineraryDayService;

    // Obtener eventos de un día
    @GetMapping("/days/{dayId}/events")
    public ResponseEntity<List<Event>> getEvents(@PathVariable String dayId) {
        List<Event> events = eventService.getEventsByDay(dayId);
        return ResponseEntity.ok(events);
    }

    // Crear un evento dentro de un día
    @PostMapping("/days/{dayId}/events")
    public ResponseEntity<Event> createEvent(@PathVariable String dayId,
                                             @RequestBody Event event) {

        ItineraryDay day = itineraryDayService.getDayById(dayId)
                .orElseThrow(() -> new RuntimeException("Day not found"));

        event.setDay(day);
        Event saved = eventService.createEvent(event);

        return ResponseEntity.ok(saved);
    }

    // Eliminar un evento
    @DeleteMapping("/events/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable String eventId) {
        eventService.deleteEvent(eventId);
        return ResponseEntity.noContent().build();
    }
}
