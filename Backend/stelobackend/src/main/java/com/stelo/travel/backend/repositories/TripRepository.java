package com.stelo.travel.backend.repositories;

import com.stelo.travel.backend.models.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<Trip, String> {
    // Más adelante podemos agregar queries personalizadas
}
