package com.sakib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;

import java.util.Random;

public class SnowView extends View {
    private final Bitmap snowflake;
    private final int NUM_SNOWFLAKES = 50;
    private final float[] x, y, speed;
    private final Random random = new Random();
    private final Handler handler = new Handler();
    private final Runnable updater = this::invalidate;

    public SnowView(Context context) {
        super(context);
        snowflake = BitmapFactory.decodeResource(context.getResources(), R.drawable.snowflake);
        x = new float[NUM_SNOWFLAKES];
        y = new float[NUM_SNOWFLAKES];
        speed = new float[NUM_SNOWFLAKES];
        for (int i = 0; i < NUM_SNOWFLAKES; i++) {
            resetSnowflake(i);
        }
        handler.postDelayed(updater, 30);
    }

    private void resetSnowflake(int i) {
        x[i] = random.nextInt(800); // width estimate
        y[i] = -random.nextInt(800);
        speed[i] = 2 + random.nextFloat() * 3;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        for (int i = 0; i < NUM_SNOWFLAKES; i++) {
            canvas.drawBitmap(snowflake, x[i], y[i], paint);
            y[i] += speed[i];
            if (y[i] > getHeight()) {
                resetSnowflake(i);
            }
        }
        handler.postDelayed(updater, 30);
    }
}
