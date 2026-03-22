package com.bullet.surce.model;

public abstract class Entity {

    protected float x;
    protected float y;
    protected float speed;
    protected float radius;

    public Entity(float x, float y, float speed, float radius) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.radius = radius;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getSpeed() {
        return speed;
    }

    public float getRadius() {
        return radius;
    }

    public abstract void update(float deltaTime);

    public abstract void render(android.graphics.Canvas canvas);
}