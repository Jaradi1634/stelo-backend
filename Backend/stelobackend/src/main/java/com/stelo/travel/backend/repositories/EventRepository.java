package com.stelo.travel.backend.repositories;

import com.stelo.travel.backend.models.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, String> {

    List<Event> findByDayId(String dayId);

}
