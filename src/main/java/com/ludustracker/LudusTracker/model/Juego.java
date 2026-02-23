package com.ludustracker.LudusTracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "juegos")

public class
Juego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String descripcion;
    private String portadaUrl;
    private int horasJugadas;
    private int duracionJuego;
    private double calificacion;
    private boolean esFavorito;

    @Enumerated(EnumType.STRING)
    private EstadoJuego estado;

    //CONSTRUCTOR VACÍO (Obligatorio para Spring/JPA)
    public Juego() {

    }
    //constructor normal
    public Juego(Long id, String titulo, String descripcion, String portadaUrl, int horasJugadas, int duracionJuego, double calificacion, boolean esFavorito, EstadoJuego estado) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.portadaUrl = portadaUrl;
        this.horasJugadas = horasJugadas;
        this.duracionJuego = duracionJuego;
        this.calificacion = calificacion;
        this.esFavorito = esFavorito;
        this.estado = estado;
    }



    //getters
    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPortadaUrl() {
        return portadaUrl;
    }

    public int getHorasJugadas() {
        return horasJugadas;
    }

    public int getDuracionJuego() { return duracionJuego; }

    public double getCalificacion() {
        return calificacion;
    }

    public boolean isEsFavorito() {
        return esFavorito;
    }

    public EstadoJuego getEstado() {
        return estado;
    }

    //setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPortadaUrl(String portadaUrl) {
        this.portadaUrl = portadaUrl;
    }

    public void setHorasJugadas(int horasJugadas) {
        this.horasJugadas = horasJugadas;
    }

    public void setDuracionJuego(int duracionJuego) { this.duracionJuego = duracionJuego; }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public void setEsFavorito(boolean esFavorito) {
        this.esFavorito = esFavorito;
    }

    public void setEstado(EstadoJuego estado) {
        this.estado = estado;
    }
}
