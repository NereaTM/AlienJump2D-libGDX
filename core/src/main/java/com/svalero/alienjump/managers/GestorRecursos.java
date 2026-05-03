package com.svalero.alienjump.managers;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.svalero.alienjump.util.Constantes;

public class GestorRecursos {

    public static final AssetManager assets = new AssetManager();

    private static final String[] FRAMES_JUGADOR = {
        "walk_a", "walk_b", "idle", "jump", "hit"
    };

    // Encola la carga de todos los recursos del juego
    public static void cargarTodo() {
        GestorAudio.init(assets);
        cargarJugador(Constantes.JUGADOR_PLAYER1, "green");
        cargarJugador(Constantes.JUGADOR_PLAYER2, "purple");
        cargarJugador(Constantes.JUGADOR_PLAYER3, "yellow");
        cargarEnemigos();
        cargarPowerups();
        GestorAudio.cargarTodo();
    }

    // Encola los PNGs de todos los frames de un jugador concreto
    private static void cargarJugador(String carpeta, String color) {
        for (String frame : FRAMES_JUGADOR) {
            String ruta = carpeta + "character_" + color + "_" + frame + ".png";
            assets.load(ruta, Texture.class);
        }
    }

    // Encola los PNGs de los tres tipos de enemigos
    private static void cargarEnemigos() {
        assets.load(Constantes.DIR_BEE + "bee_a.png", Texture.class);
        assets.load(Constantes.DIR_BEE + "bee_b.png", Texture.class);
        assets.load(Constantes.DIR_BEE + "bee_rest.png", Texture.class);

        assets.load(Constantes.DIR_SLIME + "slime_normal_walk_a.png", Texture.class);
        assets.load(Constantes.DIR_SLIME + "slime_normal_walk_b.png", Texture.class);
        assets.load(Constantes.DIR_SLIME + "slime_normal_rest.png", Texture.class);
        assets.load(Constantes.DIR_SLIME + "slime_normal_flat.png", Texture.class);

        assets.load(Constantes.DIR_SNAIL + "snail_walk_a.png", Texture.class);
        assets.load(Constantes.DIR_SNAIL + "snail_walk_b.png", Texture.class);
        assets.load(Constantes.DIR_SNAIL + "snail_rest.png", Texture.class);
        assets.load(Constantes.DIR_SNAIL + "snail_shell.png", Texture.class);
    }

    // Encola las imágenes de los tres powerups
    private static void cargarPowerups() {
        assets.load(Constantes.POWERUP_VIDA_IMG, Texture.class);
        assets.load(Constantes.POWERUP_INV_IMG, Texture.class);
        assets.load(Constantes.POWERUP_SALTO_IMG, Texture.class);
    }

    // Avanza la carga en segundo plano; devuelve true cuando ha terminado to-do
    public static boolean actualizar() {
        return assets.update();
    }

    // Devuelve un frame del jugador a partir de su carpeta, color y nombre de frame
    public static TextureRegion getRegionJugador(String carpeta, String color, String frame) {
        String ruta = carpeta + "character_" + color + "_" + frame + ".png";
        return new TextureRegion(assets.get(ruta, Texture.class));
    }

    // Devuelve un TextureRegion a partir de la ruta completa del PNG
    public static TextureRegion getTextura(String ruta) {
        return new TextureRegion(assets.get(ruta, Texture.class));
    }
}
