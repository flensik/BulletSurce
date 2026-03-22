package com.bullet.surce.system;

import com.bullet.surce.world.GameWorld;

public class CollisionSystem {

    public void update(GameWorld w) {

        float px = w.player.x;
        float py = w.player.y;

        if (w.map.isWall(px, py)) {
            w.player.x -= 10;
            w.player.y -= 10;
        }
    }
}