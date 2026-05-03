package com.svalero.alienjump.characters;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.svalero.alienjump.characters.enemies.Enemigo;
import com.svalero.alienjump.managers.GestorSprites;
import com.svalero.alienjump.util.Constantes;


// lógica de colisiones
public abstract class Personaje extends AnimacionSprite {

    public Vector2 velocidad;
    public int vidas;
    public boolean saltando;

    public Personaje(float x, float y, int vidas, Vector2 velocidad) {
        super(x, y);
        this.vidas = vidas;
        this.velocidad = velocidad;
    }

    // Mueve al personaje y corrige su posición si choca con un tile bloqueado
    public void comprobarColisiones(GestorSprites gestorSprites, float dx, float dy) {

        int inicioX, finX, inicioY, finY;

        // Eje Y: compruebo si hay tile arriba o abajo según la dirección del movimiento
        if (dy > 0)
            inicioY = finY = (int) (posicion.y + rect.getHeight() + dy);
        else
            inicioY = finY = (int) (posicion.y + dy - 1);

        inicioX = (int) posicion.x;
        finX = (int) (posicion.x + rect.getWidth() - 1);

        gestorSprites.getTilesColision(this, inicioX, finX, inicioY, finY);
        rect.y += dy;
        for (Rectangle tile : gestorSprites.tiles) {
            if (rect.overlaps(tile)) {
                if (dy > 0) {
                    // Choca con el techo: lo paro justo debajo del tile
                    posicion.y = tile.y - rect.getHeight();
                } else {
                    // Aterriza en el suelo: lo coloco encima del tile y dejo de saltar
                    posicion.y = tile.y + Constantes.SUPERFICIE_TILE;
                    saltando = false;
                }
                velocidad.y = 0;
                dy = 0;
                break;
            }
        }
        posicion.y += dy;
        rect.y = posicion.y;

        // Eje X: compruebo si hay tile a izquierda o derecha
        if (dx > 0)
            inicioX = finX = (int) (posicion.x + rect.getWidth() + dx);
        else if (dx < 0)
            inicioX = finX = (int) (posicion.x + dx);
        else
            return; // si no hay movimiento horizontal no hace falta comprobar

        // Dejo un margen de 4px arriba y abajo para no rozar accidentalmente el tile del suelo
        inicioY = (int) (posicion.y + 4);
        finY = (int) (posicion.y + rect.getHeight() - 4);

        gestorSprites.getTilesColision(this, inicioX, finX, inicioY, finY);
        rect.x += dx;
        for (Rectangle tile : gestorSprites.tiles) {
            if (rect.overlaps(tile)) {
                if (this instanceof Enemigo) {
                    // El enemigo rebota en la pared y da media vuelta
                    velocidad.x = -velocidad.x;
                    ((Enemigo) this).miraDerecha = !((Enemigo) this).miraDerecha;
                } else {
                    // El jugador se queda pegado a la pared
                    velocidad.x = 0;
                }
                dx = 0;
                break;
            }
        }
        posicion.x += dx;
        rect.x = posicion.x;
        rect.y = posicion.y;
    }

    public abstract void actualizar(float dt, GestorSprites gestorSprites);
}
