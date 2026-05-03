package com.svalero.alienjump.characters.enemies;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.managers.GestorSprites;
import com.svalero.alienjump.util.Constantes;



public class EnemigoCaracol extends Enemigo {

    private boolean enConcha = false;

    public EnemigoCaracol(float x, float y, Vector2 velocidad) {
        super(x, y, 2, velocidad);

        Array<com.badlogic.gdx.graphics.g2d.TextureRegion> frames = new Array<>();
        frames.add(GestorRecursos.getTextura(Constantes.DIR_SNAIL + "snail_walk_a.png"));
        frames.add(GestorRecursos.getTextura(Constantes.DIR_SNAIL + "snail_walk_b.png"));

        animDerecha = new Animation<>(0.25f, frames);
        animIzquierda = animDerecha;
        frameActual = GestorRecursos.getTextura(Constantes.DIR_SNAIL + "snail_rest.png");
    }

    @Override
    public void morir() {
        // El caracol tiene 2 vidas
        if (vidas == 2) {
            // Primera pisada: se mete en la concha y se para
            vidas--;
            enConcha = true;
            // y deja de moverse
            velocidad.x = 0;
            frameActual = GestorRecursos.getTextura(Constantes.DIR_SNAIL + "snail_shell.png");
        } else {
            // Segunda pisada: muere
            muerto = true;
        }
    }

    @Override
    public void actualizar(float dt, GestorSprites gestorSprites) {
        if (enConcha) {
            // En concha no se mueve, pero sigo aplicando gravedad para que no flote
            tiempoEstado += dt;
            velocidad.y -= Constantes.GRAVEDAD * dt;
            float dy = velocidad.y * dt;
            rect.set(posicion.x, posicion.y, rect.getWidth(), rect.getHeight());
            comprobarColisiones(gestorSprites, 0, dy);
            return;
        }

        super.actualizar(dt, gestorSprites);

        // Cambio el frame según hacia dónde camina
        frameActual = miraDerecha
            ? animDerecha.getKeyFrame(tiempoEstado, true)
            : animIzquierda.getKeyFrame(tiempoEstado, true);
    }
}
