package com.aircraft_game.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public abstract class GameObject {
    protected Texture texture;
    protected float x;
    protected float y;
    protected float width;
    protected float height;
    protected Rectangle bounds;
    protected boolean active;

    GameObject(Texture texture,float x,float y,float width,float height){
        this.texture=texture;
        this.x=x;
        this.y=y;
        this.width=width;
        this.height=height;
        this.bounds=new Rectangle(x,y,width,height);
        this.active=true;
    }

    public abstract void update(float delta);

    public void render(SpriteBatch batch) {
        if(active){
            batch.draw(texture,x,y,width,height);
        }
    }

    protected void updateBounds() {
        bounds.setPosition(x,y);
    }
    public boolean isActive() {
        return active;
    }
    public Rectangle getBounds() {
        return bounds;
    }
    public void setActive(boolean active) {
        this.active=active;
    }
    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }
    public float getWidth() {
        return width;
    }
    public float getHeight() {
        return height;
    }
}