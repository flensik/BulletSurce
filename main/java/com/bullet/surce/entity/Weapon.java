package com.bullet.surce.entity;

public class Weapon {

    public int type;

    public float damage;
    public int ammo;
    public int maxAmmo;
    public long fireRate;
    public long reloadTime;
    public float spread;
    public int pellets;

    public long lastShot = 0;
    public boolean reloading = false;
    public long reloadStart = 0;

    public static final int PISTOL = 0;
    public static final int SMG = 1;
    public static final int SHOTGUN = 2;

    public Weapon(int type) {
        this.type = type;

        if (type == PISTOL) {
            damage = 25;
            maxAmmo = 12;
            ammo = 12;
            fireRate = 400;
            reloadTime = 1200;
            spread = 5;
            pellets = 1;
        }

        if (type == SMG) {
            damage = 12;
            maxAmmo = 30;
            ammo = 30;
            fireRate = 100;
            reloadTime = 1500;
            spread = 12;
            pellets = 1;
        }

        if (type == SHOTGUN) {
            damage = 10;
            maxAmmo = 6;
            ammo = 6;
            fireRate = 800;
            reloadTime = 1800;
            spread = 25;
            pellets = 6;
        }
    }
}