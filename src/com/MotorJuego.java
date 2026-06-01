package com.spacehunter.core;

import java.util.ArrayList;
import java.util.List;

public class MotorJuego {
    // Control de Estado Mínimo Obligatorio
    public enum EstadoMotor { MENU, JUGANDO, PAUSA, GAME_OVER }
    
    private EstadoMotor estadoActual;
    private List<EntidadVideojuego> entidades;
    private Jugador jugador;
    private int puntuacion;

    public MotorJuego() {
        this.estadoActual = EstadoMotor.MENU;
        this.entidades = new ArrayList<>();
        this.puntuacion = 0;
        System.out.println("[MOTOR] Sistema inicializado en estado: MENU");
    }

    // Funcionalidad Mínima: Control de Estados (Iniciar)
    public void iniciarPartida() {
        if (this.estadoActual == EstadoMotor.JUGANDO) return;
        
        this.estadoActual = EstadoMotor.JUGANDO;
        this.entidades.clear();
        this.puntuacion = 0;
        
        this.jugador = new Jugador(2, 5);
        this.entidades.add(jugador);
        
        System.out.println("[MOTOR] Estado cambiado a -> JUGANDO. ¡Partida iniciada!");
        
        // Funcionalidad Mínima: Gestión de Entidades (Añadir)
        generarEnemigo("Infiltrador-Alpha", 12, 5);
        generarEnemigo("Crucero-Interceptador", 16, 7);
    }

    // Funcionalidad Mínima: Control de Estados (Pausar/Reanudar)
    public void pausarReanudar() {
        if (estadoActual == EstadoMotor.JUGANDO) {
            estadoActual = EstadoMotor.PAUSA;
            System.out.println("[MOTOR] Estado cambiado a -> PAUSA. Ciclo suspendido.");
        } else if (estadoActual == EstadoMotor.PAUSA) {
            estadoActual = EstadoMotor.JUGANDO;
            System.out.println("[MOTOR] Estado cambiado a -> JUGANDO. Ciclo reanudado.");
        }
    }

    // Funcionalidad Mínima: Gestión de Entidades Básica (Añadir en caliente)
    public void generarEnemigo(String nombre, int x, int y) {
        EnemigoNPC nuevoEnemigo = new EnemigoNPC(nombre, x, y);
        this.entidades.add(nuevoEnemigo);
        System.out.println(String.format("[ENTIDAD] + Spawneado nuevo enemigo: %s en posición (%d,%d)", nombre, x, y));
    }

    // Funcionalidad Mínima: Simulación de Inputs Táctiles
    public void desplazarEntidad(String direccion) {
        if (estadoActual != EstadoMotor.JUGANDO) {
            System.out.println("[INPUT DENEGADO] El motor no procesa movimientos fuera del estado JUGANDO.");
            return;
        }

        switch (direccion.toUpperCase()) {
            case "ARRIBA"    -> jugador.setY(jugador.getY() - 1);
            case "ABAJO"     -> jugador.setY(jugador.getY() + 1);
            case "IZQUIERDA" -> jugador.setX(jugador.getX() - 1);
            case "DERECHA"   -> jugador.setX(jugador.getX() + 2); // Avance rápido
            default -> System.out.println("[INPUT] Comando táctil no válido.");
        }
        System.out.println(String.format("[INPUT TÁCTIL] Mover Nave -> %s | Nueva posición del jugador: (%d,%d)", 
            direccion, jugador.getX(), jugador.getY()));
    }

    // Funcionalidad Mínima: Simulación del Bucle (Game Loop)
    public void actualizar() {
        if (estadoActual == EstadoMotor.PAUSA) {
            System.out.println("[GAME LOOP] Frame ignorado: El motor se encuentra en PAUSA.");
            return;
        }
        if (estadoActual == EstadoMotor.GAME_OVER) {
            System.out.println("[GAME LOOP] Bucle terminado: Pantalla de GAME OVER.");
            return;
        }
        if (estadoActual != EstadoMotor.JUGANDO) return;

        System.out.println("\n-------------------- INICIO DEL FRAME --------------------");
        List<EntidadVideojuego> entidadesAEliminar = new ArrayList<>();

        // 1. Recorrer entidades y aplicar actualización de comportamiento (Lógica Avanzada 2 dentro de actualizar)
        for (EntidadVideojuego entidad : entidades) {
            if (entidad != jugador) {
                entidad.actualizar(jugador.getX(), jugador.getY());
                System.out.println(String.format("[LOOP-NPC] %s en posición (%d,%d). Comportamiento IA: %s", 
                    entidad.getNombre(), entidad.getX(), entidad.getY(), entidad.getEstadoActual()));
            }
        }

        // 2. Procesar detector matemático de colisiones (Lógica Avanzada 1 dentro de actualizar)
        for (EntidadVideojuego entidad : entidades) {
            if (entidad != jugador && jugador.verificarColision(entidad)) {
                System.out.println(String.format("[COLISIÓN FÍSICA] ¡ALERTA! Impacto directo con %s", entidad.getNombre()));
                
                // Consecuencias del detector de colisiones
                jugador.recibirDanio(25);
                entidad.setEstadoActual("DESTRUIDO");
                entidadesAEliminar.add(entidad); // Marcar para la Funcionalidad Mínima de Eliminación
                puntuacion += 10;
            }
        }

        // Funcionalidad Mínima: Gestión de Entidades (Eliminar del contenedor)
        if (!entidadesAEliminar.isEmpty()) {
            for (EntidadVideojuego ent : entidadesAEliminar) {
                System.out.println(String.format("[ENTIDAD] - Eliminando %s del mapa por destrucción física.", ent.getNombre()));
            }
            entidades.removeAll(entidadesAEliminar);
        }

        // 3. Evaluar corte estructural para forzar u obtener el Game Over de forma orgánica
        if ("DESTRUIDO".equals(jugador.getEstadoActual())) {
            this.estadoActual = EstadoMotor.GAME_OVER;
            System.out.println("[GAME OVER] Tu nave estalló en pedazos. Puntuación Final: " + puntuacion);
        } else {
            System.out.println(String.format("[ESTADÍSTICAS FRAME] HP Jugador: %d | Score: %d | Coord: (%d,%d)", 
                jugador.getEnergia(), puntuacion, jugador.getX(), jugador.getY()));
        }
        System.out.println("-------------------- FIN DEL FRAME --------------------\n");
    }

    // Funcionalidad Mínima: Forzar un Game Over manual
    public void forzarGameOver() {
        this.estadoActual = EstadoMotor.GAME_OVER;
        System.out.println("[MOTOR] Forzando el fin del juego... Estado cambiado a GAME_OVER.");
    }

    public EstadoMotor getEstadoActual() { return estadoActual; }
}