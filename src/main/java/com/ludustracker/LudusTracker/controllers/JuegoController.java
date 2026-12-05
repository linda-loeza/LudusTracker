package com.ludustracker.LudusTracker.controllers;

import com.ludustracker.LudusTracker.model.*;
import com.ludustracker.LudusTracker.service.JuegoService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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
            @RequestParam(name = "criterio", required = false, defaultValue = "favoritos") String criterio,
            @RequestParam(name = "busqueda", required = false) String busqueda,
            @RequestParam(name = "estado", required = false) EstadoJuego estado,
            @RequestParam(name = "plataforma", required = false) Plataforma plataforma,
            @RequestParam(name = "notaMinima", required = false) Double notaMinima,
            @RequestParam(name = "soloFavoritos", required = false) Boolean soloFavoritos,
            @RequestParam(name = "soloPlatinados", required = false) Boolean soloPlatinados, // <--- 1. LO RECIBES AQUÍ
            @RequestParam(name = "editarId", required = false) Long editarId,
            Model model) {

        model.addAttribute("juegos", service.obtenerBiblioteca(
                criterio, busqueda, estado, plataforma, notaMinima, soloFavoritos, soloPlatinados)); // <--- 2. LO PASAS
                                                                                                     // AL SERVICIO AQUÍ

        model.addAttribute("enCurso", service.obtenerBiblioteca(
                "favoritos", null, EstadoJuego.JUGANDO, null, null, null, null)); // <--- Aquí agrega un null al final
                                                                                  // porque ahora recibe 7 datos

        model.addAttribute("stats", service.obtenerEstadisticas());

        // Conservar filtros activos en la interfaz
        model.addAttribute("criterioActual", criterio);
        model.addAttribute("busquedaActual", busqueda);
        model.addAttribute("estadoActual", estado);
        model.addAttribute("plataformaActual", plataforma);
        model.addAttribute("notaMinimaActual", notaMinima);
        model.addAttribute("soloFavoritosActual", Boolean.TRUE.equals(soloFavoritos));
        model.addAttribute("soloPlatinadosActual", Boolean.TRUE.equals(soloPlatinados)); // <--- 3. LO MANDAS AL HTML
                                                                                         // AQUÍ

        // Catálogos para los <select>
        model.addAttribute("estados", EstadoJuego.values());
        model.addAttribute("plataformas", Plataforma.values());
        model.addAttribute("prioridades", Prioridad.values());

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

    @PostMapping("/biblioteca/{id}/platino")
    public String alternarPlatino(@PathVariable Long id) {
        service.alternarPlatino(id);
        return "redirect:/biblioteca";
    }

    @PostMapping("/biblioteca/{id}/sumar-hora")
    public String sumarHora(@PathVariable Long id) {
        service.sumarHora(id);
        return "redirect:/biblioteca";
    }

    @PostMapping("/biblioteca/{id}/estado")
    public String cambiarEstado(@PathVariable Long id, @RequestParam EstadoJuego estado) {
        service.cambiarEstado(id, estado);
        return "redirect:/biblioteca";
    }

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
                String urlPortada = "https://shared.akamai.steamstatic.com/store_item_assets/steam/apps/" + appId
                        + "/header.jpg";
                return Map.of("url", urlPortada);
            }
        } catch (Exception ignored) {
        }
        return Map.of("url", "");
    }

    @GetMapping("/api/exportar")
    public ResponseEntity<List<Juego>> exportarRespaldo() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"ludus-tracker-backup.json\"")
                .contentType(MediaType.APPLICATION_JSON)
                .body(service.listarTodosCrudo());
    }
}