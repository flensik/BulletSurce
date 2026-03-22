package com.bullet.surce.world;

import android.content.Context;

import com.bullet.surce.entity.*;
import com.bullet.surce.system.*;
import com.bullet.surce.input.Joystick;

import java.util.ArrayList;

public class GameWorld {

    public Player player;
    public ArrayList<Enemy> enemies = new ArrayList<>();
    public ArrayList<Bullet> bullets = new ArrayList<>();

    public TileMap map;

    private MovementSystem movement;
    private CombatSystem combat;
    private AISystem ai;
    private CollisionSystem collision;

    private Context ctx;

    public GameWorld(Context ctx) {
        this.ctx = ctx;
        init();
    }

    private void init() {
        player = new Player(500, 500);
        enemies.clear();
        bullets.clear();

        map = new TileMap();

        for (int i = 0; i < 5; i++) {
            enemies.add(new Enemy(200 + i * 150, 300));
        }

        movement = new MovementSystem();
        combat = new CombatSystem();
        ai = new AISystem();
        collision = new CollisionSystem();
    }

    public void update(Joystick joystick) {
        if (!player.alive) return;

        movement.update(this, joystick);
        ai.update(this);
        combat.update(this);
        collision.update(this);
    }

    public void restart() {
        init();
    }
}