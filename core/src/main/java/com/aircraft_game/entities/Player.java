package com.aircraft_game.entities;

import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.Input;

public class Player extends GameObject {
    public Texture bulletTexture;
    private int life=3;

    private float speed;
    public Player(Texture texture,Texture bulletTexture, float x, float y, float width, float height, int life) {
        super(texture, x, y, width, height);
        this.speed=Constants.PLAYER_SPEED;
        this.bulletTexture=bulletTexture;
    }

    @Override
    public void update(float delta) {

        float movX=0f, movY=0f;
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT)) movX-=1f;
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)) movX+=1f;
        if(Gdx.input.isKeyPressed(Input.Keys.DOWN)) movY-=1f;
        if(Gdx.input.isKeyPressed(Input.Keys.UP)) movY+=1f;

        x+=movX*speed*delta;
        y+=movY*speed*delta;
        if(x<0) x=0f;
        if(x+width>Constants.SCREEN_WIDTH) x=Constants.SCREEN_WIDTH-width;

        if(y<0) y=0f;
        if(y+height>Constants.SCREEN_HEIGHT - Constants.SCORE_SPACE) y=Constants.SCREEN_HEIGHT- Constants.SCORE_SPACE-height;

        updateBounds();
    }

    public void shoot(Array<Bullet> bullets){
        float bulletX =x+width/2f -Constants.PLAYER_BULLET_WIDTH/2f;
        float bulletY =y+height;

        Bullet bullet=new Bullet(bulletTexture, bulletX, bulletY, Constants.PLAYER_BULLET_WIDTH,Constants.PLAYER_BULLET_HEIGHT, Constants.PLAYER_BULLET_SPEED);
        bullets.add(bullet);   
    }
    
    public void setLife(int life){
        this.life= life;
    }
    public int getLife(){
        return life;
    }

}