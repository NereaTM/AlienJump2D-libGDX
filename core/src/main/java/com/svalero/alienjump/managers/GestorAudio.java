package com.svalero.alienjump.managers;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;


public class GestorAudio {

    // música de fondo del nivel
    public static final String MUSICA_MENU = "musica/ChillMenu.ogg";
    public static final String MUSICA_NIVEL1 = "musica/lvl1PitcherPerfectTheme.ogg";
    public static final String MUSICA_NIVEL2 = "musica/lvl2SeeingDouble.ogg";
    public static final String MUSICA_NIVEL3 = "musica/lvl3KleptoLindaMountainA.ogg";
    public static final String MUSICA_NIVEL4 = "musica/lvl4the_wall_loopable.ogg";
    public static final String MUSICA_VICTORIA = "musica/VictoryLap.ogg";
    public static final String MUSICA_GAMEOVER = "musica/LostTypeCastTheme.ogg";

    // efectos de sonido
    public static final String SFX_SALTO = "sonidos/sfx_jump.ogg";
    public static final String SFX_MONEDA = "sonidos/sfx_coin.ogg";
    public static final String SFX_DAÑO = "sonidos/sfx_hurt.ogg";
    public static final String SFX_ENEMIGO = "sonidos/sfx_disappear.ogg";

    // Efectos de sonido de los powerups
    public static final String SFX_POWERUP_VIDA = "sonidos/sfx_gem.ogg";
    public static final String SFX_POWERUP_INV = "sonidos/sfx_magic.ogg";
    public static final String SFX_POWERUP_SALTO = "sonidos/sfx_jump-high.ogg";

    private static AssetManager assets;
    private static Music musicaActual;

    // Hay que llamar a esto una vez al inicio pasándole el AssetManager de GestorRecursos
    public static void init(AssetManager assetManager) {
        assets = assetManager;
    }

    // Encola to-do para que se carguen en segundo plano
    public static void cargarTodo() {
        assets.load(MUSICA_MENU, Music.class);
        assets.load(MUSICA_NIVEL1, Music.class);
        assets.load(MUSICA_NIVEL2, Music.class);
        assets.load(MUSICA_NIVEL3, Music.class);
        assets.load(MUSICA_NIVEL4, Music.class);
        assets.load(MUSICA_VICTORIA, Music.class);
        assets.load(MUSICA_GAMEOVER, Music.class);

        assets.load(SFX_SALTO, Sound.class);
        assets.load(SFX_MONEDA, Sound.class);
        assets.load(SFX_DAÑO, Sound.class);
        assets.load(SFX_ENEMIGO, Sound.class);

        assets.load(SFX_POWERUP_VIDA, Sound.class);
        assets.load(SFX_POWERUP_INV, Sound.class);
        assets.load(SFX_POWERUP_SALTO, Sound.class);
    }

    // Para la música actual y no hace nada si la música está desactivada en opciones.
    public static void reproducirMusica(String ruta) {
        pararMusica();
        if (!GestorConfiguracion.isMusicaActivada()) return;

        musicaActual = assets.get(ruta, Music.class);
        musicaActual.setLooping(true);
        musicaActual.setVolume(0.5f);
        musicaActual.play();
    }

    // Para la música sin liberar el recurso de memoria
    public static void pararMusica() {
        if (musicaActual != null && musicaActual.isPlaying()) {
            musicaActual.stop();
        }
        musicaActual = null;
    }

    // Pausa la música, útil cuando se abre el menú de pausa
    public static void pausarMusica() {
        if (musicaActual != null && musicaActual.isPlaying()) {
            musicaActual.pause();
        }
    }

    // Reanuda la música después de una pausa
    public static void reanudarMusica() {
        if (!GestorConfiguracion.isMusicaActivada()) return;
        if (musicaActual != null && !musicaActual.isPlaying()) {
            musicaActual.play();
        }
    }

    // Reproduce un efecto de sonido puntual y no hace nada si el sonido está desactivado en opciones.
    public static void reproducirSFX(String ruta) {
        if (!GestorConfiguracion.isSonidoActivado()) return;
        assets.get(ruta, Sound.class).play(0.8f);
    }
}
