package com.spacehunter.core;

public abstract class EntidadVideojuego {
    private String nombre;
    private int x, y, ancho, alto;
    private int energia;
    private String estadoActual;
    private String assetVisual;

    public EntidadVideojuego(String nombre, int x, int y, int ancho, int alto, int energia, String assetVisual) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.energia = energia;
        this.estadoActual = "ACTIVO";
        this.assetVisual = assetVisual;
    }

    public abstract void actualizar(int jugadorX, int jugadorY);

    public boolean verificarColision(EntidadVideojuego otra) {
        return this.x < otra.getX() + otra.getAncho() &&
               this.x + this.ancho > otra.getX() &&
               this.y < otra.getY() + otra.getAlto() &&
               this.y + this.alto > otra.getY();
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    public int getEnergia() { return energia; }
    public void setEnergia(int energia) { this.energia = energia; }
    public String getEstadoActual() { return estadoActual; }
    public void setEstadoActual(String estadoActual) { this.estadoActual = estadoActual; }
}