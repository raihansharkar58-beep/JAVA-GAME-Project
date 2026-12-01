package com.aircraft_game.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Array;

public class Player extends GameObject {
    public Texture bulletTexture;
    public Player(Texture texture,Texture bulletTexture, float x, float y, float width, float height) {
        super(texture, x, y, width, height);
        this.bulletTexture=bulletTexture;
    }

    @Override
    public void update(float delta) {
        updateBounds();
    }

    public void shoot(Array<Bullet> bullets){
        float bulletX =x+width/2f -5f;
        float bulletY =y+height;

        Bullet bullet=new Bullet(bulletTexture, bulletX, bulletY, 10f, 20f, 500f);
        bullets.add(bullet);

    }

}