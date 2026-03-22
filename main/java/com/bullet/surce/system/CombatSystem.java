package com.bullet.surce.system;

import com.bullet.surce.world.GameWorld;
import com.bullet.surce.entity.*;

import java.util.Iterator;
import java.util.Random;

public class CombatSystem {

    private Random random = new Random();

    public void update(GameWorld w) {

        if (!w.player.alive) return;

        handlePlayerShooting(w);
        handleReload(w);
        updateBullets(w);
        enemyAttack(w);
    }

    private void handlePlayerShooting(GameWorld w) {
        Weapon wp = w.player.weapon;

        if (wp.reloading) return;

        long now = System.currentTimeMillis();
        if (now - wp.lastShot < wp.fireRate) return;

        Enemy target = findTarget(w);
        if (target == null) return;

        if (wp.ammo <= 0) {
            wp.reloading = true;
            wp.reloadStart = now;
            return;
        }

        for (int i = 0; i < wp.pellets; i++) {
            float spread = (random.nextFloat() - 0.5f) * wp.spread;
            float angle = w.player.angle + spread;

            float dx = (float) Math.cos(Math.toRadians(angle));
            float dy = (float) Math.sin(Math.toRadians(angle));

            Bullet b = new Bullet(w.player.x, w.player.y, dx * 15, dy * 15);
            b.damage = wp.damage;

            w.bullets.add(b);
        }

        wp.ammo--;
        wp.lastShot = now;
    }

    private void handleReload(GameWorld w) {
        Weapon wp = w.player.weapon;

        if (!wp.reloading) return;

        long now = System.currentTimeMillis();

        if (now - wp.reloadStart >= wp.reloadTime) {
            wp.ammo = wp.maxAmmo;
            wp.reloading = false;
        }
    }

    private Enemy findTarget(GameWorld w) {
        for (Enemy e : w.enemies) {
            if (!e.alive) continue;

            float dx = e.x - w.player.x;
            float dy = e.y - w.player.y;

            float dist = (float) Math.sqrt(dx * dx + dy * dy);

            if (dist < 500) {
                return e;
            }
        }
        return null;
    }

    private void updateBullets(GameWorld w) {
        Iterator<Bullet> it = w.bullets.iterator();

        while (it.hasNext()) {
            Bullet b = it.next();

            b.x += b.dx;
            b.y += b.dy;

            for (Enemy e : w.enemies) {
                if (!e.alive) continue;

                float dx = e.x - b.x;
                float dy = e.y - b.y;
                float dist = (float) Math.sqrt(dx * dx + dy * dy);

                if (dist < 20) {
                    e.hp -= b.damage;
                    if (e.hp <= 0) e.alive = false;
                    it.remove();
                    break;
                }
            }

            float dxp = w.player.x - b.x;
            float dyp = w.player.y - b.y;
            float distp = (float) Math.sqrt(dxp * dxp + dyp * dyp);

            if (distp < 20) {
                w.player.hp -= 10;
                if (w.player.hp <= 0) {
                    w.player.hp = 0;
                    w.player.alive = false;
                }
                it.remove();
            }
        }
    }

    private void enemyAttack(GameWorld w) {
        for (Enemy e : w.enemies) {
            if (!e.alive) continue;

            float dx = w.player.x - e.x;
            float dy = w.player.y - e.y;

            float dist = (float) Math.sqrt(dx * dx + dy * dy);

            if (dist < 200) {
                dx /= dist;
                dy /= dist;
                w.bullets.add(new Bullet(e.x, e.y, dx * 10, dy * 10));
            }
        }
    }
}