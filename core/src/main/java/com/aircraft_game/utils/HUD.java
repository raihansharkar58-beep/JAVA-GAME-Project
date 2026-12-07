package com.aircraft_game.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD {
    private BitmapFont font;
    
    public HUD(BitmapFont font){
        this.font = font;
    }

    public void render(SpriteBatch batch , int score,int health){
        font.setColor(Color.WHITE);
        font.getData().setScale(0.7f);
        font.draw(batch, "SCORE : "+ score, Constants.SCREEN_WIDTH-150f, Constants.SCREEN_HEIGHT-10f);
        font.draw(batch, "Health : "+ health +"%", 5f, Constants.SCREEN_HEIGHT-10f);
    }
}
