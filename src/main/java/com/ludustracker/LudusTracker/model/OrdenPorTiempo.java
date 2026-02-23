package com.ludustracker.LudusTracker.model;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrdenPorTiempo implements IOrderingStrategy {
    @Override
    public List<Juego> ordenar(List<Juego> lista) {
        return lista.stream()
                .sorted(Comparator.comparingDouble(Juego::getHorasJugadas).reversed())
                .collect(Collectors.toList());
    }
}
