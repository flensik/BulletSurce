package com.bullet.surce.engine;

import android.graphics.*;

import com.bullet.surce.world.GameWorld;
import com.bullet.surce.entity.*;
import com.bullet.surce.input.Joystick;

public class Renderer {

    private GameWorld world;
    private Paint paint = new Paint();

    private float fovAngle = 60;
    private float distance = 500;

    public Renderer(GameWorld world) {
        this.world = world;
        paint.setAntiAlias(true);
    }

    public void render(Canvas c, Joystick j) {
        c.drawColor(Color.BLACK);

        world.map.draw(c);

        drawEnemies(c);
        drawBullets(c);
        drawPlayer(c);

        drawFog(c);
        drawUI(c);

        if (!world.player.alive) {
            drawGameOver(c);
        }

        drawJoystick(c, j);
    }

    private void drawPlayer(Canvas c) {
        paint.setColor(Color.WHITE);
        c.save();
        c.rotate(world.player.angle, world.player.x, world.player.y);
        c.drawCircle(world.player.x, world.player.y, 25, paint);
        c.restore();
    }

    private void drawEnemies(Canvas c) {
        for (Enemy e : world.enemies) {
            if (!e.alive) continue;
            paint.setColor(Color.RED);
            c.drawCircle(e.x, e.y, 20, paint);
        }
    }

    private void drawBullets(Canvas c) {
        paint.setColor(Color.YELLOW);
        for (Bullet b : world.bullets) {
            c.drawCircle(b.x, b.y, 6, paint);
        }
    }

    private void drawFog(Canvas c) {
        Bitmap fog = Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas fc = new Canvas(fog);

        Paint dark = new Paint();
        dark.setColor(Color.argb(220, 0, 0, 0));
        fc.drawRect(0, 0, fog.getWidth(), fog.getHeight(), dark);

        Paint clear = new Paint();
        clear.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));

        Path path = new Path();
        path.moveTo(world.player.x, world.player.y);

        for (int i = -60; i <= 60; i += 3) {
            float a = (float) Math.toRadians(world.player.angle + i);
            float x = world.player.x + (float) Math.cos(a) * distance;
            float y = world.player.y + (float) Math.sin(a) * distance;
            path.lineTo(x, y);
        }

        path.close();
        fc.drawPath(path, clear);

        c.drawBitmap(fog, 0, 0, null);
    }

    private void drawUI(Canvas c) {
    paint.setColor(Color.RED);
    c.drawRect(50, 50, 50 + (world.player.hp / world.player.maxHp) * 300, 80, paint);

    paint.setColor(Color.WHITE);
    paint.setTextSize(40);
    c.drawText("HP: " + (int)world.player.hp, 50, 120, paint);

    paint.setTextSize(40);
    c.drawText("Ammo: " + world.player.weapon.ammo + "/" + world.player.weapon.maxAmmo, 50, 170, paint);

    String wName = "SMG";
    if (world.player.weapon.type == 0) wName = "PISTOL";
    if (world.player.weapon.type == 2) wName = "SHOTGUN";

    c.drawText("Weapon: " + wName, 50, 220, paint);

    if (world.player.weapon.reloading) {
        c.drawText("RELOADING...", 50, 270, paint);
		}
	}

    private void drawGameOver(Canvas c) {
        paint.setColor(Color.WHITE);
        paint.setTextSize(80);
        c.drawText("YOU DIED", c.getWidth()/2f - 200, c.getHeight()/2f, paint);

        paint.setTextSize(40);
        c.drawText("Tap to restart", c.getWidth()/2f - 150, c.getHeight()/2f + 60, paint);
    }

    private void drawJoystick(Canvas c, Joystick j) {
        if (!j.active) return;

        paint.setColor(Color.GRAY);
        c.drawCircle(j.startX, j.startY, 80, paint);

        paint.setColor(Color.WHITE);
        c.drawCircle(j.x, j.y, 40, paint);
    }
}