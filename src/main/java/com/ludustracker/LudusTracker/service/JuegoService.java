package com.ludustracker.LudusTracker.service;

import com.ludustracker.LudusTracker.model.IOrderingStrategy;
import com.ludustracker.LudusTracker.model.Juego;
import com.ludustracker.LudusTracker.repositories.JuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JuegoService {
    @Autowired
    private JuegoRepository repository;
    private IOrderingStrategy strategy;

    public void estrategiaDeOrdenamiento(IOrderingStrategy s){
        this.strategy = s;
    }

    public List<Juego> obtenerBibliotecaOrdenada(){
        List<Juego> juegosOriginales = repository.findAll();

        if(strategy == null){ return juegosOriginales; }

        return strategy.ordenar(juegosOriginales);
    }

    public void guardarJuego (Juego j){
        repository.save(j);
    }



}
