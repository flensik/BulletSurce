package com.bullet.surce.entity;

public class Enemy {
    public float x, y;
    public float hp = 50;
    public boolean alive = true;

    public Enemy(float x, float y) {
        this.x = x;
        this.y = y;
    }
}