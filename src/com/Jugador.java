package com.spacehunter.core;

public class Jugador extends EntidadVideojuego {
    
    public Jugador(int x, int y) {
        super("Interceptor Alpha", x, y, 2, 2, 100, "sprite_player.png");
    }

    @Override
    public void actualizar(int jugadorX, int jugadorY) {
        // La lógica del jugador se maneja por inputs directos, mantiene su flujo constante.
    }

    public void recibirDanio(int cantidad) {
        int nuevaEnergia = Math.max(0, getEnergia() - cantidad);
        setEnergia(nuevaEnergia);
        if (nuevaEnergia == 0) {
            setEstadoActual("DESTRUIDO");
        }
    }
}