package com.ludustracker.LudusTracker.model;

public enum Plataforma {
    PC("PC / Steam"),
    PS5("PlayStation 5"),
    XBOX("Xbox Series"),
    SWITCH("Nintendo Switch"),
    MOBILE("Mobile"),
    RETRO("Retro / Emulador");

    private final String etiqueta;

    Plataforma(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}