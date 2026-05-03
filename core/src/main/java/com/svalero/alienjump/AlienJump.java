package com.svalero.alienjump;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.svalero.alienjump.screens.PantallaCarga;

public class AlienJump extends Game {

    public SpriteBatch batch;
    public BitmapFont fuente;
    private Skin skin;

    @Override
    public void create() {
        batch = new SpriteBatch();
        fuente = new BitmapFont();
        setScreen(new PantallaCarga(this));
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
        fuente.dispose();
        if (skin != null) skin.dispose();
    }

    public Skin getSkin() {
        if (skin == null) {
            TextureAtlas atlas = new TextureAtlas(Gdx.files.internal("ui/uiskin.atlas"));
            skin = new Skin(atlas);
            BitmapFont fuenteSkin = new BitmapFont(
                Gdx.files.internal("ui/default.fnt"),
                Gdx.files.internal("ui/default.png"),
                false
            );
            fuenteSkin.getData().markupEnabled = false;
            skin.add("default-font", fuenteSkin, BitmapFont.class);
            skin.load(Gdx.files.internal("ui/uiskin.json"));
        }
        return skin;
    }
}
