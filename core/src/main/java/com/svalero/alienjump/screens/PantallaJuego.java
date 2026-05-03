package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.powerups.Powerup;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorCamara;
import com.svalero.alienjump.managers.GestorHUD;
import com.svalero.alienjump.managers.GestorNivel;
import com.svalero.alienjump.managers.GestorSprites;

public class PantallaJuego implements Screen {

    private final AlienJump juego;
    private final int numeroNivel;
    private final int puntuacionInicial;
    private final int vidasIniciales;

    private GestorSprites gestorSprites;
    private GestorNivel gestorNivel;
    private GestorCamara gestorCamara;
    private GestorHUD gestorHUD;

    // Empieza desde cero con 0 puntos y 3 vidas
    public PantallaJuego(AlienJump juego, int numeroNivel) {
        this(juego, numeroNivel, 0, 3);
    }

    // Al pasar de nivel conserva la puntuación y vidas del nivel anterior
    public PantallaJuego(AlienJump juego, int numeroNivel, int puntuacion, int vidas) {
        this.juego = juego;
        this.numeroNivel = numeroNivel;
        this.puntuacionInicial = puntuacion;
        this.vidasIniciales = vidas;
    }

    @Override
    public void show() {
        if (gestorSprites == null) {
            gestorSprites = new GestorSprites(juego);
            gestorNivel = new GestorNivel(gestorSprites, numeroNivel);
            gestorNivel.cargarNivel();
            gestorCamara = new GestorCamara(gestorSprites, gestorNivel);
            gestorNivel.setGestorCamara(gestorCamara);
            gestorSprites.setGestorNivel(gestorNivel);
            gestorHUD = new GestorHUD(gestorNivel.batch, juego, numeroNivel);

            // Aplico la puntuación y vidas que venían del nivel anterior
            gestorSprites.jugador.puntuacion = puntuacionInicial;
            gestorSprites.jugador.vidas = vidasIniciales;

            // Cada nivel tiene su propia música
            String musica;
            switch (numeroNivel) {
                case 1: musica = GestorAudio.MUSICA_NIVEL1; break;
                case 2: musica = GestorAudio.MUSICA_NIVEL2; break;
                case 3: musica = GestorAudio.MUSICA_NIVEL3; break;
                default: musica = GestorAudio.MUSICA_NIVEL4; break;
            }
            GestorAudio.reproducirMusica(musica);
        } else {
            // Si volvemos de la pausa solo restauro el input processor
            Gdx.input.setInputProcessor(gestorSprites);
        }
    }

    @Override
    public void render(float dt) {
        // Color de fondo base (se ve si el nivel no tiene imagen de fondo definida en el TMX)
        Gdx.gl.glClearColor(0.4f, 0.7f, 1f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // 1. Imagen de fondo del nivel
        gestorNivel.renderFondo();

        // 2. Cámara y tiles del mapa
        gestorCamara.actualizarCamara();

        // 3. Lógica del juego (movimiento, colisiones, powerups)
        gestorSprites.actualizar(dt);

        // 4. Dibujo los personajes: enemigos, powerups y jugador
        gestorNivel.batch.begin();
        gestorSprites.renderEnemigos(gestorNivel.batch);
        for (Powerup p : gestorSprites.powerups) p.render(gestorNivel.batch);
        gestorSprites.jugador.render(gestorNivel.batch);
        gestorNivel.batch.end();

        // 5. HUD encima de to-do lo demás
        gestorHUD.actualizar(gestorSprites.jugador);
        gestorHUD.render();

        // 6. ESC abre el menú de pausa
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            juego.setScreen(new PantallaPausa(juego, this));
        }
    }

    @Override
    public void resize(int w, int h) {
        if (gestorHUD   != null) gestorHUD.resize(w, h);
        if (gestorNivel != null) gestorNivel.resizeFondo(w, h);
    }

    @Override public void pause()  { }
    @Override public void resume() { }
    @Override public void hide()   { }

    @Override
    public void dispose() {
        if (gestorNivel != null) gestorNivel.dispose();
        if (gestorHUD != null) gestorHUD.dispose();
    }
}
