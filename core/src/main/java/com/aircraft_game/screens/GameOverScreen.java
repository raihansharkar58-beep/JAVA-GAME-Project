package com.aircraft_game.screens;

import com.aircraft_game.Main;
import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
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
        

        game.batch.begin();
        
        
        gameOverLayout.setText(gameOverFont, "GAME OVER\nSCORE: " + finalScore);
        gameOverFont.draw(
            game.batch,
            gameOverLayout,
            (Constants.SCREEN_WIDTH - gameOverLayout.width) / 2f,
            (Constants.SCREEN_HEIGHT + gameOverLayout.height) / 2f
        );
        game.batch.end();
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