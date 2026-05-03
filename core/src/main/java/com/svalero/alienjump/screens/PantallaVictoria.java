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
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorRanking;

public class PantallaVictoria implements Screen {

    private final AlienJump juego;
    private final int puntuacion;
    private Stage stage;

    public PantallaVictoria(AlienJump juego, int puntuacion) {
        this.juego = juego;
        this.puntuacion = puntuacion;
    }

    @Override
    public void show() {
        GestorAudio.reproducirMusica(GestorAudio.MUSICA_VICTORIA);
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("¡HAS GANADO!", juego.getSkin());
        titulo.setFontScale(3f);
        titulo.setColor(Color.GOLD);

        Label lblPuntos = new Label("Puntuacion final: " + puntuacion, juego.getSkin());
        lblPuntos.setFontScale(1.5f);
        lblPuntos.setColor(Color.WHITE);

        tabla.row().height(80);
        tabla.add(titulo).center().padBottom(20f);
        tabla.row().height(40);
        tabla.add(lblPuntos).center().padBottom(20f);
        tabla.row();

        // Bloque de ranking: solo aparece si la puntuación es suficientemente buena
        if (GestorRanking.esTopTen(puntuacion)) {
            Label lblTopTen = new Label("¡Entras en el TOP 10!", juego.getSkin());
            lblTopTen.setColor(Color.GOLD);
            tabla.add(lblTopTen).center().padBottom(10f);
            tabla.row();

            Label lblNombre = new Label("Introduce tu nombre:", juego.getSkin());
            tabla.add(lblNombre).center().padBottom(6f);
            tabla.row();

            final TextField campoNombre = new TextField("", juego.getSkin());
            campoNombre.setMaxLength(12);
            campoNombre.setMessageText("Tu nombre...");
            tabla.add(campoNombre).center().width(300).padBottom(16f);
            tabla.row();

            TextButton btnGuardar = new TextButton("GUARDAR PUNTUACION", juego.getSkin());
            btnGuardar.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent e, float x, float y) {
                    GestorRanking.guardar(campoNombre.getText(), puntuacion);
                    dispose();
                    juego.setScreen(new PantallaRanking(juego));
                }
            });
            tabla.add(btnGuardar).center().width(300).padBottom(20f);
            tabla.row();
        }

        TextButton btnRanking = new TextButton("VER RANKING", juego.getSkin());
        btnRanking.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaRanking(juego));
            }
        });

        TextButton btnMenu = new TextButton("MENU PRINCIPAL", juego.getSkin());
        btnMenu.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });

        tabla.row().height(50);
        tabla.add(btnRanking).center().width(300).padBottom(10f);
        tabla.row().height(50);
        tabla.add(btnMenu).center().width(300);

        stage.addActor(tabla);
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float dt) {
        Gdx.gl.glClearColor(0.05f, 0.05f, 0.15f, 1f);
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
