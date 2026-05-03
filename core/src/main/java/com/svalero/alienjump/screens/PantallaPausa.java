package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorConfiguracion;

public class PantallaPausa implements Screen {

    private final AlienJump juego;
    private final PantallaJuego pantallaJuego;
    private Stage stage;

    public PantallaPausa(AlienJump juego, PantallaJuego pantallaJuego) {
        this.juego = juego;
        this.pantallaJuego = pantallaJuego;
    }

    @Override
    public void show() {
        GestorAudio.pausarMusica();
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("PAUSA", juego.getSkin());
        titulo.setFontScale(3f);
        titulo.setColor(Color.YELLOW);

        final CheckBox checkMusica = new CheckBox("  Música activada", juego.getSkin());
        checkMusica.setChecked(GestorConfiguracion.isMusicaActivada());
        checkMusica.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int pointer, int button) {
                // Solo guardo la preferencia, no reanudo todavía: la música sigue pausada hasta que el jugador pulse continuar
                GestorConfiguracion.setMusica(checkMusica.isChecked());
            }
        });

        final CheckBox checkSonido = new CheckBox("  Efectos de sonido", juego.getSkin());
        checkSonido.setChecked(GestorConfiguracion.isSonidoActivado());
        checkSonido.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int pointer, int button) {
                GestorConfiguracion.setSonido(checkSonido.isChecked());
            }
        });

        // Vuelvo a la pantalla de juego y reanudo la música si toca
        TextButton btnContinuar = new TextButton("CONTINUAR", juego.getSkin());
        btnContinuar.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int p, int b) {
                if (GestorConfiguracion.isMusicaActivada()) GestorAudio.reanudarMusica();
                juego.setScreen(pantallaJuego);
            }
        });

        // Descarto la partida actual
        TextButton btnMenu = new TextButton("MENU PRINCIPAL", juego.getSkin());
        btnMenu.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int p, int b) {
                pantallaJuego.dispose();
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });

        TextButton btnSalir = new TextButton("SALIR", juego.getSkin());
        btnSalir.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int p, int b) {
                Gdx.app.exit();
            }
        });

        tabla.row().height(80);
        tabla.add(titulo).center().padBottom(30f);
        tabla.row().height(40);
        tabla.add(checkMusica).center().padBottom(8f);
        tabla.row().height(40);
        tabla.add(checkSonido).center().padBottom(20f);
        tabla.row().height(50);
        tabla.add(btnContinuar).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnMenu).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnSalir).center().width(300).padBottom(10f);

        stage.addActor(tabla);
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float dt) {
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glClearColor(0f, 0f, 0f, 0.6f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(dt);
        stage.draw();

        // ESC también cierra la pausa, igual que el botón Continuar
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            if (GestorConfiguracion.isMusicaActivada()) GestorAudio.reanudarMusica();
            juego.setScreen(pantallaJuego);
        }
    }

    @Override public void resize(int w, int h) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }
    @Override public void dispose() { stage.dispose(); }
}
