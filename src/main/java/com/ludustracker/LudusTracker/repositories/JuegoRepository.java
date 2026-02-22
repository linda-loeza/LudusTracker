package com.ludustracker.LudusTracker.repositories;

import com.ludustracker.LudusTracker.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository; // Importación necesaria
import org.springframework.stereotype.Repository;

@Repository
public interface JuegoRepository extends JpaRepository<Juego, Long> {
}