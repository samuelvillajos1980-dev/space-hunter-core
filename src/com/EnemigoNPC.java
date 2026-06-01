package com.spacehunter.core;

public class EnemigoNPC extends EntidadVideojuego {
    // Parámetros de control táctico para evitar "magic numbers"
    private static final int UMBRAL_ATAQUE = 3;
    private static final int UMBRAL_PERSEGUIR = 8;

    public EnemigoNPC(String nombre, int x, int y) {
        super(nombre, x, y, 2, 2, 30, "sprite_enemy.png");
        setEstadoActual("PATRULLAR");
    }

    // =========================================================================
    // LÓGICA AVANZADA 2: COMPORTAMIENTO BÁSICO NPC ENTI_ENEMIGO
    // =========================================================================
    @Override
    public void actualizar(int jugadorX, int jugadorY) {
        // Cálculo matemático de la Distancia de Manhattan en cuadrícula 2D
        int distancia = Math.abs(this.getX() - jugadorX) + Math.abs(this.getY() - jugadorY);

        if (distancia <= UMBRAL_ATAQUE) {
            // ESTADO: ATACAR -> Demasiado cerca, avanza rápido en línea recta
            setEstadoActual("ATACAR");
            this.setX(this.getX() - 2); 
            
        } else if (distancia <= UMBRAL_PERSEGUIR) {
            // ESTADO: PERSEGUIR -> Rango de detección activa, acorta distancias cartesianas
            setEstadoActual("PERSEGUIR");
            if (this.getX() > jugadorX) this.setX(this.getX() - 1);
            if (this.getY() < jugadorY) this.setY(this.getY() + 1);
            if (this.getY() > jugadorY) this.setY(this.getY() - 1);
            
        } else {
            // ESTADO: PATRULLAR -> Objetivo lejano, oscila verticalmente de forma aleatoria
            setEstadoActual("PATRULLAR");
            this.setY(this.getY() + (Math.random() > 0.5 ? 1 : -1));
        }
    }
}