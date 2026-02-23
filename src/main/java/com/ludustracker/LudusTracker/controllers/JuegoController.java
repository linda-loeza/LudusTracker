package com.ludustracker.LudusTracker.controllers;

import com.ludustracker.LudusTracker.model.*;
import org.springframework.ui.Model;
import com.ludustracker.LudusTracker.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class JuegoController {
    @Autowired
    private JuegoService service;

    @GetMapping("/biblioteca")
    public String obtenerLista(@RequestParam(name = "criterio", required = false) String criterio, Model model){

        if("favoritos".equals(criterio)){
            service.estrategiaDeOrdenamiento(new OrdenPorFavoritos());
        }else if ("tiempo".equals(criterio)){
            service.estrategiaDeOrdenamiento(new OrdenPorTiempo());
        }else if("calificacion".equals(criterio)){
            service.estrategiaDeOrdenamiento(new OrdenPorCalificacion());
        }else if("duracion".equals(criterio)){
            service.estrategiaDeOrdenamiento(new OrdenPorTIempoDelJuego());
        }

        List<Juego> biblioteca = service.obtenerBibliotecaOrdenada();
        model.addAttribute("juegos", biblioteca);
        return "biblioteca";
    }

    @PostMapping("/biblioteca/guardar")
    public String guardarJuego(@RequestParam String titulo,
                               @RequestParam int horasJugadas,
                               @RequestParam int duracionJuego,
                               @RequestParam double calificacion,
                               @RequestParam(required = false) boolean esFavorito) {

        Juego nuevoJuego = new Juego();
        nuevoJuego.setTitulo(titulo);
        nuevoJuego.setHorasJugadas(horasJugadas);
        nuevoJuego.setDuracionJuego(duracionJuego);
        nuevoJuego.setCalificacion(calificacion);
        nuevoJuego.setEsFavorito(esFavorito);
        nuevoJuego.setEstado(EstadoJuego.BACKLOG); //por defecto le pongo que no esta finalizado

        service.guardarJuego(nuevoJuego);

        // Redireccionamos de nuevo a la lista para ver el cambio
        return "redirect:/biblioteca";
    }
}
