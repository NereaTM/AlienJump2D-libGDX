package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorRanking;
import java.util.List;

public class PantallaRanking implements Screen {

    private final AlienJump juego;
    private Stage stage;

    public PantallaRanking(AlienJump juego) {
        this.juego = juego;
    }

    @Override
    public void show() {
        stage = new Stage();

        Table raiz = new Table();
        raiz.setFillParent(true);
        raiz.pad(20f);

        Label titulo = new Label("TOP 10 PUNTUACIONES", juego.getSkin());
        titulo.setFontScale(1.8f);
        titulo.setColor(Color.GOLD);
        raiz.add(titulo).center().padBottom(16f);
        raiz.row();

        Table tablaEntradas = new Table(juego.getSkin());
        tablaEntradas.pad(10f);

        Label cabNombre = new Label("JUGADOR", juego.getSkin());
        cabNombre.setColor(Color.CYAN);
        Label cabPuntos = new Label("PUNTOS", juego.getSkin());
        cabPuntos.setColor(Color.CYAN);
        tablaEntradas.add(cabNombre).width(260).left().padBottom(8f);
        tablaEntradas.add(cabPuntos).width(130).right().padBottom(8f);
        tablaEntradas.row();

        List<GestorRanking.Entrada> entradas = GestorRanking.getEntradas();

        if (entradas.isEmpty()) {
            Label sinDatos = new Label("Aun no hay puntuaciones guardadas.", juego.getSkin());
            sinDatos.setColor(Color.LIGHT_GRAY);
            tablaEntradas.add(sinDatos).colspan(2).center().padTop(16f).padBottom(16f);
            tablaEntradas.row();
        } else {
            // El top 3 va en colores especiales: oro, gris y naranja.
            Color[] colores = { Color.GOLD, Color.LIGHT_GRAY, Color.ORANGE };
            for (int i = 0; i < entradas.size(); i++) {
                GestorRanking.Entrada e = entradas.get(i);
                Color color = (i < 3) ? colores[i] : Color.WHITE;
                Label lblPos = new Label((i + 1) + ". " + e.nombre, juego.getSkin());
                Label lblPuntos = new Label(String.valueOf(e.puntuacion), juego.getSkin());
                lblPos.setColor(color);
                lblPuntos.setColor(color);
                tablaEntradas.add(lblPos).width(260).left().padBottom(5f);
                tablaEntradas.add(lblPuntos).width(130).right().padBottom(5f);
                tablaEntradas.row();
            }
        }

        // ScrollPane sin skin para que no aparezca fondo gris
        ScrollPane scroll = new ScrollPane(tablaEntradas);
        scroll.setScrollingDisabled(true, false);
        scroll.setFadeScrollBars(true);
        raiz.add(scroll).expand().fill().padBottom(16f);
        raiz.row();

        TextButton btnVolver = new TextButton("VOLVER", juego.getSkin());
        btnVolver.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });
        raiz.add(btnVolver).center().width(220).padBottom(10f);

        stage.addActor(raiz);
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
