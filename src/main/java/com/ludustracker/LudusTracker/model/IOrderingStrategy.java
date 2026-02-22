package com.ludustracker.LudusTracker.model;

import java.util.List;

public interface IOrderingStrategy {
    List<Juego> ordenar(List<Juego> lista);
}
