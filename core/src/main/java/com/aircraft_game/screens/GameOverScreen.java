package com.aircraft_game.screens;

import com.aircraft_game.Main;
import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;

public class GameOverScreen implements Screen {
    private final Main game;
    private final int finalScore;

    public GameOverScreen(Main game, int finalScore) {
        this.game = game;
        this.finalScore = finalScore;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.08f, 0.12f, 0.22f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        game.batch.begin();
        game.batch.draw(game.assets.gameOverBackgroundTexture,0,0,Constants.SCREEN_WIDTH,Constants.SCREEN_HEIGHT);
        game.batch.draw(game.assets.gameOverTexture,Constants.SCREEN_WIDTH/5f-8f, Constants.SCREEN_HEIGHT/3f,Constants.GAME_OVER_LOGO_WIDTH,Constants.GAME_OVER_LOGO_HIEGHT);
        
        game.assets.gameOverFont.setColor(Color.valueOf("D8E2DC"));
        game.assets.gameOverFont.draw(game.batch, "SCORE   : " + this.finalScore, 165f, 235f);
        game.assets.gameOverFont.draw(game.batch, "RESTART : Press SPACE", 165f, 195f);
        game.assets.gameOverFont.draw(game.batch, "MENU    : Press M", 165f, 155f);

        GameInput();
        game.batch.end();
    }

    public void GameInput(){
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            game.assets.keySound.play();
            game.setScreen(new GameScreen(game));
            dispose();
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.M)) {
            game.assets.keySound.play();
            game.setScreen(new MenuScreen(game));
            dispose();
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