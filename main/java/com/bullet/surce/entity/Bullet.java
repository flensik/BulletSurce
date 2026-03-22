package com.bullet.surce.entity;

public class Bullet {
    public float x, y, dx, dy;
    public float damage = 10;

    public Bullet(float x, float y, float dx, float dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }
}