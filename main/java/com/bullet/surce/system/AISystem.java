package com.bullet.surce.system;

import com.bullet.surce.world.GameWorld;
import com.bullet.surce.entity.Enemy;

public class AISystem {

    public void update(GameWorld w) {
        for (Enemy e : w.enemies) {
            if (!e.alive) continue;

            float dx = w.player.x - e.x;
            float dy = w.player.y - e.y;

            float len = (float) Math.sqrt(dx * dx + dy * dy);
            if (len == 0) continue;

            dx /= len;
            dy /= len;

            e.x += dx * 2;
            e.y += dy * 2;
        }
    }
}