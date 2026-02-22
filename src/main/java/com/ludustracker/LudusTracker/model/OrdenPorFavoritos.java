package com.ludustracker.LudusTracker.model;

import java.util.List;
import java.util.stream.Collectors;

public class OrdenPorFavoritos implements IOrderingStrategy{
    @Override
    public List<Juego> ordenar(List<Juego> lista) {
        return lista.stream()
                .filter(Juego::isEsFavorito)
                .collect(Collectors.toList());
    }
}
