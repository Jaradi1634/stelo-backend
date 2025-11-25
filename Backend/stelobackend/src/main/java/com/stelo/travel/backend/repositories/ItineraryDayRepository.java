package com.stelo.travel.backend.repositories;

import com.stelo.travel.backend.models.ItineraryDay;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItineraryDayRepository extends JpaRepository<ItineraryDay, String> {

    List<ItineraryDay> findByTripId(String tripId);

}
