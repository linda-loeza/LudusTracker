package com.ludustracker.LudusTracker.model;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrdenPorFavoritos implements IOrderingStrategy {
    @Override
    public List<Juego> ordenar(List<Juego> lista) {
        return lista.stream()
                .sorted(Comparator.comparing(Juego::isEsFavorito).reversed())
                .collect(Collectors.toList());
    }
}