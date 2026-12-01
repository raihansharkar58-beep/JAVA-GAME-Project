package com.aircraft_game.entities;

import com.badlogic.gdx.graphics.Texture;

public class Enemy extends GameObject {
    public Enemy (Texture texture,float x, float y, float width,float height){
        super(texture, x, y, width, height);
    }

    @Override 
    public void update(float delta){
        updateBounds();
    }
}
