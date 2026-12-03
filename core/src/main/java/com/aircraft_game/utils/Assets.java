package com.aircraft_game.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

public class Assets {
    public Texture playerTexture;
    public Texture bulletTexture;
    public Texture enemyTexture;
    public Texture explosionTexture;

    public void load() {
        playerTexture = new Texture(Gdx.files.internal("player.png"));
        bulletTexture = new Texture(Gdx.files.internal("player_bullet.png"));
        enemyTexture = new Texture(Gdx.files.internal("enemy.png"));
        explosionTexture = new Texture(Gdx.files.internal("blast.png"));
    }

    public void dispose() {
        playerTexture.dispose();
        bulletTexture.dispose();
        enemyTexture.dispose();
        explosionTexture.dispose();
    }
}