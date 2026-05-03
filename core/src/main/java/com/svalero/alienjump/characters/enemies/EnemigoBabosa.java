package com.svalero.alienjump.characters.enemies;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.managers.GestorSprites;
import com.svalero.alienjump.util.Constantes;

public class EnemigoBabosa extends Enemigo {

    private boolean aplastada = false;
    private float tiempoAplastada = 0f;

    public EnemigoBabosa(float x, float y, Vector2 velocidad) {
        super(x, y, 1, velocidad);
        // Cuando el jugador la pisa, se aplana un momento y desaparece
        Array<com.badlogic.gdx.graphics.g2d.TextureRegion> frames = new Array<>();
        frames.add(GestorRecursos.getTextura(Constantes.DIR_SLIME + "slime_normal_walk_a.png"));
        frames.add(GestorRecursos.getTextura(Constantes.DIR_SLIME + "slime_normal_walk_b.png"));

        animDerecha = new Animation<>(0.20f, frames);
        animIzquierda = animDerecha;
        frameActual = GestorRecursos.getTextura(Constantes.DIR_SLIME + "slime_normal_rest.png");
    }

    @Override
    public void morir() {
        // Al morir no desaparece de golpe, muestra el sprite aplastado 0.4 segundos
        aplastada = true;
        velocidad.x = 0;
        frameActual = GestorRecursos.getTextura(Constantes.DIR_SLIME + "slime_normal_flat.png");
    }

    @Override
    public void actualizar(float dt, GestorSprites gestorSprites) {
        if (aplastada) {
            tiempoEstado += dt;
            tiempoAplastada += dt;
            // Pasados 0.4s la quito del juego
            if (tiempoAplastada >= 0.4f)
                muerto = true;
            rect.set(posicion.x, posicion.y, rect.getWidth(), rect.getHeight());
            return;
        }

        super.actualizar(dt, gestorSprites);

        // Cambio el frame según hacia dónde camina
        frameActual = miraDerecha
            ? animDerecha.getKeyFrame(tiempoEstado, true)
            : animIzquierda.getKeyFrame(tiempoEstado, true);
    }
}
