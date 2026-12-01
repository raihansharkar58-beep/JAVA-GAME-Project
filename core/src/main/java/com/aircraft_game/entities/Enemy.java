package com.aircraft_game.entities;

import com.badlogic.gdx.graphics.Texture;
import com.aircraft_game.utils.Constants;

public class Enemy extends GameObject {
    private float speed;
    public Enemy (Texture texture,float x, float y, float width,float height, float speed){
        super(texture, x, y, width, height);
        this.speed= speed;
    }

    @Override 
    public void update(float delta){
        y-= speed*delta;

        if(y < -Constants.ENEMY_HEIGHT){
            y= Constants.SCREEN_HEIGHT - Constants.ENEMY_HEIGHT;
        }
        updateBounds();
    }
}
