package com.bullet.surce.entity;

public class Player {
    public float x, y;
    public float hp = 100;
    public float maxHp = 100;
    public float angle = 0;
    public boolean alive = true;

    public Weapon weapon;

    public Player(float x, float y) {
        this.x = x;
        this.y = y;
        weapon = new Weapon(Weapon.SMG);
    }
}