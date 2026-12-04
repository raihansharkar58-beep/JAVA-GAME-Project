package com.aircraft_game.screens;


import com.aircraft_game.Main;
import com.aircraft_game.entities.Bullet;
import com.aircraft_game.entities.Player;
import com.aircraft_game.entities.Enemy;
import com.aircraft_game.entities.Explosion;
import com.aircraft_game.entities.GameObject;
import com.aircraft_game.utils.Constants;
import com.aircraft_game.utils.HUD;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class GameScreen implements Screen {

    private Main game;
    private Player player;
    private Array<Bullet> bullets;
    private float shootTimer;
    private Array<Enemy> enemies;
    private float enemySpawnTimer;
    private Array<Explosion> explosions;
    private int score;
    private HUD hud;
    private final BitmapFont gameOverFont;
    private final GlyphLayout gameOverLayout;
    private boolean gameOver;
    

    public GameScreen(Main game) {
        this.game = game;
        float startX = (Constants.SCREEN_WIDTH - Constants.PLAYER_WIDTH) / 2f;
        float startY = 10f;
        this.player = new Player(game.assets.playerTexture,game.assets.bulletTexture, startX, startY,Constants.PLAYER_WIDTH,Constants.PLAYER_HEIGHT,100);
        this.bullets = new Array<Bullet>();
        this.shootTimer= 0f;
        this.enemies =new Array<Enemy>();
        this.enemySpawnTimer=0f;
        this.explosions = new Array<Explosion>();
        this.hud = new HUD(game.assets.font);
        this.gameOverFont = new BitmapFont();
        this.gameOverLayout = new GlyphLayout();
        
    }

    @Override
    public void render(float delta) {
        update(delta);
        Gdx.gl.glClearColor(0.08f, 0.12f, 0.22f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();

        game.batch.draw(game.assets.backgroundTexture, 0f, 0f, Constants.SCREEN_WIDTH , Constants.SCREEN_HEIGHT);

        player.render(game.batch);

        for (Bullet bullet : bullets) {
            bullet.render(game.batch);
        }

        for(Enemy enemy: enemies){
            enemy.render(game.batch);
        }

        for (Explosion explosion : explosions) {
            explosion.render(game.batch);
        }

        game.batch.draw(game.assets.scoreBackgroundTexture, 0f, Constants.SCREEN_HEIGHT-Constants.SCORE_SPACE, Constants.SCREEN_WIDTH , Constants.SCORE_SPACE);

        hud.render(game.batch, score, player.getHealth());

        if (gameOver) {
            gameOverLayout.setText(gameOverFont, "GAME OVER");
            gameOverFont.draw(
                game.batch,
                gameOverLayout,
                (Constants.SCREEN_WIDTH - gameOverLayout.width) / 2f,
                (Constants.SCREEN_HEIGHT + gameOverLayout.height) / 2f
            );
        }

        game.batch.end();
    }

    public void update(float delta) {
        if (gameOver) {
            updateExplosions(delta);
            return;
        }

        player.update(delta);

        shootTimer += delta;
        if (shootTimer >= Constants.SHOOT_INTERVAL) {
            player.shoot(bullets);
            shootTimer = 0f;
        }

        for (int i = bullets.size - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            bullet.update(delta);

            if (bullet.getY() >Constants.SCREEN_HEIGHT-Constants.SCORE_SPACE) {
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
                player.setHealth(player.getHealth()-Constants.HEALTH_DEDUCTION_PERCENTAGE);
                if(player.getHealth()== 0){    
                    gameOver=true;
                }
            }
        }

        for (int i = enemies.size - 1; i >= 0; i--) {
            Enemy enemy = enemies.get(i);

            for (int j = bullets.size - 1; j >= 0; j--) {
                Bullet bullet = bullets.get(j);

                if (bullet.getBounds().overlaps(enemy.getBounds())) {
                    if(enemy.getY() + enemy.getHeight() <= Constants.SCREEN_HEIGHT - Constants.SCORE_SPACE){
                        createExplosion(enemy);
                        score+=Constants.POINT_PER_ENEMY;
                        enemies.removeIndex(i);
                        bullets.removeIndex(j);
                        break;
                    }
                }
            }
        }

        for (int i = enemies.size - 1; i >= 0; i--) {
            Enemy enemy = enemies.get(i);

            if (enemy.getBounds().overlaps(player.getBounds())) {
                createExplosion(player);
                player.setActive(false);
                enemies.removeIndex(i);
                gameOver = true;
                break;
            }
        }

        updateExplosions(delta);


    }

    private void createExplosion(GameObject target) {
        float explosionX = target.getX() + target.getWidth() / 2f - Constants.EXPLOSION_WIDTH / 2f;
        float explosionY = target.getY() + target.getHeight() / 2f - Constants.EXPLOSION_HEIGHT / 2f;

        float maxExplosionY = Constants.SCREEN_HEIGHT-Constants.SCORE_SPACE-Constants.EXPLOSION_HEIGHT;
        if (explosionY > maxExplosionY) {
            explosionY = maxExplosionY;
        }

        explosions.add(new Explosion(
            game.assets.explosionTexture,
            explosionX,
            explosionY,
            Constants.EXPLOSION_WIDTH,
            Constants.EXPLOSION_HEIGHT
        ));
    }

    private void updateExplosions(float delta) {
        for (int i = explosions.size - 1; i >= 0; i--) {
            Explosion explosion = explosions.get(i);
            explosion.update(delta);
            if (!explosion.isActive()) {
                explosions.removeIndex(i);
            }
        }
    }

    public void spawnEnemy(){
        float randX=MathUtils.random(0,Constants.SCREEN_WIDTH-Constants.ENEMY_WIDTH);
        float randY = Constants.SCREEN_HEIGHT - Constants.SCORE_SPACE;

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
        gameOverFont.dispose();
    }
}