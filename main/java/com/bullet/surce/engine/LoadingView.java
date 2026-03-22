package com.bullet.surce.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bullet.surce.R;

public class LoadingView extends SurfaceView implements Runnable {

    private Thread thread;
    private boolean isRunning = false;
    private SurfaceHolder holder;
    private Paint paint;
    private Bitmap playerSprite;
    private int angle = 0;
    private int progress = 0;

    public LoadingView(Context context) {
        super(context);
        holder = getHolder();
        paint = new Paint();
        paint.setAntiAlias(true);
        playerSprite = BitmapFactory.decodeResource(getResources(), R.drawable.player);
    }

    @Override
    public void run() {
        while (isRunning) {
            if (!holder.getSurface().isValid()) continue;
            Canvas canvas = holder.lockCanvas();
            canvas.drawColor(Color.BLACK);
            int cx = canvas.getWidth() / 2;
            int cy = canvas.getHeight() / 2;
            canvas.save();
            canvas.rotate(angle, cx, cy);
            canvas.drawBitmap(playerSprite, cx - playerSprite.getWidth() / 2f, cy - playerSprite.getHeight() / 2f, paint);
            canvas.restore();
            paint.setColor(Color.WHITE);
            paint.setTextSize(50);
            canvas.drawText("Loading " + progress + "%", cx - 100, cy + 200, paint);
            holder.unlockCanvasAndPost(canvas);
            angle += 5;
            progress += 1;
            if (progress > 100) progress = 100;
            try { Thread.sleep(50); } catch (InterruptedException e) {}
        }
    }

    public void startLoading() {
        isRunning = true;
        thread = new Thread(this);
        thread.start();
    }

    public void stopLoading() {
        isRunning = false;
        try { if (thread != null) thread.join(); } catch (InterruptedException e) {}
    }
}