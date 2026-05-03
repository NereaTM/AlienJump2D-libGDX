package com.svalero.alienjump.characters;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorConfiguracion;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.managers.GestorSprites;
import com.svalero.alienjump.util.Constantes;

// Jugador principal del juego
public class Jugador extends Personaje {

    public enum Estado {
        IDLE_DERECHA, IDLE_IZQUIERDA, DERECHA, IZQUIERDA, MUERTO
    }

    public Estado estado;
    public int puntuacion;
    private boolean miraDerecha;

    // Powerups activos y sus temporizadores
    private boolean invencible = false;
    private float timerInvencible = 0f;
    private boolean saltoPotenciado = false;
    private float timerSalto = 0f;

    // Guardamos carpeta y color para poder pedir los frames al GestorRecursos
    private final String carpeta;
    private final String color;

    private Animation<TextureRegion> animDerecha;
    private Animation<TextureRegion> animIzquierda;

    // Controla el parpadeo del icono de powerup encima del jugador
    private float tiempoParpadeo = 0f;
    private boolean iconoVisible = true;
    private static final float INTERVALO_PARPADEO = 0.3f;

    public Jugador(float x, float y, int vidas, Vector2 velocidad, String carpeta, String color) {
        super(x, y, vidas, velocidad);

        this.carpeta = carpeta;
        this.color = color;

        Array<TextureRegion> framesD = new Array<>();
        framesD.add(getRegion("walk_a"));
        framesD.add(getRegion("walk_b"));
        animDerecha = new Animation<>(0.15f, framesD, Animation.PlayMode.LOOP);

        Array<TextureRegion> framesI = new Array<>();
        framesI.add(getRegion("walk_a"));
        framesI.add(getRegion("walk_b"));
        animIzquierda = new Animation<>(0.15f, framesI, Animation.PlayMode.LOOP);

        estado = Estado.IDLE_DERECHA;
        frameActual = getRegion("idle");
        miraDerecha = true;

        rect.width = Constantes.ANCHO_JUGADOR;
        rect.height = Constantes.ALTO_JUGADOR;
        puntuacion = 0;
    }

    // Atajo para pedir un frame concreto usando la carpeta y color de este jugador
    private TextureRegion getRegion(String frame) {
        return GestorRecursos.getRegionJugador(carpeta, color, frame);
    }

    @Override
    public void actualizar(float dt, GestorSprites gestorSprites) {
        tiempoEstado += dt;

        // Animación según el estado actual
        switch (estado) {
            case IDLE_DERECHA:
                frameActual = getRegion("idle");
                miraDerecha = true;
                break;
            case IDLE_IZQUIERDA:
                frameActual = getRegion("idle");
                miraDerecha = false;
                break;
            case DERECHA:
                // Si está saltando uso el frame de salto, si no la animación de caminar
                frameActual = saltando
                    ? getRegion("jump")
                    : animDerecha.getKeyFrame(tiempoEstado, true);
                miraDerecha = true;
                break;
            case IZQUIERDA:
                frameActual = saltando
                    ? getRegion("jump")
                    : animIzquierda.getKeyFrame(tiempoEstado, true);
                miraDerecha = false;
                break;
            case MUERTO:
                frameActual = getRegion("hit");
                break;
        }

        //Cuento el tiempo de los powerups y los desactivo cuando se acaben
        if (invencible) {
            timerInvencible -= dt;
            if (timerInvencible <= 0) invencible = false;
        }
        if (saltoPotenciado) {
            timerSalto -= dt;
            if (timerSalto <= 0) saltoPotenciado = false;
        }

        // Parpadeo del icono mientras tiene un powerup activo
        if (hayPowerupActivo()) {
            tiempoParpadeo += dt;
            if (tiempoParpadeo >= INTERVALO_PARPADEO) {
                tiempoParpadeo = 0f;
                iconoVisible   = !iconoVisible;
            }
        } else {
            iconoVisible = true;
            tiempoParpadeo = 0f;
        }

        // Física: aplico gravedad y muevo al jugador
        velocidad.y -= Constantes.GRAVEDAD * dt;

        float dx = velocidad.x * dt;
        float dy = velocidad.y * dt;

        rect.set(posicion.x, posicion.y, rect.getWidth(), rect.getHeight());

        if (!estaMuerto()) {
            comprobarColisiones(gestorSprites, dx, dy);
        } else {
            // Si está muerto lo dejo caer libremente sin comprobar colisiones
            posicion.x += dx;
            posicion.y += dy;
            rect.set(posicion.x, posicion.y, rect.getWidth(), rect.getHeight());
        }

        // No dejo que el jugador salga por la izquierda del mapa
        if (posicion.x < 0) posicion.x = 0;
        // Si cae por debajo del suelo y estaba vivo, muere
        if (posicion.y < 0 && !estaMuerto()) morir();
    }

    public void saltar() {
        float velSalto = GestorConfiguracion.getVelocidadSalto();
        // Si tiene el powerup de salto, salta más alto
        if (saltoPotenciado) velSalto *= Constantes.POWERUP_SALTO_MULT;
        velocidad.y = velSalto;
        saltando = true;
        GestorAudio.reproducirSFX(GestorAudio.SFX_SALTO);
    }

    @Override
    public void morir() {
        // Si tiene invencibilidad no recibe daño
        if (invencible) return;
        if (!estaMuerto()) {
            vidas--;
            muerto = true;
            estado = Estado.MUERTO;
            // Lo lanzo hacia arriba para que se vea la animación de muerte antes de caer
            velocidad.y = GestorConfiguracion.getVelocidadSalto();
            velocidad.x = 0;
            GestorAudio.reproducirSFX(GestorAudio.SFX_DAÑO);
        }
    }

    @Override
    public void resucitar() {
        // Lo vuelvo a poner en pie en la posición de inicio del nivel
        muerto = false;
        saltando = false;
        estado = Estado.IDLE_DERECHA;
        velocidad.set(0, 0);
    }

    public void activarInvencibilidad(float duracion) {
        invencible = true;
        timerInvencible = duracion;
    }

    public void activarSaltoPotenciado(float duracion) {
        saltoPotenciado = true;
        timerSalto = duracion;
    }

    // Devuelve true si hay algún powerup activo en este momento
    private boolean hayPowerupActivo() {
        return invencible || saltoPotenciado;
    }

    // Devuelve el icono del powerup activo para mostrarlo encima del jugador
    private TextureRegion getIconoPowerup() {
        // Si hay dos a la vez, la invencibilidad tiene prioridad
        if (invencible) return GestorRecursos.getTextura(Constantes.POWERUP_INV_IMG);
        if (saltoPotenciado) return GestorRecursos.getTextura(Constantes.POWERUP_SALTO_IMG);
        return null;
    }

    // Dibuja el icono parpadeante encima del jugador mientras tiene un powerup activo
    private void renderIconoPowerup(Batch batch) {
        if (!hayPowerupActivo() || !iconoVisible || estaMuerto()) return;

        TextureRegion icono = getIconoPowerup();
        if (icono == null) return;

        float iconoSize = 28f;
        float iconoX = posicion.x + (Constantes.ANCHO_JUGADOR - iconoSize) / 2f;
        float iconoY = posicion.y + Constantes.ALTO_JUGADOR + 6f;

        batch.draw(icono, iconoX, iconoY, iconoSize, iconoSize);
    }

    @Override
    public void render(Batch batch) {
        if (frameActual == null) return;

        float spriteW = Constantes.ANCHO_TILE;
        float spriteH = Constantes.ALTO_TILE;
        float drawX = posicion.x - Constantes.OFFSET_X_JUGADOR;
        // Volteo el sprite horizontalmente cuando mira a la izquierda
        if (miraDerecha) {
            batch.draw(frameActual, drawX, posicion.y, spriteW, spriteH);
        } else {
            batch.draw(frameActual, drawX + spriteW, posicion.y, -spriteW, spriteH);
        }

        renderIconoPowerup(batch);
    }
}
