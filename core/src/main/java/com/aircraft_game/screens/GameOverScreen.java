package com.aircraft_game.screens;

import com.aircraft_game.Main;
import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class GameOverScreen implements Screen {
    private final Main game;
    private final int finalScore;
    private final BitmapFont gameOverFont;
    private final GlyphLayout gameOverLayout;

    public GameOverScreen(Main game, int finalScore) {
        this.game = game;
        this.finalScore = finalScore;
        this.gameOverFont = new BitmapFont();
        this.gameOverLayout = new GlyphLayout();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.08f, 0.12f, 0.22f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        GameInput();
        game.batch.begin();
        
        game.batch.draw(game.assets.gameOverTexture,Constants.SCREEN_WIDTH/5f-8f, Constants.SCREEN_HEIGHT/3f,Constants.GAME_OVER_LOGO_WIDTH,Constants.GAME_OVER_LOGO_HIEGHT);
        
        game.assets.gameOverFont.setColor(Color.valueOf("D8E2DC"));
        game.assets.gameOverFont.draw(game.batch, "SCORE   : " + this.finalScore, 165f, 235f);
        game.assets.gameOverFont.draw(game.batch, "RESTART : Press SPACE", 165f, 195f);
        game.assets.gameOverFont.draw(game.batch, "MENU    : Press M", 165f, 155f);
        
        game.batch.end();
    }

    public void GameInput(){
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            game.setScreen(new GameScreen(game));
            dispose();
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.M)) {
            game.setScreen(new MenuScreen(game));
            dispose();
            return;
        }
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        gameOverFont.dispose();
    }
}