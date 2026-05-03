package com.svalero.alienjump.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.characters.Jugador;
import com.svalero.alienjump.util.Constantes;

// Muestra la puntuación, el nivel y las vidas en pantalla durante la partida.
// Las vidas se dibujan como corazones usando una fuente bitmap personalizada (vida.fnt).
public class GestorHUD implements Disposable {

    private final Stage stage;
    private final Viewport viewport;

    private Label lblPuntuacion;
    private Label lblVidas;
    private Label lblNivel;

    private static final String CORAZON = "\u2665";

    public GestorHUD(Batch batch, AlienJump juego, int numeroNivel) {
        OrthographicCamera camHUD = new OrthographicCamera();
        viewport = new FitViewport(Constantes.ANCHO_PANTALLA, Constantes.ALTO_PANTALLA, camHUD);
        stage = new Stage(viewport, batch);

        // Fuente por defecto para puntos y nivel
        Label.LabelStyle estiloNormal = new Label.LabelStyle();
        estiloNormal.font = new BitmapFont();

        // Fuente especial para los corazones de vida
        Label.LabelStyle estiloVidas = new Label.LabelStyle();
        estiloVidas.font = new BitmapFont(
            Gdx.files.internal("ui/vida.fnt"),
            Gdx.files.internal("ui/vida.png"),
            false
        );

        lblPuntuacion = new Label("PUNTOS: 0", estiloNormal);
        lblNivel = new Label("NIVEL: " + numeroNivel, estiloNormal);
        lblVidas = new Label(CORAZON + " " + CORAZON + " " + CORAZON, estiloVidas);

        lblPuntuacion.setFontScale(1.8f);
        lblNivel.setFontScale(1.8f);
        lblVidas.setFontScale(1.8f);

        lblPuntuacion.setColor(Color.WHITE);
        lblNivel.setColor(Color.CYAN);
        lblVidas.setColor(Color.RED);

        // Coloco los tres elementos: puntos a la izquierda, nivel al centro, vidas a la derecha
        Table tabla = new Table();
        tabla.top();
        tabla.setFillParent(true);
        tabla.add(lblPuntuacion).expandX().left().padLeft(20).padTop(15);
        tabla.add(lblNivel).expandX().center().padTop(15);
        tabla.add(lblVidas).expandX().right().padRight(20).padTop(15);

        stage.addActor(tabla);
    }

    // Acualiza los HUD a lo que hay
    public void actualizar(Jugador jugador) {
        lblPuntuacion.setText("PUNTOS: " + jugador.puntuacion);

        // Muestro tantos corazones como vidas le queden al jugador
        StringBuilder corazones = new StringBuilder();
        for (int i = 0; i < jugador.vidas; i++) {
            if (i > 0) corazones.append(" ");
            corazones.append(CORAZON);
        }
        lblVidas.setText(corazones.toString());
    }

    public void render() {
        stage.act();
        stage.draw();
    }

    public void resize(int w, int h) {
        viewport.update(w, h);
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}
