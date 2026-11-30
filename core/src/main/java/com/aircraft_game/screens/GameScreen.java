package com.aircraft_game.screens;

import com.aircraft_game.Main;
import com.aircraft_game.entities.Bullet;
import com.aircraft_game.entities.Player;
import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;

public class GameScreen implements Screen {

    private Main game;
    private Player player;
    private Bullet bullet;

    public GameScreen(Main game) {
        this.game = game;
        float startX = (Constants.SCREEN_WIDTH - Constants.PLAYER_WIDTH) / 2f;
        float startY = 40f;
        this.player = new Player(game.assets.playerTexture, startX, startY,Constants.PLAYER_WIDTH,Constants.PLAYER_HEIGHT);
        this.bullet =new Bullet(game.assets.bulletTexture,startX+Constants.PLAYER_WIDTH/2f, startY+Constants.PLAYER_HEIGHT+20 ,Constants.PLAYER_BULLET_WIDTH,Constants.PLAYER_BULLET_HEIGHT);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0.08f, 0.12f, 0.22f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();

        player.render(game.batch);
        bullet.render(game.batch);

        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void show() {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
    }
}