package com.spacehunter;

import com.spacehunter.core.MotorJuego;

public class Main {
    public static void main(String[] args) {
        System.out.println("======================================================");
        System.out.println("      SIMULADOR GRÁFICO TEXTUAL - SPACE HUNTER       ");
        System.out.println("======================================================\n");

        MotorJuego motor = new MotorJuego();

        // [Paso 1] Iniciar Partida y ejecutar frame inicial
        motor.iniciarPartida();
        motor.actualizar();

        // [Paso 2] Mover al jugador usando los comandos de simulación táctil
        motor.desplazarEntidad("DERECHA");
        motor.desplazarEntidad("ABAJO");
        motor.actualizar(); // La IA cambiará a PERSEGUIR al notar el movimiento

        // [Paso 3] Probar el control de estado de PAUSA
        motor.pausarReanudar();
        motor.desplazarEntidad("ARRIBA"); // Entrada bloqueada por estar pausado
        motor.actualizar();              // Frame ignorado por la pausa
        motor.pausarReanudar();          // Quitar pausa

        // [Paso 4] Inserción de entidad en caliente y detonación de colisiones
        System.out.println("\n[SISTEMA DE EVENTOS] Alerta: Un asteroide interceptor aparece en tu ruta.");
        motor.generarEnemigo("Nave-Kamikaze-X", 4, 6); // Spawnea encima del jugador
        motor.actualizar(); // Calcula movimiento, se detecta colisión, se baja vida y se destruye el NPC

        // [Paso 5] Forzar estado de fin de juego (Game Over) mediante daño acumulado
        System.out.println("\n[SISTEMA DE EVENTOS] Recibiendo fuego pesado de cruceros estelares...");
        motor.desplazarEntidad("DERECHA");
        motor.desplazarEntidad("DERECHA"); // Forzar acercamiento total al enemigo restante
        motor.actualizar(); // Detonará los impactos restantes vaciando la barra de vida y cerrando el juego
    }
}