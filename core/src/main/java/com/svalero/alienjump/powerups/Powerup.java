package com.svalero.alienjump.powerups;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class Powerup {

    public enum Tipo { VIDA, INVENCIBILIDAD, SALTO }

    public Vector2 posicion;
    public Rectangle rect;
    public boolean recogido;
    public Tipo tipo;
    protected TextureRegion frame;

    public Powerup(float x, float y, Tipo tipo) {
        this.posicion = new Vector2(x, y);
        this.rect = new Rectangle(x, y, 48, 48);
        this.recogido = false;
        this.tipo = tipo;
    }

    // Cada powerup implementa aquí su efecto concreto sobre el jugador
    public abstract void aplicar(com.svalero.alienjump.characters.Jugador jugador);

    // Solo se dibuja si todavía no ha sido recogido
    public void render(Batch batch) {
        if (!recogido && frame != null) {
            batch.draw(frame, posicion.x, posicion.y, 48, 48);
        }
    }
}
