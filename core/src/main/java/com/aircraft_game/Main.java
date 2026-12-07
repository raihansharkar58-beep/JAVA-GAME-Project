package com.aircraft_game;

import com.aircraft_game.utils.Assets;
import com.aircraft_game.screens.MenuScreen;
import com.aircraft_game.screens.GameOverScreen;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends Game {
    public SpriteBatch batch;
    public Assets assets;

    @Override
    public void create() {
         batch = new SpriteBatch();
         assets =new Assets();
         assets.load();
        setScreen(new MenuScreen(this));
       
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        if (getScreen() != null) {
            getScreen().dispose();
        }
        batch.dispose();
        assets.dispose();
    }
}