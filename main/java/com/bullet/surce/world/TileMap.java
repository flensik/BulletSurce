package com.bullet.surce.world;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

public class TileMap {

    public int[][] map = {
            {1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,0,0,0,0,0,1},
            {1,0,1,1,0,0,1,1,0,1},
            {1,0,0,1,0,0,1,0,0,1},
            {1,0,0,0,0,0,0,0,0,1},
            {1,0,1,0,0,0,1,0,0,1},
            {1,0,1,0,0,0,1,0,0,1},
            {1,0,0,0,1,1,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,1},
    };

    public int tileSize = 120;

    private Paint paint = new Paint();

    public void draw(Canvas c) {
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[0].length; x++) {

                if (map[y][x] == 1) {
                    paint.setColor(Color.GRAY);
                    c.drawRect(
                            x * tileSize,
                            y * tileSize,
                            (x + 1) * tileSize,
                            (y + 1) * tileSize,
                            paint
                    );
                }
            }
        }
    }

    public boolean isWall(float x, float y) {
        int tx = (int)(x / tileSize);
        int ty = (int)(y / tileSize);

        if (tx < 0 || ty < 0 || tx >= map[0].length || ty >= map.length) return true;

        return map[ty][tx] == 1;
    }
}