package com.ludustracker.LudusTracker.service;

import com.ludustracker.LudusTracker.model.*;
import com.ludustracker.LudusTracker.repositories.JuegoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class JuegoService {

    private final JuegoRepository repository;

    public JuegoService(JuegoRepository repository) {
        this.repository = repository;
    }

    public List<Juego> obtenerBiblioteca(String criterio, String busqueda, EstadoJuego estado) {
        List<Juego> juegos;

        if (busqueda != null && !busqueda.isBlank()) {
            juegos = repository.findByTituloContainingIgnoreCase(busqueda.trim());
        } else if (estado != null) {
            juegos = repository.findByEstado(estado);
        } else {
            juegos = repository.findAll();
        }

        IOrderingStrategy strategy = resolverEstrategia(criterio);
        return (strategy != null) ? strategy.ordenar(juegos) : juegos;
    }

    private IOrderingStrategy resolverEstrategia(String criterio) {
        if ("favoritos".equalsIgnoreCase(criterio)) {
            return new OrdenPorFavoritos();
        } else if ("tiempo".equalsIgnoreCase(criterio)) {
            return new OrdenPorTiempo();
        } else if ("calificacion".equalsIgnoreCase(criterio)) {
            return new OrdenPorCalificacion();
        }
        return null;
    }

    public Juego obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Juego no encontrado con ID: " + id));
    }

    public Juego guardar(Juego juego) {
        validarJuego(juego);
        if (juego.getEstado() == null) {
            juego.setEstado(EstadoJuego.BACKLOG);
        }
        if (juego.getPortadaUrl() == null || juego.getPortadaUrl().isBlank()) {
            juego.setPortadaUrl(
                    "https://placehold.co/600x300/121216/ef4444?text=" + juego.getTitulo().replace(" ", "+"));
        }
        return repository.save(juego);
    }

    public void alternarFavorito(Long id) {
        Juego juego = obtenerPorId(id);
        juego.setEsFavorito(!juego.isEsFavorito());
        repository.save(juego);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el juego con ID: " + id);
        }
        repository.deleteById(id);
    }

    private void validarJuego(Juego juego) {
        if (juego == null || juego.getTitulo() == null || juego.getTitulo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El título del juego es obligatorio");
        }
        if (juego.getHorasJugadas() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Las horas jugadas no pueden ser negativas");
        }
        if (juego.getCalificacion() < 0 || juego.getCalificacion() > 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La calificación debe estar entre 0 y 10");
        }
    }
}