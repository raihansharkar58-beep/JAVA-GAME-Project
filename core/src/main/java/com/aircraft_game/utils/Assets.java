package com.aircraft_game.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

public class Assets {
    public Texture playerTexture;
    public Texture backgroundTexture;

    public void load() {
        playerTexture = new Texture(Gdx.files.internal("player.png"));
       
    }

    public void dispose() {
        playerTexture.dispose();
        
    }
}