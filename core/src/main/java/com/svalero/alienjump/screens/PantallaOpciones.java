package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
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

public class PantallaOpciones implements Screen {

    private final AlienJump juego;
    private Stage stage;

    public PantallaOpciones(AlienJump juego) {
        this.juego = juego;
    }

    @Override
    public void show() {
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("OPCIONES", juego.getSkin());
        titulo.setFontScale(2.5f);
        titulo.setColor(Color.YELLOW);

        // El checkbox arranca marcado o desmarcado según lo que haya guardado en preferencias
        final CheckBox checkMusica = new CheckBox(" Música activada", juego.getSkin());
        checkMusica.setChecked(GestorConfiguracion.isMusicaActivada());
        checkMusica.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int pointer, int button) {
                boolean activada = checkMusica.isChecked();
                GestorConfiguracion.setMusica(activada);
                if (activada) GestorAudio.reanudarMusica();
                else GestorAudio.pararMusica();
            }
        });

        final CheckBox checkSonido = new CheckBox(" Efectos de sonido", juego.getSkin());
        checkSonido.setChecked(GestorConfiguracion.isSonidoActivado());
        checkSonido.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int pointer, int button) {
                GestorConfiguracion.setSonido(checkSonido.isChecked());
            }
        });

        TextButton btnVolver = new TextButton("VOLVER AL MENU", juego.getSkin());
        btnVolver.addListener(new ClickListener() {
            @Override
            public void touchUp(InputEvent e, float x, float y, int pointer, int button) {
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });

        tabla.row().height(70);
        tabla.add(titulo).center().padBottom(40f);
        tabla.row().height(40);
        tabla.add(checkMusica).center().padBottom(15f);
        tabla.row().height(40);
        tabla.add(checkSonido).center().padBottom(40f);
        tabla.row().height(50);
        tabla.add(btnVolver).center().width(300);

        stage.addActor(tabla);
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float dt) {
        Gdx.gl.glClearColor(0.05f, 0.05f, 0.1f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(dt);
        stage.draw();
    }

    @Override public void resize(int w, int h) { }
    @Override public void pause()  { }
    @Override public void resume() { }
    @Override public void hide()   { }
    @Override public void dispose() { stage.dispose(); }
}
