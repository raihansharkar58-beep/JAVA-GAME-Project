package com.aircraft_game.entities;

import com.badlogic.gdx.graphics.Texture;

public class Bullet extends GameObject {
    private float speedY;

    public Bullet(Texture texture, float x, float y, float width, float height,float speedY) {
        super(texture, x, y, width, height);
        this.speedY=speedY;
    }

    @Override
    public void update(float delta) {
        y += speedY * delta;
        updateBounds();
    }

}