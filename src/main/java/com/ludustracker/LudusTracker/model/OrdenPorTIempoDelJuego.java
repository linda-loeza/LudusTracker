package com.ludustracker.LudusTracker.model;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrdenPorTIempoDelJuego implements IOrderingStrategy{
    @Override
    public List<Juego> ordenar(List<Juego> lista) {
            return lista.stream()
                    .sorted(Comparator.comparingDouble(Juego::getDuracionJuego).reversed())
                    .collect(Collectors.toList());
    }
}
