package com.bullet.surce.engine;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.MotionEvent;
import android.graphics.Canvas;

import com.bullet.surce.world.GameWorld;
import com.bullet.surce.input.Joystick;

public class GameEngine extends SurfaceView implements Runnable {

    private Thread thread;
    private boolean running = false;
    private SurfaceHolder holder;

    private GameWorld world;
    private Renderer renderer;
    private Joystick joystick;

    public GameEngine(Context context) {
        super(context);
        holder = getHolder();
        world = new GameWorld(context);
        renderer = new Renderer(world);
        joystick = new Joystick();
    }

    @Override
    public void run() {
        while (running) {
            if (!holder.getSurface().isValid()) continue;

            world.update(joystick);

            Canvas canvas = holder.lockCanvas();
            renderer.render(canvas, joystick);
            holder.unlockCanvasAndPost(canvas);

            try { Thread.sleep(16); } catch (Exception e) {}
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {

        if (!world.player.alive) {
            if (e.getAction() == MotionEvent.ACTION_DOWN) {
                world.restart();
            }
            return true;
        }

        joystick.onTouch(e);
        return true;
    }

    public void resume() {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    public void pause() {
        running = false;
        try { thread.join(); } catch (Exception e) {}
    }
}