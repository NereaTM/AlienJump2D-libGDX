package com.svalero.alienjump.util;

public class Constantes {

    public static final String NOMBRE_APP = "AlienJump";

    // Resolución de la ventana
    public static final int ANCHO_PANTALLA = 1024;
    public static final int ALTO_PANTALLA = 768;

    // Tamaño de cada tile del mapa (64x64 px)
    public static final int ANCHO_TILE = 64;
    public static final int ALTO_TILE = 64;

    // Tiles visibles horizontalmente en la cámara
    public static final int TILES_CAMARA = 16;

    // Física del jugador
    public static final float VELOCIDAD_SALTO = 400f;
    public static final float GRAVEDAD  = 400f;

    // Hitbox del jugador
    public static final int ANCHO_JUGADOR = 48;
    public static final int ALTO_JUGADOR = 48;
    public static final int OFFSET_X_JUGADOR = 8;
    public static final int SUPERFICIE_TILE = 60;

    // Enemigos
    public static final float VELOCIDAD_ENEMIGO = 40f;
    public static final int ANCHO_ENEMIGO = 64;
    public static final int ALTO_ENEMIGO = 64;

    // Rutas de los sprites de cada personaje jugable
    public static final String JUGADOR_PLAYER1 = "personajes/jugador/player1/";
    public static final String JUGADOR_PLAYER2 = "personajes/jugador/player2/";
    public static final String JUGADOR_PLAYER3 = "personajes/jugador/player3/";

    // Rutas de los sprites de los enemigos
    public static final String DIR_BEE = "personajes/enemigos/bee/";
    public static final String DIR_SLIME = "personajes/enemigos/slime/";
    public static final String DIR_SNAIL = "personajes/enemigos/snail/";

    // Imágenes de los powerups
    public static final String POWERUP_VIDA_IMG = "powerups/heart.png";
    public static final String POWERUP_INV_IMG = "powerups/star.png";
    public static final String POWERUP_SALTO_IMG = "powerups/gem_blue.png";

    // Duración en segundos de cada powerup con temporizador
    public static final float POWERUP_INV_DURACION = 5f;
    public static final float POWERUP_SALTO_DURACION = 6f;
    public static final float POWERUP_SALTO_MULT = 1.7f; // multiplicador aplicado a VELOCIDAD_SALTO
}
