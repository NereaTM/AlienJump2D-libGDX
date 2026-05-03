package com.svalero.alienjump.managers;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.svalero.alienjump.util.Constantes;
import java.util.Arrays;

// Controla la cámara durante la partida.
public class GestorCamara {

    public OrthographicCamera camara;
    private GestorSprites gestorSprites;
    private GestorNivel gestorNivel;

    public GestorCamara(GestorSprites gestorSprites, GestorNivel gestorNivel) {
        this.gestorSprites = gestorSprites;
        this.gestorNivel = gestorNivel;
        inicializar();
    }

    public void inicializar() {
        camara = new OrthographicCamera();
        camara.setToOrtho(false,
            Constantes.TILES_CAMARA * Constantes.ANCHO_TILE,
            Constantes.TILES_CAMARA * Constantes.ALTO_TILE);
        camara.update();
    }

    // Mueve la cámara para seguir al jugador y renderiza el mapa
    // Mientras el jugador está cerca del borde izquierdo la cámara no se mueve
    public void actualizarCamara() {
        float mitadAncho = Constantes.TILES_CAMARA * Constantes.ANCHO_TILE / 2f;
        float mitadAlto = Constantes.TILES_CAMARA * Constantes.ALTO_TILE  / 2f;

        if (gestorSprites.jugador.posicion.x < mitadAncho)
            camara.position.set(mitadAncho, mitadAlto, 0);
        else
            camara.position.set(gestorSprites.jugador.posicion.x, mitadAlto, 0);

        camara.update();
        gestorNivel.mapaRenderer.setView(camara);

        // Renderizo todas las capas del mapa excepto "powerups"  los dibujo aparte y así los pinto encima
        int totalCapas = gestorNivel.mapa.getLayers().getCount();
        int count = 0;
        int[] indices = new int[totalCapas];
        for (int i = 0; i < totalCapas; i++) {
            if (!gestorNivel.mapa.getLayers().get(i).getName().equals("powerups")) {
                indices[count++] = i;
            }
        }
        gestorNivel.mapaRenderer.render(Arrays.copyOf(indices, count));
    }
}
