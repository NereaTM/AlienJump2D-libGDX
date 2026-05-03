package com.svalero.alienjump.characters.enemies;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.svalero.alienjump.characters.Personaje;
import com.svalero.alienjump.managers.GestorSprites;
import com.svalero.alienjump.util.Constantes;


public abstract class Enemigo extends Personaje {

    protected Animation<TextureRegion> animDerecha;
    protected Animation<TextureRegion> animIzquierda;
    public boolean miraDerecha;

    // Límites de la zona de patrulla en píxeles
    protected float xMin;
    protected float xMax;

    public Enemigo(float x, float y, int vidas, Vector2 velocidad) {
        super(x, y, vidas, velocidad);
        miraDerecha = velocidad.x >= 0;
        rect.width = Constantes.ANCHO_ENEMIGO;
        rect.height = Constantes.ALTO_ENEMIGO;
        // Por defecto patrulla 3 tiles a cada lado de donde aparece
        xMin = x - 3 * Constantes.ANCHO_TILE;
        xMax = x + 3 * Constantes.ANCHO_TILE;
    }

    // Permite ajustar la zona de patrulla desde el mapa de Tiled
    public void setPatrulla(float xMin, float xMax) {
        this.xMin = xMin;
        this.xMax = xMax;
    }

    @Override
    public void actualizar(float dt, GestorSprites gestorSprites) {
        tiempoEstado += dt;

        // Si llega al borde de su zona, da media vuelta
        if (posicion.x <= xMin) {
            velocidad.x = Math.abs(velocidad.x);
            miraDerecha = true;
        } else if (posicion.x >= xMax) {
            velocidad.x = -Math.abs(velocidad.x);
            miraDerecha = false;
        }

        // Aplico gravedad y muevo al enemigo
        velocidad.y -= Constantes.GRAVEDAD * dt;
        float dx = velocidad.x * dt;
        float dy = velocidad.y * dt;
        rect.set(posicion.x, posicion.y, rect.getWidth(), rect.getHeight());
        comprobarColisiones(gestorSprites, dx, dy);
    }

    @Override public void morir() { muerto = true; }
    @Override public void resucitar() { muerto = false; }

    @Override
    public void render(com.badlogic.gdx.graphics.g2d.Batch batch) {
        if (frameActual == null) return;
        float w = rect.getWidth();
        float h = rect.getHeight();
        // Cambiar sprites a la derecha
        if (miraDerecha) {
            batch.draw(frameActual, posicion.x + w, posicion.y, -w, h);
        } else {
            batch.draw(frameActual, posicion.x, posicion.y, w, h);
        }
    }
}
