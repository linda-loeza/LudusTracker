package com.ludustracker.LudusTracker.model;

import java.util.List;

public class OrdenPorTiempo implements IOrderingStrategy{
    @Override
    public List<Juego> ordenar(List<Juego> lista) {
        return lista.stream()
                .sorted(Comparator.comparingDouble(j -> j.getHorasJugadas).reversed())
                .collect(Collectors.toList());
    }
}
