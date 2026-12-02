package com.aircraft_game.screens;


import com.aircraft_game.Main;
import com.aircraft_game.entities.Bullet;
import com.aircraft_game.entities.Player;
import com.aircraft_game.entities.Enemy;
import com.aircraft_game.utils.Constants;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

public class GameScreen implements Screen {

    private Main game;
    private Player player;
    private Array<Bullet> bullets;
    public static float shootTimer = 0f;
    private Array<Enemy> enemies;
    public static float enemySpawnTimer=0f;

    public GameScreen(Main game) {
        this.game = game;
        float startX = (Constants.SCREEN_WIDTH - Constants.PLAYER_WIDTH) / 2f;
        float startY = 40f;
        this.player = new Player(game.assets.playerTexture,game.assets.bulletTexture, startX, startY,Constants.PLAYER_WIDTH,Constants.PLAYER_HEIGHT);
        this.bullets = new Array<Bullet>();
        this.enemies =new Array<Enemy>();
        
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

        for(Enemy enemy: enemies){
            enemy.render(game.batch);
        }

        game.batch.end();
    }

    public void update(float delta) {

        shootTimer += delta;
        if (shootTimer >= Constants.SHOOT_INTERVAL) {
            player.shoot(bullets);
            shootTimer = 0f;
        }

        for (int i = bullets.size - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            bullet.update(delta);

            if(bullet.getY()> Constants.SCREEN_HEIGHT){
                bullets.removeIndex(i);
            }
        }

        enemySpawnTimer+=delta;
        if(enemySpawnTimer >= Constants.SPAWN_INTERVAL){
            spawnEnemy();
            enemySpawnTimer -= Constants.SPAWN_INTERVAL;
        }

        for(int i = enemies.size-1; i>=0 ;i--){
            Enemy enemy= enemies.get(i);
            enemy.update(delta);

            if(enemy.getY()+Constants.ENEMY_HEIGHT < 0){
                enemies.removeIndex(i);
            }
        }
    }

    public void spawnEnemy(){
        float randX=MathUtils.random(0,Constants.SCREEN_WIDTH-Constants.ENEMY_WIDTH);
        float randY=Constants.SCREEN_HEIGHT;

        Enemy enemy= new Enemy(game.assets.enemyTexture, randX, randY, Constants.ENEMY_WIDTH, Constants.ENEMY_HEIGHT,Constants.ENEMY_SPEED);
        enemies.add(enemy);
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