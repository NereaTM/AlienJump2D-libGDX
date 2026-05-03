package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorAudio;

public class PantallaMenuPrincipal implements Screen {

    private final AlienJump juego;
    private Stage stage;

    public PantallaMenuPrincipal(AlienJump juego) {
        this.juego = juego;
    }

    @Override
    public void show() {
        GestorAudio.reproducirMusica(GestorAudio.MUSICA_MENU);
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("ALIEN JUMP", juego.getSkin());
        titulo.setFontScale(3f);
        titulo.setColor(Color.CYAN);

        TextButton btnJugar = new TextButton("JUGAR", juego.getSkin());
        btnJugar.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaSeleccionPersonaje(juego));
            }
        });

        TextButton btnRanking = new TextButton("RANKING", juego.getSkin());
        btnRanking.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaRanking(juego));
            }
        });

        TextButton btnInstrucciones = new TextButton("INSTRUCCIONES", juego.getSkin());
        btnInstrucciones.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaInstrucciones(juego));
            }
        });

        TextButton btnOpciones = new TextButton("OPCIONES", juego.getSkin());
        btnOpciones.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaOpciones(juego));
            }
        });

        TextButton btnSalir = new TextButton("SALIR", juego.getSkin());
        btnSalir.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                Gdx.app.exit();
            }
        });

        tabla.row().height(80);
        tabla.add(titulo).center().padBottom(40f);
        tabla.row().height(50);
        tabla.add(btnJugar).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnRanking).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnInstrucciones).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnOpciones).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnSalir).center().width(300).padBottom(10f);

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
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }
    @Override public void dispose() { stage.dispose(); }
}
