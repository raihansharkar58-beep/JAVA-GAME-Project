package com.aircraft_game.entities;


import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.graphics.Texture;

public class Explosion extends GameObject {
    private float timer;

    public Explosion(Texture texture, float x, float y, float width, float height) {
        super(texture, x, y, width, height);
        this.timer = 0f;
    }

    @Override
    public void update(float delta) {
        timer += delta;
        if (timer >= Constants.EXPLOSION_DURATION) {
            active = false;
        }
    }
}
