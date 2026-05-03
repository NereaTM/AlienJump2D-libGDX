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
import com.svalero.alienjump.managers.GestorConfiguracion;

public class PantallaSeleccionPersonaje implements Screen {

    private final AlienJump juego;
    private Stage stage;

    private int personajeSeleccionado;

    // Guardo referencia a los botones para poder cambiar su color al seleccionar
    private TextButton btnVerde;
    private TextButton btnMorado;
    private TextButton btnAmarillo;

    public PantallaSeleccionPersonaje(AlienJump juego) {
        this.juego = juego;
        this.personajeSeleccionado = GestorConfiguracion.getPersonaje();
    }

    @Override
    public void show() {
        stage = new Stage();

        Table tabla = new Table(juego.getSkin());
        tabla.setFillParent(true);
        tabla.center();

        Label titulo = new Label("ELIGE TU PERSONAJE", juego.getSkin());
        titulo.setFontScale(2.5f);
        titulo.setColor(Color.CYAN);
        tabla.row();
        tabla.add(titulo).center().padBottom(40f);

        tabla.row();
        tabla.add(crearFilaPersonaje("VERDE", "Equilibrado\nVelocidad: Normal | Salto: Normal", Color.GREEN,1)).fillX().padBottom(15f);
        tabla.row();
        tabla.add(crearFilaPersonaje("MORADO", "Pesado pero potente\nVelocidad: Lenta | Salto: Alto", Color.PURPLE,2)).fillX().padBottom(15f);
        tabla.row();
        tabla.add(crearFilaPersonaje("AMARILLO", "Ágil pero ligero\nVelocidad: Rápida | Salto: Bajo", Color.YELLOW,3)).fillX().padBottom(30f);

        TextButton btnContinuar = new TextButton("CONTINUAR", juego.getSkin());
        btnContinuar.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                GestorConfiguracion.setPersonaje(personajeSeleccionado);
                dispose();
                juego.setScreen(new PantallaSeleccionNivel(juego));
            }
        });
        tabla.row().height(50);
        tabla.add(btnContinuar).center().width(300).padBottom(10f);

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
        tabla.add(btnVolver).center().width(300);

        stage.addActor(tabla);
        Gdx.input.setInputProcessor(stage);
    }

    // Crea una fila con el botón de selección y la descripción del personaje
    private Table crearFilaPersonaje(String nombre, String descripcion, Color color, final int numero) {
        Table fila = new Table(juego.getSkin());

        final TextButton btn = new TextButton(nombre, juego.getSkin());
        btn.setColor(personajeSeleccionado == numero ? color : Color.WHITE);

        if (numero == 1) btnVerde = btn;
        else if (numero == 2) btnMorado = btn;
        else btnAmarillo = btn;

        btn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                personajeSeleccionado = numero;
                actualizarColorBotones();
            }
        });

        Label desc = new Label(descripcion, juego.getSkin());
        desc.setFontScale(0.9f);
        desc.setColor(Color.LIGHT_GRAY);

        fila.add(btn).width(200).padRight(20f);
        fila.add(desc).left();
        return fila;
    }

    // Pone en color el botón seleccionado y los demás en blanco
    private void actualizarColorBotones() {
        if (btnVerde != null) btnVerde.setColor(personajeSeleccionado == 1 ? Color.GREEN : Color.WHITE);
        if (btnMorado != null) btnMorado.setColor(personajeSeleccionado == 2 ? Color.PURPLE : Color.WHITE);
        if (btnAmarillo != null) btnAmarillo.setColor(personajeSeleccionado == 3 ? Color.YELLOW : Color.WHITE);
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
