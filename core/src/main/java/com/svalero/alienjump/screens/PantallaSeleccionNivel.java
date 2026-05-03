package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorConfiguracion;

public class PantallaSeleccionNivel implements Screen {

    private final AlienJump juego;
    private Stage stage;

    private static final int TOTAL_NIVELES = 4;

    // La dificultad se va actualizando aquí y solo se guarda al pulsar un nivel
    private String dificultadSeleccionada;

    public PantallaSeleccionNivel(AlienJump juego) {
        this.juego = juego;
        dificultadSeleccionada = GestorConfiguracion.getDificultad();
    }

    @Override
    public void show() {
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("NUEVA PARTIDA", juego.getSkin());
        titulo.setFontScale(2.5f);
        titulo.setColor(Color.CYAN);
        tabla.row();
        tabla.add(titulo).center().padBottom(30f);

        Label lblDif = new Label("DIFICULTAD", juego.getSkin());
        lblDif.setColor(Color.YELLOW);
        tabla.row();
        tabla.add(lblDif).center().padBottom(10f);

        // Los tres botones de dificultad en una misma fila
        Table filaDif = new Table();
        final TextButton btnFacil = new TextButton("  FÁCIL  ",juego.getSkin());
        final TextButton btnNormal = new TextButton("  NORMAL  ",juego.getSkin());
        final TextButton btnDificil = new TextButton("  DIFÍCIL  ",juego.getSkin());

        // Marco el botón que corresponde a la dificultad guardada
        actualizarColorBotones(btnFacil, btnNormal, btnDificil);

        btnFacil.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dificultadSeleccionada = "facil";
                actualizarColorBotones(btnFacil, btnNormal, btnDificil);
            }
        });
        btnNormal.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dificultadSeleccionada = "normal";
                actualizarColorBotones(btnFacil, btnNormal, btnDificil);
            }
        });
        btnDificil.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                dificultadSeleccionada = "dificil";
                actualizarColorBotones(btnFacil, btnNormal, btnDificil);
            }
        });

        filaDif.add(btnFacil).padRight(8f);
        filaDif.add(btnNormal).padRight(8f);
        filaDif.add(btnDificil);
        tabla.row();
        tabla.add(filaDif).center().padBottom(30f);

        Label lblNivel = new Label("SELECCIONA NIVEL", juego.getSkin());
        lblNivel.setColor(Color.YELLOW);
        tabla.row();
        tabla.add(lblNivel).center().padBottom(10f);

        // Pongo los botones de nivel de dos en dos para que quepan en pantalla
        for (int i = 1; i <= TOTAL_NIVELES; i += 2) {
            Table fila = new Table();

            final int n1 = i;
            TextButton btn1 = new TextButton("NIVEL " + n1, juego.getSkin());
            btn1.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent e, float x, float y) {
                    GestorConfiguracion.setDificultad(dificultadSeleccionada);
                    dispose();
                    juego.setScreen(new PantallaJuego(juego, n1));
                }
            });
            fila.add(btn1).width(200).height(50).padRight(10f);

            if (i + 1 <= TOTAL_NIVELES) {
                final int n2 = i + 1;
                TextButton btn2 = new TextButton("NIVEL " + n2, juego.getSkin());
                btn2.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent e, float x, float y) {
                        GestorConfiguracion.setDificultad(dificultadSeleccionada);
                        dispose();
                        juego.setScreen(new PantallaJuego(juego, n2));
                    }
                });
                fila.add(btn2).width(200).height(50);
            }

            tabla.row();
            tabla.add(fila).center().padBottom(8f);
        }

        TextButton btnVolver = new TextButton("VOLVER", juego.getSkin());
        btnVolver.setColor(Color.GRAY);
        btnVolver.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                dispose();
                juego.setScreen(new PantallaMenuPrincipal(juego));
            }
        });
        tabla.row().height(50);
        tabla.add(btnVolver).center().width(300).padTop(20f);

        stage.addActor(tabla);
        Gdx.input.setInputProcessor(stage);
    }

    // Pone en color el botón activo y los otros en blanco
    private void actualizarColorBotones(TextButton facil, TextButton normal, TextButton dificil) {
        facil.setColor(Color.WHITE);
        normal.setColor(Color.WHITE);
        dificil.setColor(Color.WHITE);
        switch (dificultadSeleccionada) {
            case "facil": facil.setColor(Color.GREEN); break;
            case "dificil": dificil.setColor(Color.RED); break;
            default: normal.setColor(Color.YELLOW); break;
        }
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
    @Override public void dispose() { if (stage != null) stage.dispose(); }
}
