package com.svalero.alienjump.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.svalero.alienjump.util.Constantes;


public class GestorConfiguracion {
    // guardo la conf. del juego de forma persistente y las opciones se mantienen aunque se cierre el juego
    private static Preferences prefs = Gdx.app.getPreferences(Constantes.NOMBRE_APP);

    // Rellena los valores por defecto la primera vez que se abre el juego
    public static void inicializar() {
        if (!prefs.contains("sonido"))
            prefs.putBoolean("sonido", true);
        if (!prefs.contains("musica"))
            prefs.putBoolean("musica", true);
        if (!prefs.contains("dificultad"))
            prefs.putString("dificultad", "normal");
        if (!prefs.contains("personaje"))
            prefs.putInteger("personaje", 1);
        prefs.flush();
    }

    public static boolean isSonidoActivado() {
        return prefs.getBoolean("sonido", true);
    }

    public static void setSonido(boolean activado) {
        prefs.putBoolean("sonido", activado);
        prefs.flush();
    }

    public static boolean isMusicaActivada() {
        return prefs.getBoolean("musica", true);
    }

    public static void setMusica(boolean activado) {
        prefs.putBoolean("musica", activado);
        prefs.flush();
    }

    public static String getDificultad() {
        return prefs.getString("dificultad", "normal");
    }

    public static void setDificultad(String dificultad) {
        prefs.putString("dificultad", dificultad);
        prefs.flush();
    }

    public static int getPersonaje() {
        return prefs.getInteger("personaje", 1);
    }

    public static void setPersonaje(int numero) {
        prefs.putInteger("personaje", numero);
        prefs.flush();
    }

    // Verde (1)
    // Morado (2)
    // Amarillo (3)
    public static String getCarpetaPersonaje() {
        switch (getPersonaje()) {
            case 2: return Constantes.JUGADOR_PLAYER2;
            case 3: return Constantes.JUGADOR_PLAYER3;
            default: return Constantes.JUGADOR_PLAYER1;
        }
    }

    // Skin del personaje
    // Verde (1)
    // Morado (2)
    // Amarillo (3)
    public static String getColorPersonaje() {
        switch (getPersonaje()) {
            case 2: return "purple";
            case 3: return "yellow";
            default: return "green";
        }
    }

    // Velocidad horizontal de cada personaje:
    // Verde (1): 120 px/s — equilibrado
    // Morado (2): 90 px/s — más lento
    // Amarillo (3): 160 px/s — más rápido
    public static float getVelocidadJugador() {
        switch (getPersonaje()) {
            case 2: return 90f;
            case 3: return 160f;
            default: return 120f;
        }
    }

    // Velocidad de salto de cada personaje:
    // Verde (1): 400 px/s — salto normal
    // Morado (2): 520 px/s — salta más alto
    // Amarillo (3): 350 px/s — salta menos
    public static float getVelocidadSalto() {
        switch (getPersonaje()) {
            case 2: return 520f;
            case 3: return 350f;
            default: return 400f;
        }
    }
}
