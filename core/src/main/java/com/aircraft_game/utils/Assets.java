package com.aircraft_game.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;

public class Assets {
    public Texture playerTexture;
    public Texture bulletTexture;
    public Texture enemyTexture;
    public Texture explosionTexture;
    public BitmapFont font;
    public BitmapFont gameOverFont;
    public Texture backgroundTexture;
    public Texture scoreBackgroundTexture;

    public Texture menuScreenTexture;

    public void load() {
        playerTexture = new Texture(Gdx.files.internal("player.png"));
        bulletTexture = new Texture(Gdx.files.internal("player_bullet.png"));
        enemyTexture = new Texture(Gdx.files.internal("enemy.png"));
        explosionTexture = new Texture(Gdx.files.internal("blast.png"));

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/PressStart2P-Regular.ttf"));

        FreeTypeFontParameter mainParam = new FreeTypeFontParameter();
        mainParam.size = 18;
        font = generator.generateFont(mainParam);

        FreeTypeFontParameter gameOverParam = new FreeTypeFontParameter();
        gameOverParam.size = 40;
        gameOverFont = generator.generateFont(gameOverParam);
        generator.dispose();

        backgroundTexture = new Texture(Gdx.files.internal("background.jpeg"));
        scoreBackgroundTexture = new Texture(Gdx.files.internal("score_background.jpg"));

        menuScreenTexture = new Texture(Gdx.files.internal("menu_screen.png"));
    }

    public void dispose() {
        playerTexture.dispose();
        bulletTexture.dispose();
        enemyTexture.dispose();
        explosionTexture.dispose();
        font.dispose();
        gameOverFont.dispose();
        backgroundTexture.dispose();
        scoreBackgroundTexture.dispose();
        menuScreenTexture.dispose();
    }
}