package com.aircraft_game.screens;


import com.aircraft_game.Main;
import com.aircraft_game.entities.Bullet;
import com.aircraft_game.entities.Player;
import com.aircraft_game.entities.Enemy;
import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.utils.Array;

public class GameScreen implements Screen {

    private Main game;
    private Player player;
    private Array<Bullet> bullets;
    private Enemy enemy;

    public GameScreen(Main game) {
        this.game = game;
        float startX = (Constants.SCREEN_WIDTH - Constants.PLAYER_WIDTH) / 2f;
        float startY = 40f;
        this.player = new Player(game.assets.playerTexture,game.assets.bulletTexture, startX, startY,Constants.PLAYER_WIDTH,Constants.PLAYER_HEIGHT);
        this.bullets = new Array<Bullet>();
        this.enemy =new Enemy(game.assets.enemyTexture,startX,Constants.SCREEN_HEIGHT-Constants.ENEMY_HEIGHT,Constants.ENEMY_WIDTH,Constants.ENEMY_HEIGHT,200);
        
    }

    @Override
    public void render(float delta) {
        player.update(delta);
        update(delta);
        Gdx.gl.glClearColor(0.08f, 0.12f, 0.22f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();

        player.render(game.batch);

        for (Bullet bullet : bullets) {
            bullet.render(game.batch);
        }

        enemy.render(game.batch);

        game.batch.end();
    }

    public void update(float delta) {

        Constants.SHOOT_TIMER += delta;
        if (Constants.SHOOT_TIMER >= Constants.SHOOT_INTERVAL) {
            player.shoot(bullets);
            Constants.SHOOT_TIMER = 0f;
        }

        for (int i = bullets.size - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            bullet.update(delta);

            if(bullet.getY()> Constants.SCREEN_HEIGHT){
                bullets.removeIndex(i);
            }
        }

        enemy.update(delta);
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