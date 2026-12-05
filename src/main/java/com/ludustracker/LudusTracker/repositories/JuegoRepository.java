package com.ludustracker.LudusTracker.repositories;

import com.ludustracker.LudusTracker.model.EstadoJuego;
import com.ludustracker.LudusTracker.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuegoRepository extends JpaRepository<Juego, Long> {
    List<Juego> findByTituloContainingIgnoreCase(String titulo);

    List<Juego> findByEstado(EstadoJuego estado);
}