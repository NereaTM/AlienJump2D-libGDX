package com.svalero.alienjump.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;
import com.svalero.alienjump.AlienJump;
import com.svalero.alienjump.characters.Personaje;
import com.svalero.alienjump.characters.Jugador;
import com.svalero.alienjump.characters.enemies.Enemigo;
import com.svalero.alienjump.powerups.Powerup;
import com.svalero.alienjump.screens.PantallaGameOver;
import com.svalero.alienjump.util.Constantes;


public class GestorSprites implements InputProcessor {

    private final AlienJump juego;
    public Jugador jugador;
    public Array<Enemigo> enemies;
    public Array<Rectangle> tiles;
    public Array<Powerup> powerups;

    private GestorNivel gestorNivel;

    // Pool de rectángulos para no crear objetos nuevos cada frame y evitar basura de memoria
    private final Pool<Rectangle> rectPool = new Pool<Rectangle>() {
        @Override
        protected Rectangle newObject() { return new Rectangle(); }
    };

    public GestorSprites(AlienJump juego) {
        this.juego = juego;
        enemies = new Array<>();
        tiles = new Array<>();
        powerups = new Array<>();
        Gdx.input.setInputProcessor(this);
    }

    public void setGestorNivel(GestorNivel gestorNivel) { this.gestorNivel = gestorNivel; }

    // Punto de entrada del bucle de juego: actualiza to-do en orden cada frame
    public void actualizar(float dt) {
        if (!jugador.estaMuerto())
            gestionarInput();

        actualizarJugador(dt);
        actualizarEnemigos(dt);
        comprobarColisionJugadorEnemigos();
        comprobarMonedas();
        comprobarPinchos();
        comprobarPowerups();
        comprobarExit();
    }

    // Lee las teclas pulsadas y actualiza la velocidad y estado del jugador
    private void gestionarInput() {
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            jugador.velocidad.x = GestorConfiguracion.getVelocidadJugador();
            jugador.estado = Jugador.Estado.DERECHA;
        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            jugador.velocidad.x = -GestorConfiguracion.getVelocidadJugador();
            jugador.estado = Jugador.Estado.IZQUIERDA;
        } else {
            jugador.velocidad.x = 0;
            if (jugador.estado == Jugador.Estado.DERECHA)
                jugador.estado = Jugador.Estado.IDLE_DERECHA;
            else if (jugador.estado == Jugador.Estado.IZQUIERDA)
                jugador.estado = Jugador.Estado.IDLE_IZQUIERDA;
        }
    }

    private void actualizarJugador(float dt) {
        jugador.actualizar(dt, this);

        // Si el jugador ha caído fuera del mapa compruebo si tiene vidas o game over
        if (jugador.estaMuerto() && jugador.posicion.y < -Constantes.ALTO_JUGADOR) {
            if (jugador.vidas > 0)
                gestorNivel.reiniciarNivel();
            else
                juego.setScreen(new PantallaGameOver(juego, jugador.puntuacion));
        }
    }

    private void actualizarEnemigos(float dt) {
        for (Enemigo enemigo : enemies) {
            if (!enemigo.estaMuerto())
                enemigo.actualizar(dt, this);
        }
        // Borro los enemigos muertos que ya han caído fuera de la pantalla
        for (int i = enemies.size - 1; i >= 0; i--) {
            Enemigo e = enemies.get(i);
            if (e.estaMuerto() && e.posicion.y < -Constantes.ALTO_ENEMIGO)
                enemies.removeIndex(i);
        }
    }

    // Si el jugador cae encima del enemigo lo mata y rebota hacia arriba
    // Si choca de lado, el jugador pierde una vida
    // TODO - Para distinguir pisada de choque lateral comparo el borde inferior del jugador
    private void comprobarColisionJugadorEnemigos() {
        if (jugador.estaMuerto()) return;

        Rectangle rectJugador = jugador.rect;

        for (Enemigo enemigo : enemies) {
            if (enemigo.estaMuerto()) continue;
            if (!rectJugador.overlaps(enemigo.rect)) continue;

            float topEnemigo = enemigo.posicion.y + enemigo.rect.height * 0.75f;
            boolean pisando = jugador.posicion.y >= topEnemigo && jugador.velocidad.y <= 0;

            if (pisando) {
                enemigo.morir();
                jugador.puntuacion += 100;
                jugador.velocidad.y = Constantes.VELOCIDAD_SALTO * 0.6f;
                jugador.saltando = true;
                GestorAudio.reproducirSFX(GestorAudio.SFX_ENEMIGO);
                return;
            } else {
                jugador.morir();
                return;
            }
        }
    }

    // Si el jugador toca una celda con propiedad "coin" la elimina del mapa y suma puntos
    private void comprobarMonedas() {
        if (jugador.estaMuerto() || gestorNivel.capaMonedas == null) return;

        int xMin = (int) (jugador.posicion.x) / Constantes.ANCHO_TILE;
        int xMax = (int) (jugador.posicion.x + jugador.rect.width - 1) / Constantes.ANCHO_TILE;
        int yMin = (int) (jugador.posicion.y) / Constantes.ALTO_TILE;
        int yMax = (int) (jugador.posicion.y + jugador.rect.height - 1) / Constantes.ALTO_TILE;

        for (int x = xMin; x <= xMax; x++) {
            for (int y = yMin; y <= yMax; y++) {
                TiledMapTileLayer.Cell celda = gestorNivel.capaMonedas.getCell(x, y);
                if (celda != null && celda.getTile() != null &&
                    celda.getTile().getProperties().containsKey("coin")) {
                    gestorNivel.capaMonedas.setCell(x, y, null);
                    jugador.puntuacion += 50;
                    GestorAudio.reproducirSFX(GestorAudio.SFX_MONEDA);
                }
            }
        }
    }

    // Comprueba si el jugador toca un pincho y lo mata
    private void comprobarPinchos() {
        if (jugador.estaMuerto()) return;

        float margenH = 10f;
        Rectangle hitbox = new Rectangle(
            jugador.posicion.x + margenH,
            jugador.posicion.y,
            jugador.rect.width - margenH * 2,
            jugador.rect.height
        );

        int xMin = (int) hitbox.x / Constantes.ANCHO_TILE;
        int xMax = (int) (hitbox.x + hitbox.width - 1) / Constantes.ANCHO_TILE;
        int yMin = (int) hitbox.y / Constantes.ALTO_TILE;
        int yMax = (int) (hitbox.y + hitbox.height - 1) / Constantes.ALTO_TILE;

        for (int x = xMin; x <= xMax; x++) {
            for (int y = yMin; y <= yMax; y++) {
                if (gestorNivel.capaTrampas != null) {
                    TiledMapTileLayer.Cell celdaTrampa = gestorNivel.capaTrampas.getCell(x, y);
                    if (celdaTrampa != null && celdaTrampa.getTile() != null) {
                        jugador.morir();
                        return;
                    }
                }

                TiledMapTileLayer.Cell celdaFondo = gestorNivel.capaColision.getCell(x, y);
                if (celdaFondo != null && celdaFondo.getTile() != null &&
                    celdaFondo.getTile().getProperties().containsKey("spikes")) {
                    jugador.morir();
                    return;
                }
            }
        }
    }

    // Si el jugador toca un powerup lo aplica y lo quita de la lista
    private void comprobarPowerups() {
        if (jugador.estaMuerto()) return;
        for (Powerup p : powerups) {
            if (!p.recogido && jugador.rect.overlaps(p.rect)) {
                p.aplicar(jugador);
            }
        }
        for (int i = powerups.size - 1; i >= 0; i--) {
            if (powerups.get(i).recogido) powerups.removeIndex(i);
        }
    }

    // Si el jugador toca el tile de salida pasa al siguiente nivel, o va a la pantalla de victoria
    private void comprobarExit() {
        if (jugador.estaMuerto()) return;

        int xMin = (int) (jugador.posicion.x) / Constantes.ANCHO_TILE;
        int xMax = (int) (jugador.posicion.x + jugador.rect.width - 1) / Constantes.ANCHO_TILE;
        int yMin = (int) (jugador.posicion.y) / Constantes.ALTO_TILE;
        int yMax = (int) (jugador.posicion.y + jugador.rect.height - 1) / Constantes.ALTO_TILE;

        for (int x = xMin; x <= xMax; x++) {
            for (int y = yMin; y <= yMax; y++) {
                TiledMapTileLayer.Cell celda = gestorNivel.capaColision.getCell(x, y);
                if (celda != null && celda.getTile() != null &&
                    celda.getTile().getProperties().containsKey("exit")) {
                    siguienteNivel();
                    return;
                }
            }
        }
    }

    private void siguienteNivel() {
        int nivelActual = gestorNivel.getNumeroNivel();
        if (nivelActual < 4) {
            juego.setScreen(new com.svalero.alienjump.screens.PantallaJuego(
                juego, nivelActual + 1, jugador.puntuacion, jugador.vidas));
        } else {
            juego.setScreen(new com.svalero.alienjump.screens.PantallaVictoria(
                juego, jugador.puntuacion));
        }
    }

    // Dibuja todos los enemigos vivos en pantalla
    public void renderEnemigos(com.badlogic.gdx.graphics.g2d.Batch batch) {
        for (Enemigo enemigo : enemies) {
            if (!enemigo.estaMuerto())
                enemigo.render(batch);
        }
    }

    // Busca los tiles bloqueados en el área indicada y los guarda en la lista "tiles".
    // Lo llama comprobarColisiones() de Personaje para saber contra qué chocar.
    public void getTilesColision(Personaje personaje, int inicioX, int finX, int inicioY, int finY) {
        rectPool.freeAll(tiles);
        tiles.clear();

        int celdaXini = inicioX / Constantes.ANCHO_TILE;
        int celdaXfin = finX / Constantes.ANCHO_TILE;
        int celdaYini = inicioY / Constantes.ALTO_TILE;
        int celdaYfin = finY / Constantes.ALTO_TILE;

        for (int cy = celdaYini; cy <= celdaYfin; cy++) {
            for (int cx = celdaXini; cx <= celdaXfin; cx++) {
                TiledMapTileLayer.Cell celda = gestorNivel.capaColision.getCell(cx, cy);
                if (celda != null && celda.getTile().getProperties().containsKey("blocked")) {
                    Rectangle rect = rectPool.obtain();
                    rect.set(
                        cx * Constantes.ANCHO_TILE,
                        cy * Constantes.ALTO_TILE,
                        Constantes.ANCHO_TILE,
                        Constantes.ALTO_TILE
                    );
                    tiles.add(rect);
                }
            }
        }
    }

    // Salto con espacio
    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.SPACE) {
            if (!jugador.estaMuerto() && !jugador.saltando)
                jugador.saltar();
            return true;
        }
        return false;
    }

    @Override public boolean keyUp(int keycode) { return false; }
    @Override public boolean keyTyped(char c) { return false; }
    @Override public boolean touchDown(int x, int y, int p, int b) { return false; }
    @Override public boolean touchUp(int x, int y, int p, int b) { return false; }
    @Override public boolean touchCancelled(int x, int y, int p, int b) { return false; }
    @Override public boolean touchDragged(int x, int y, int p) { return false; }
    @Override public boolean mouseMoved(int x, int y) { return false; }
    @Override public boolean scrolled(float ax, float ay) { return false; }
}
