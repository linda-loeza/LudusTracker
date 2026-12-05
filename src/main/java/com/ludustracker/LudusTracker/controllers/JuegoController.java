package com.ludustracker.LudusTracker.controllers;

import com.ludustracker.LudusTracker.model.EstadoJuego;
import com.ludustracker.LudusTracker.model.Juego;
import com.ludustracker.LudusTracker.service.JuegoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Controller
public class JuegoController {

    private final JuegoService service;
    private final RestClient restClient = RestClient.create();

    public JuegoController(JuegoService service) {
        this.service = service;
    }

    @GetMapping({ "/", "/biblioteca" })
    public String obtenerLista(
            @RequestParam(name = "criterio", required = false) String criterio,
            @RequestParam(name = "busqueda", required = false) String busqueda,
            @RequestParam(name = "estado", required = false) EstadoJuego estado,
            @RequestParam(name = "editarId", required = false) Long editarId,
            Model model) {

        model.addAttribute("juegos", service.obtenerBiblioteca(criterio, busqueda, estado));
        model.addAttribute("criterioActual", criterio);
        model.addAttribute("busquedaActual", busqueda);
        model.addAttribute("estadoActual", estado);
        model.addAttribute("estados", EstadoJuego.values());
        model.addAttribute("juegoForm", (editarId != null) ? service.obtenerPorId(editarId) : new Juego());

        return "biblioteca";
    }

    @PostMapping("/biblioteca/guardar")
    public String guardarJuego(@ModelAttribute Juego juego) {
        service.guardar(juego);
        return "redirect:/biblioteca";
    }

    @PostMapping("/biblioteca/{id}/favorito")
    public String alternarFavorito(@PathVariable Long id) {
        service.alternarFavorito(id);
        return "redirect:/biblioteca";
    }

    @PostMapping("/biblioteca/{id}/eliminar")
    public String eliminarJuego(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/biblioteca";
    }

    // Nuevo endpoint JSON que busca la portada automáticamente en Steam
    @GetMapping("/api/portada")
    @ResponseBody
    @SuppressWarnings("unchecked")
    public Map<String, String> buscarPortada(@RequestParam String titulo) {
        try {
            Map<String, Object> respuesta = restClient.get()
                    .uri("https://store.steampowered.com/api/storesearch/?term={titulo}&l=spanish&cc=MX", titulo)
                    .retrieve()
                    .body(Map.class);

            if (respuesta != null && respuesta.get("items") instanceof List<?> items && !items.isEmpty()) {
                Map<String, Object> primerJuego = (Map<String, Object>) items.get(0);
                Object appId = primerJuego.get("id");
                // Portada vertical oficial (600x900) de Steam CDN
                String urlPortada = "https://cdn.cloudflare.steamstatic.com/steam/apps/" + appId
                        + "/library_600x900.jpg";
                return Map.of("url", urlPortada);
            }
        } catch (Exception ignored) {
        }
        return Map.of("url", "");
    }
}