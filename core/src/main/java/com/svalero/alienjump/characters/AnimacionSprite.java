package com.svalero.alienjump.characters;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;


public abstract class AnimacionSprite {
    // Guarda la posición
    public Vector2 posicion;
    public float tiempoEstado;
    public TextureRegion frameActual;
    protected boolean muerto;
    public Rectangle rect;

    public AnimacionSprite(float x, float y) {
        posicion = new Vector2(x, y);
        rect = new Rectangle();
        muerto = false;
    }

    // Dibuja el frame actual en la posición del personaje
    public void render(Batch batch) {
        if (frameActual != null)
            batch.draw(frameActual, posicion.x, posicion.y);
    }

    public boolean estaMuerto() {
        return muerto;
    }

    public abstract void morir();

    public abstract void resucitar();
}
