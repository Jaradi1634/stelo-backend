package com.stelo.travel.backend.services;

import com.stelo.travel.backend.models.ItineraryDay;
import com.stelo.travel.backend.repositories.ItineraryDayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItineraryDayService {

    private final ItineraryDayRepository itineraryDayRepository;

    public List<ItineraryDay> getDaysByTripId(String tripId) {
        return itineraryDayRepository.findByTripId(tripId);
    }

    public Optional<ItineraryDay> getDayById(String id) {
        return itineraryDayRepository.findById(id);
    }

    public ItineraryDay createDay(ItineraryDay day) {
        return itineraryDayRepository.save(day);
    }

    public void deleteDay(String id) {
        itineraryDayRepository.deleteById(id);
    }
}
