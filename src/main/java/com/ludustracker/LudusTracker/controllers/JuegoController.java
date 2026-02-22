package com.ludustracker.LudusTracker.controllers;

import org.springframework.ui.Model;
import com.ludustracker.LudusTracker.model.Juego;
import com.ludustracker.LudusTracker.model.OrdenPorCalificacion;
import com.ludustracker.LudusTracker.model.OrdenPorFavoritos;
import com.ludustracker.LudusTracker.model.OrdenPorTiempo;
import com.ludustracker.LudusTracker.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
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
        }

        List<Juego> biblioteca = service.obtenerBibliotecaOrdenada();
        model.addAttribute("juegos", biblioteca);
        return "biblioteca";
    }
}
