package com.ludustracker.LudusTracker;

import com.ludustracker.LudusTracker.model.EstadoJuego;
import com.ludustracker.LudusTracker.model.Juego;
import com.ludustracker.LudusTracker.repositories.JuegoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LudusTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(LudusTrackerApplication.class, args);
    }

    @Bean
    CommandLineRunner init(JuegoRepository repository) {
        return args -> {
            // Insertamos datos iniciales para que la tabla no esté vacía
            repository.save(new Juego(null, "Elden Ring", "Acción RPG", "url1", 120, 100, 5.0, true, EstadoJuego.JUGANDO));
            repository.save(new Juego(null, "Hollow Knight", "Metroidvania", "url2", 40, 70, 4.8, false, EstadoJuego.COMPLETADO));
            repository.save(new Juego(null, "Stardew Valley", "Simulador", "url3", 200, 1000, 4.5, true, EstadoJuego.BACKLOG));
        };
    }
}