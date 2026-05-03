package com.svalero.alienjump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.managers.GestorConfiguracion;
import com.svalero.alienjump.managers.GestorRecursos;

// Primera pantalla que ve el jugador al abrir el juego
// Muestra el logo con un fade-in mientras carga todos los recursos en segundo plano
// Cuando la animación termina Y los recursos están listos, pasa al menú principal
public class PantallaCarga implements Screen {

    private final AlienJump juego;
    private Texture logoTextura;
    private Image logoImagen;
    private Stage stage;
    private boolean cargaTerminada = false;

    public PantallaCarga(AlienJump juego) {
        this.juego = juego;
    }

    @Override
    public void show() {
        stage = new Stage();

        logoTextura = new Texture(Gdx.files.internal("ui/logo.png"));
        logoImagen = new Image(logoTextura);

        Table tabla = new Table();
        tabla.setFillParent(true);
        tabla.center();
        tabla.add(logoImagen).center();
        stage.addActor(tabla);

        // El logo aparece poco a poco y después de 1.5s marca que la animación terminó
        logoImagen.addAction(Actions.sequence(
            Actions.alpha(0),
            Actions.fadeIn(1f),
            Actions.delay(1.5f),
            Actions.run(() -> cargaTerminada = true)
        ));

        GestorConfiguracion.inicializar();
        GestorRecursos.cargarTodo();
    }

    @Override
    public void render(float dt) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(dt);
        stage.draw();

        // Solo paso al menú cuando se han cumplido las dos condiciones:
        // los assets han terminado de cargar Y la animación del logo ha terminado
        if (GestorRecursos.actualizar() && cargaTerminada) {
            juego.setScreen(new PantallaMenuPrincipal(juego));
        }
    }

    @Override public void resize(int w, int h) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { dispose(); }

    @Override
    public void dispose() {
        logoTextura.dispose();
        stage.dispose();
    }
}
