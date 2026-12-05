package com.ludustracker.LudusTracker.service;

import com.ludustracker.LudusTracker.model.*;
import com.ludustracker.LudusTracker.repositories.JuegoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class JuegoService {

    private final JuegoRepository repository;

    public JuegoService(JuegoRepository repository) {
        this.repository = repository;
    }

    public List<Juego> obtenerBiblioteca(
            String criterio,
            String busqueda,
            EstadoJuego estado,
            Plataforma plataforma,
            Double notaMinima,
            Boolean soloFavoritos,
            Boolean soloPlatinados) {

        List<Juego> juegos = repository.findAll().stream()
                .filter(j -> busqueda == null || busqueda.isBlank()
                        || j.getTitulo().toLowerCase().contains(busqueda.trim().toLowerCase())
                        || (j.getGenero() != null
                                && j.getGenero().toLowerCase().contains(busqueda.trim().toLowerCase())))
                .filter(j -> estado == null || j.getEstado() == estado)
                .filter(j -> plataforma == null || j.getPlataforma() == plataforma)
                .filter(j -> notaMinima == null || j.getCalificacion() >= notaMinima)
                .filter(j -> soloFavoritos == null || !soloFavoritos || j.isEsFavorito())
                .filter(j -> soloPlatinados == null || !soloPlatinados || j.isPlatinado())
                .toList();

        IOrderingStrategy estrategia = resolverEstrategia(criterio);
        return estrategia.ordenar(juegos);
    }

    public Map<String, Object> obtenerEstadisticas() {
        List<Juego> todos = repository.findAll();
        long totalJuegos = todos.size();
        int totalHoras = todos.stream().mapToInt(Juego::getHorasJugadas).sum();
        long jugando = todos.stream().filter(j -> j.getEstado() == EstadoJuego.JUGANDO).count();
        long backlog = todos.stream().filter(j -> j.getEstado() == EstadoJuego.BACKLOG).count();
        long completados = todos.stream().filter(j -> j.getEstado() == EstadoJuego.COMPLETADO).count();
        long platinos = todos.stream().filter(Juego::isPlatinado).count();

        double promedioNota = todos.stream()
                .filter(j -> j.getCalificacion() > 0)
                .mapToDouble(Juego::getCalificacion)
                .average()
                .orElse(0.0);

        return Map.of(
                "totalJuegos", totalJuegos,
                "totalHoras", totalHoras,
                "jugando", jugando,
                "backlog", backlog,
                "completados", completados,
                "platinos", platinos,
                "promedioNota", String.format("%.1f", promedioNota));
    }

    public List<Juego> listarTodosCrudo() {
        return repository.findAll();
    }

    public Juego obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Juego no encontrado"));
    }

    public Juego guardar(Juego juego) {
        if (juego.getTitulo() == null || juego.getTitulo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El título es obligatorio");
        }
        if (juego.getHorasJugadas() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Las horas no pueden ser negativas");
        }
        if (juego.getCalificacion() < 0 || juego.getCalificacion() > 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La calificación debe estar entre 0 y 10");
        }

        if (juego.getEstado() == null)
            juego.setEstado(EstadoJuego.BACKLOG);
        if (juego.getPlataforma() == null)
            juego.setPlataforma(Plataforma.PC);
        if (juego.getPrioridad() == null)
            juego.setPrioridad(Prioridad.MEDIA);
        if (juego.isPlatinado() && juego.getEstado() != EstadoJuego.COMPLETADO) {
            juego.setEstado(EstadoJuego.COMPLETADO);
        }
        juego.setFechaActualizacion(LocalDate.now());

        if (juego.getPortadaUrl() == null || juego.getPortadaUrl().isBlank()) {
            String tituloLimpio = juego.getTitulo().trim().replace(" ", "+");
            juego.setPortadaUrl("https://placehold.co/600x300/121216/ef4444?text=" + tituloLimpio);
        }

        return repository.save(juego);
    }

    public void alternarFavorito(Long id) {
        Juego juego = obtenerPorId(id);
        juego.setEsFavorito(!juego.isEsFavorito());
        repository.save(juego);
    }

    public void alternarPlatino(Long id) {
        Juego juego = obtenerPorId(id);
        juego.setPlatinado(!juego.isPlatinado());
        if (juego.isPlatinado() && juego.getEstado() != EstadoJuego.COMPLETADO) {
            juego.setEstado(EstadoJuego.COMPLETADO);
        }
        juego.setFechaActualizacion(LocalDate.now());
        repository.save(juego);
    }

    public void sumarHora(Long id) {
        Juego juego = obtenerPorId(id);
        juego.setHorasJugadas(juego.getHorasJugadas() + 1);
        juego.setFechaActualizacion(LocalDate.now());
        repository.save(juego);
    }

    public void cambiarEstado(Long id, EstadoJuego nuevoEstado) {
        Juego juego = obtenerPorId(id);
        juego.setEstado(nuevoEstado);
        juego.setFechaActualizacion(LocalDate.now());
        repository.save(juego);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el juego a eliminar");
        }
        repository.deleteById(id);
    }

    private IOrderingStrategy resolverEstrategia(String criterio) {
        if ("calificacion".equalsIgnoreCase(criterio)) {
            return new OrdenPorCalificacion();
        }
        if ("tiempo".equalsIgnoreCase(criterio)) {
            return new OrdenPorTiempo();
        }
        return new OrdenPorFavoritos();
    }
}