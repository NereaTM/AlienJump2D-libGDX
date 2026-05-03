package com.svalero.alienjump.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector2;
import com.svalero.alienjump.characters.Jugador;
import com.svalero.alienjump.powerups.PowerupVida;
import com.svalero.alienjump.powerups.PowerupInvencibilidad;
import com.svalero.alienjump.powerups.PowerupSalto;
import com.svalero.alienjump.characters.enemies.EnemigoAbeja;
import com.svalero.alienjump.characters.enemies.EnemigoBabosa;
import com.svalero.alienjump.characters.enemies.EnemigoCaracol;
import com.svalero.alienjump.util.Constantes;
import lombok.Getter;
import lombok.Setter;

public class GestorNivel {

    private Texture backgroundTextura;
    private SpriteBatch backgroundBatch;

    public TiledMap mapa;
    public TiledMapTileLayer capaColision;
    public TiledMapTileLayer capaMonedas;
    public TiledMapTileLayer capaTrampas;
    public TiledMapTileLayer capaPowerups;
    public OrthogonalTiledMapRenderer mapaRenderer;
    public Batch batch;

    private GestorSprites gestorSprites;
    @Setter
    private GestorCamara gestorCamara;
    @Getter
    private int numeroNivel;

    public GestorNivel(GestorSprites gestorSprites, int numeroNivel) {
        this.gestorSprites = gestorSprites;
        this.numeroNivel = numeroNivel;
    }

    // Carga la textura de fondo a partir de la propiedad "background" del TMX
    private void cargarFondo() {
        if (mapa == null) return;
        String ruta = mapa.getProperties().get("background", null, String.class);
        if (ruta != null) {
            backgroundTextura = new Texture(Gdx.files.internal(ruta));
            backgroundBatch = new SpriteBatch();
        }
    }

    // Dibuja el fondo fijo cubriendo toda la pantalla (llamar antes del mapa)
    public void renderFondo() {
        if (backgroundTextura == null || backgroundBatch == null) return;
        backgroundBatch.begin();
        backgroundBatch.draw(backgroundTextura, 0, 0,
            Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        backgroundBatch.end();
    }

    // Actualiza la proyeccion del batch de fondo al redimensionar la ventana
    public void resizeFondo(int w, int h) {
        if (backgroundBatch != null) {
            backgroundBatch.getProjectionMatrix().setToOrtho2D(0, 0, w, h);
        }
    }

    public void cargarNivel() {
        String ruta = "niveles/nivel" + numeroNivel + ".tmx";
        mapa = new TmxMapLoader().load(ruta);

        // Cojo las capas del TMX por nombre
        capaColision = (TiledMapTileLayer) mapa.getLayers().get("fondo");
        capaMonedas = (TiledMapTileLayer) mapa.getLayers().get("monedas");
        capaTrampas = (TiledMapTileLayer) mapa.getLayers().get("trampas");
        capaPowerups = (TiledMapTileLayer) mapa.getLayers().get("powerups");
        mapaRenderer = new OrthogonalTiledMapRenderer(mapa);
        batch = mapaRenderer.getBatch();

        // Creo al jugador con el personaje que eligió en la pantalla de selección
        gestorSprites.jugador = new Jugador(
            Constantes.ANCHO_TILE,
            8 * Constantes.ALTO_TILE,
            3,
            new Vector2(0, 0),
            GestorConfiguracion.getCarpetaPersonaje(),
            GestorConfiguracion.getColorPersonaje()
        );

        spawnearEnemigos();
        spawnearPowerups();
        cargarFondo();
    }

    // Comprueba si un enemigo debe aparecer según la dificultad seleccionada en opciones
    private boolean debeSpawnear(String dificultadEnemigo) {
        String sel = GestorConfiguracion.getDificultad();
        switch (dificultadEnemigo) {
            case "facil": return true;
            case "normal": return sel.equals("normal") || sel.equals("dificil");
            case "dificil": return sel.equals("dificil");
            default: return true;
        }
    }

    private void spawnearEnemigos() {
        gestorSprites.enemies.clear();

        MapLayer capaEnemigos = mapa.getLayers().get("enemigos");
        if (capaEnemigos == null) return;

        // Los enemigos de niveles avanzados van un poco más rápido
        float velBase = Constantes.VELOCIDAD_ENEMIGO * (1f + (numeroNivel - 1) * 0.2f);

        MapObjects objetos = capaEnemigos.getObjects();
        int dir = 1; // alterno la dirección inicial de cada enemigo

        for (MapObject objeto : objetos) {
            String tipo = objeto.getProperties().get("tipo", "", String.class);
            String dificultad = objeto.getProperties().get("dificultad", "facil", String.class);

            if (!debeSpawnear(dificultad)) continue;
            if (!(objeto instanceof RectangleMapObject)) continue;

            // Tiled lo defino con el rectangulo
            com.badlogic.gdx.math.Rectangle r = ((RectangleMapObject) objeto).getRectangle();
            float x = r.x;
            float y = r.y;
            float patrolMin = x;
            float patrolMax = x + r.width;

            switch (tipo) {
                case "babosa":
                    EnemigoBabosa b = new EnemigoBabosa(x, y, new Vector2(velBase * dir, 0));
                    b.setPatrulla(patrolMin, patrolMax);
                    gestorSprites.enemies.add(b);
                    break;

                case "caracol":
                    // El caracol es más lento que los otros
                    EnemigoCaracol c = new EnemigoCaracol(x, y, new Vector2(velBase * 0.6f * dir, 0));
                    c.setPatrulla(patrolMin, patrolMax);
                    gestorSprites.enemies.add(c);
                    break;

                case "abeja":
                    // Y la abeja vuela
                    EnemigoAbeja a = new EnemigoAbeja(x, y, new Vector2(velBase * dir, 0));
                    a.setPatrulla(patrolMin, patrolMax);
                    gestorSprites.enemies.add(a);
                    break;
            }

            dir = -dir;
        }
    }

    // Vuelve a colocar al jugador en el inicio del nivel y respawnea enemigos y powerups
    public void reiniciarNivel() {
        gestorCamara.inicializar();
        gestorSprites.tiles.clear();

        gestorSprites.jugador.posicion.set(
            Constantes.ANCHO_TILE,
            8 * Constantes.ALTO_TILE
        );
        gestorSprites.jugador.resucitar();

        spawnearEnemigos();
        spawnearPowerups();
    }

    // Lee la capa "powerups" del TMX y crea el objeto correspondiente según la propiedad del tile
    private void spawnearPowerups() {
        gestorSprites.powerups.clear();
        if (capaPowerups == null) return;

        for (int x = 0; x < capaPowerups.getWidth(); x++) {
            for (int y = 0; y < capaPowerups.getHeight(); y++) {
                TiledMapTileLayer.Cell celda = capaPowerups.getCell(x, y);
                if (celda == null || celda.getTile() == null) continue;

                float px = x * Constantes.ANCHO_TILE;
                float py = y * Constantes.ALTO_TILE;

                if (celda.getTile().getProperties().containsKey("pwVida")) {
                    gestorSprites.powerups.add(new PowerupVida(px, py));
                } else if (celda.getTile().getProperties().containsKey("pwInv")) {
                    gestorSprites.powerups.add(new PowerupInvencibilidad(px, py));
                } else if (celda.getTile().getProperties().containsKey("pwSalto")) {
                    gestorSprites.powerups.add(new PowerupSalto(px, py));
                }
            }
        }
    }

    public void dispose() {
        if (mapa != null) mapa.dispose();
        if (backgroundTextura != null) backgroundTextura.dispose();
        if (backgroundBatch != null) backgroundBatch.dispose();
    }
}
