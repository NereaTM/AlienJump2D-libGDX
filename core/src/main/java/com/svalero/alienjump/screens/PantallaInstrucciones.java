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

public class PantallaInstrucciones implements Screen {

    private final AlienJump juego;
    private Stage stage;

    public PantallaInstrucciones(AlienJump juego) {
        this.juego = juego;
    }

    @Override
    public void show() {
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("INSTRUCCIONES", juego.getSkin());
        titulo.setFontScale(2f);
        titulo.setColor(Color.CYAN);

        Label lblControles = new Label("CONTROLES", juego.getSkin());
        lblControles.setColor(Color.YELLOW);

        Label controles = new Label(
            "[<] [>] Mover\n" +
                "[ESPACIO] Saltar\n" +
                "[ESC] Pausa",
            juego.getSkin()
        );

        Label lblObjetivo = new Label("OBJETIVO", juego.getSkin());
        lblObjetivo.setColor(Color.YELLOW);

        Label objetivo = new Label(
            "Llega a la meta para pasar al siguiente nivel.\n" +
                "Recoger monedas para ganar puntos.",
            juego.getSkin()
        );

        Label lblEnemigos = new Label("ENEMIGOS", juego.getSkin());
        lblEnemigos.setColor(Color.YELLOW);

        Label enemigos = new Label(
            "Babosa >> Camina por el suelo\n" +
                "Abeja >> Vuela en patron ondulado\n" +
                "Caracol >> Lento, aguanta dos golpes\n" +
                "Saltales encima para eliminarlos.",
            juego.getSkin()
        );

        TextButton btnVolver = new TextButton("VOLVER AL MENU", juego.getSkin());
        btnVolver.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });

        tabla.row();
        tabla.add(titulo).center().padBottom(25f);
        tabla.row();
        tabla.add(lblControles).left().padBottom(5f);
        tabla.row();
        tabla.add(controles).left().padBottom(20f);
        tabla.row();
        tabla.add(lblObjetivo).left().padBottom(5f);
        tabla.row();
        tabla.add(objetivo).left().padBottom(20f);
        tabla.row();
        tabla.add(lblEnemigos).left().padBottom(5f);
        tabla.row();
        tabla.add(enemigos).left().padBottom(25f);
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
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }
    @Override public void dispose() { stage.dispose(); }
}
