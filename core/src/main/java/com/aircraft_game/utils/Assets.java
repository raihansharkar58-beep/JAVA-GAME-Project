package com.aircraft_game.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;

public class Assets {
    public Texture playerTexture;
    public Texture bulletTexture;
    public Texture enemyTexture;
    public Texture enemy2Texture;
    public Texture explosionTexture;
    public Texture gameOverExplosionTexture;
    public Texture gameOverBackgroundTexture;
    public BitmapFont font;
    public BitmapFont gameOverFont;
    public Texture backgroundTexture;
    public Texture scoreBackgroudTexture;
    public Texture gameOverTexture;
    public Texture menuBackgroundTexture;
    public Texture heartTexture;
    public Texture menuScreenTexture;

    public Music gameOverMusic;
    public Sound explosionSound;
    public Music bgMusic;
    public Sound deathSound;
    public Sound lifeSound;
    public Sound keySound;

    public void load() {
        playerTexture = new Texture(Gdx.files.internal("player.png"));
        bulletTexture = new Texture(Gdx.files.internal("player_bullet.png"));
        enemyTexture = new Texture(Gdx.files.internal("enemy.png"));
        enemy2Texture = new Texture(Gdx.files.internal("enemy2.png"));
        explosionTexture = new Texture(Gdx.files.internal("blast.png"));
        gameOverExplosionTexture = new Texture(Gdx.files.internal("gameOver_explosion.png"));
        menuBackgroundTexture = new Texture(Gdx.files.internal("menu_background.jpeg"));
        heartTexture = new Texture(Gdx.files.internal("heart.png"));
        gameOverBackgroundTexture = new Texture(Gdx.files.internal("game_over_background.jpeg"));

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/PressStart2P-Regular.ttf"));

        FreeTypeFontParameter mainParam = new FreeTypeFontParameter();
        mainParam.size = 18;
        font = generator.generateFont(mainParam);

        FreeTypeFontParameter gameOverParam = new FreeTypeFontParameter();
        gameOverParam.size = 18;
        gameOverFont = generator.generateFont(gameOverParam);
        generator.dispose();

        backgroundTexture = new Texture(Gdx.files.internal("background.jpeg"));
        scoreBackgroudTexture =new Texture(Gdx.files.internal("score_background.jpg"));
        gameOverTexture = new Texture(Gdx.files.internal("game_over.png"));

        menuScreenTexture = new Texture(Gdx.files.internal("menu_screen.png"));

        gameOverMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/game_over.ogg"));
        explosionSound = Gdx.audio.newSound(Gdx.files.internal("sound/explotion.wav"));
        deathSound = Gdx.audio.newSound(Gdx.files.internal("sound/death.wav"));
        lifeSound = Gdx.audio.newSound(Gdx.files.internal("sound/life_deduct.wav"));
        bgMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/background.ogg"));
        keySound = Gdx.audio.newSound(Gdx.files.internal("sound/key.wav"));
        gameOverMusic.setLooping(true);
        gameOverMusic.setVolume(0.7f);
        bgMusic.setLooping(true);
        bgMusic.setVolume(0.5f);

    }

    public void dispose() {
        playerTexture.dispose();
        bulletTexture.dispose();
        enemyTexture.dispose();
        explosionTexture.dispose();
        gameOverExplosionTexture.dispose();
        gameOverBackgroundTexture.dispose();
        font.dispose();
        gameOverFont.dispose();
        backgroundTexture.dispose();
        gameOverTexture.dispose();
        menuScreenTexture.dispose();
        scoreBackgroudTexture.dispose();
        menuBackgroundTexture.dispose();
        heartTexture.dispose();
        gameOverMusic.dispose();
        bgMusic.dispose();
        explosionSound.dispose();
        deathSound.dispose();
        lifeSound.dispose();
        keySound.dispose();
        enemy2Texture.dispose();
    }
}