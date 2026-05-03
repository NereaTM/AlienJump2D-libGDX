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
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorRanking;

public class PantallaGameOver implements Screen {

    private final AlienJump juego;
    private final int puntuacion;
    private Stage stage;

    public PantallaGameOver(AlienJump juego, int puntuacion) {
        this.juego = juego;
        this.puntuacion = puntuacion;
    }

    @Override
    public void show() {
        GestorAudio.reproducirMusica(GestorAudio.MUSICA_GAMEOVER);
        stage = new Stage();

        Table contenido = new Table(juego.getSkin());
        contenido.center();
        contenido.pad(20f);

        Label titulo = new Label("GAME OVER", juego.getSkin());
        titulo.setFontScale(2.5f);
        titulo.setColor(Color.RED);
        contenido.add(titulo).center().padBottom(14f);
        contenido.row();

        Label lblPuntos = new Label("Puntuacion final: " + puntuacion, juego.getSkin());
        lblPuntos.setFontScale(1.3f);
        contenido.add(lblPuntos).center().padBottom(14f);
        contenido.row();

        // Solo muestro el bloque de ranking si la puntuación es suficientemente buena
        if (GestorRanking.esTopTen(puntuacion)) {
            Label lblTopTen = new Label("Entras en el TOP 10!", juego.getSkin());
            lblTopTen.setColor(Color.GOLD);
            contenido.add(lblTopTen).center().padBottom(8f);
            contenido.row();

            Label lblNombre = new Label("Introduce tu nombre:", juego.getSkin());
            contenido.add(lblNombre).center().padBottom(4f);
            contenido.row();

            final TextField campoNombre = new TextField("", juego.getSkin());
            campoNombre.setMaxLength(12);
            campoNombre.setMessageText("Tu nombre...");
            contenido.add(campoNombre).center().width(280).padBottom(10f);
            contenido.row();

            TextButton btnGuardar = new TextButton("GUARDAR PUNTUACION", juego.getSkin());
            btnGuardar.addListener(new ClickListener() {
                @Override public void clicked(InputEvent e, float x, float y) {
                    GestorRanking.guardar(campoNombre.getText(), puntuacion);
                    dispose();
                    juego.setScreen(new PantallaRanking(juego));
                }
            });
            contenido.add(btnGuardar).center().width(280).padBottom(14f);
            contenido.row();
        }

        TextButton btnReintentar = new TextButton("VOLVER A JUGAR", juego.getSkin());
        btnReintentar.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaJuego(juego, 1));
            }
        });

        TextButton btnRanking = new TextButton("VER RANKING", juego.getSkin());
        btnRanking.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaRanking(juego));
            }
        });

        TextButton btnMenu = new TextButton("MENU PRINCIPAL", juego.getSkin());
        btnMenu.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });

        contenido.add(btnReintentar).center().width(280).padBottom(8f); contenido.row();
        contenido.add(btnRanking).center().width(280).padBottom(8f); contenido.row();
        contenido.add(btnMenu).center().width(280).padBottom(8f); contenido.row();

        // ScrollPane sin skin para evitar el fondo gris por defecto
        ScrollPane scroll = new ScrollPane(contenido);
        scroll.setFillParent(true);
        scroll.setScrollingDisabled(true, false);
        scroll.setFadeScrollBars(true);

        stage.addActor(scroll);
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float dt) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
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
