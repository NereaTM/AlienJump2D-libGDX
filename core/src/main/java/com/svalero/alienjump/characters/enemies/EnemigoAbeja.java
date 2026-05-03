package com.svalero.alienjump.characters.enemies;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.managers.GestorSprites;
import com.svalero.alienjump.util.Constantes;


public class EnemigoAbeja extends Enemigo {

    private float yBase;
    private float amplitud = 30f; // cuánto sube y baja respecto a su altura inicial

    public EnemigoAbeja(float x, float y, Vector2 velocidad) {
        super(x, y, 1, velocidad);
        yBase = y;

        Array<com.badlogic.gdx.graphics.g2d.TextureRegion> frames = new Array<>();
        frames.add(GestorRecursos.getTextura(Constantes.DIR_BEE + "bee_a.png"));
        frames.add(GestorRecursos.getTextura(Constantes.DIR_BEE + "bee_b.png"));

        animDerecha = new Animation<>(0.15f, frames);
        animIzquierda = animDerecha;
        frameActual = GestorRecursos.getTextura(Constantes.DIR_BEE + "bee_rest.png");
    }

    @Override
    public void actualizar(float dt, GestorSprites gestorSprites) {
        tiempoEstado += dt;

        // Da media vuelta al llegar al límite de su patrulla
        if (posicion.x <= xMin) {
            velocidad.x = Math.abs(velocidad.x);
            miraDerecha = true;
        } else if (posicion.x >= xMax) {
            velocidad.x = -Math.abs(velocidad.x);
            miraDerecha = false;
        }

        // La abeja vuela: no le afecta la gravedad
        posicion.x += velocidad.x * dt;
        // El movimiento en Y parece que aletea
        posicion.y = yBase + MathUtils.sin(tiempoEstado * 2f) * amplitud;
        rect.set(posicion.x, posicion.y, rect.getWidth(), rect.getHeight());

        // Cambio el frame según hacia dónde vuela
        frameActual = miraDerecha
            ? animDerecha.getKeyFrame(tiempoEstado, true)
            : animIzquierda.getKeyFrame(tiempoEstado, true);
    }
}
