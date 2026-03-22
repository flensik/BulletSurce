package com.bullet.surce.system;

import com.bullet.surce.world.GameWorld;
import com.bullet.surce.input.Joystick;

public class MovementSystem {

    public void update(GameWorld w, Joystick j) {

        if (!j.active) return;

        float dx = j.getDX();
        float dy = j.getDY();

        float len = (float) Math.sqrt(dx * dx + dy * dy);
        if (len == 0) return;

        dx /= len;
        dy /= len;

        float newX = w.player.x + dx * 6;
        float newY = w.player.y + dy * 6;

        if (!w.map.isWall(newX, w.player.y)) {
            w.player.x = newX;
        }

        if (!w.map.isWall(w.player.x, newY)) {
            w.player.y = newY;
        }

        w.player.angle = (float) Math.toDegrees(Math.atan2(dy, dx));
    }
}