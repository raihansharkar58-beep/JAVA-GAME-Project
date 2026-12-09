package com.aircraft_game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.aircraft_game.Main;
import com.aircraft_game.utils.Constants;

public class MenuScreen implements Screen {
    private Main game;

    public MenuScreen(Main game) {
        this.game = game;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.05f, 0.08f, 0.15f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        Input();
        game.batch.begin();
        game.batch.draw(game.assets.menuBackgroundTexture,0,0,Constants.SCREEN_WIDTH,Constants.SCREEN_HEIGHT);
        game.batch.draw(game.assets.menuScreenTexture,Constants.SCREEN_WIDTH/5f, Constants.SCREEN_HEIGHT/2.5f,Constants.GAME_LOGO_WIDTH,Constants.GAME_LOGO_HIEGHT);
        
        game.assets.gameOverFont.setColor(Color.valueOf("FFD700"));
        game.assets.gameOverFont.draw(game.batch, "START", 135f, 225f);
        game.assets.gameOverFont.draw(game.batch, "CONTROLS", 135f, 175f);
        game.assets.gameOverFont.setColor(Color.WHITE);
        game.assets.gameOverFont.draw(game.batch, "         : Press ENTER", 135f, 225f);
        game.assets.gameOverFont.draw(game.batch, "         : Arrow Keys", 135f, 175f);
        game.assets.gameOverFont.setColor(Color.valueOf("FF6B6B"));
        game.assets.gameOverFont.draw(game.batch, "QUIT", 135f, 125f);
        game.assets.gameOverFont.setColor(Color.WHITE);
        game.assets.gameOverFont.draw(game.batch, "         : Press ESC", 135f, 125f);

        game.batch.end();

    }

    public void Input(){
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.assets.keySound.play();
            game.setScreen(new GameScreen(game));
            dispose();
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.assets.keySound.play();
            game.dispose();
            return;
        }
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void show() {
        if (!game.assets.gameOverMusic.isPlaying()) {
            game.assets.gameOverMusic.play();
        }
    }

    @Override
    public void pause() {
        if (game.assets.gameOverMusic.isPlaying()) {
            game.assets.gameOverMusic.pause();
        }
    }

    @Override
    public void resume() {
        if (!game.assets.gameOverMusic.isPlaying()) {
            game.assets.gameOverMusic.play();
        }
    }

    @Override
    public void hide() {
        game.assets.gameOverMusic.stop();
    }

    @Override
    public void dispose() {
    }
}