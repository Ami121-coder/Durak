package com.badlogic.gdx.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.FloatCounter;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class PerformanceCounter {
    private static final float nano2seconds = 1.0E-9f;
    public float current;
    private long lastTick;
    public final FloatCounter load;
    public final String name;
    private long startTime;
    public final FloatCounter time;
    public boolean valid;

    public PerformanceCounter(String str) {
        this(str, 5);
    }

    public PerformanceCounter(String str, int i4) {
        this.startTime = 0L;
        this.lastTick = 0L;
        this.current = 0.0f;
        this.valid = false;
        this.name = str;
        this.time = new FloatCounter(i4);
        this.load = new FloatCounter(1);
    }

    public void reset() {
        this.time.reset();
        this.load.reset();
        this.startTime = 0L;
        this.lastTick = 0L;
        this.current = 0.0f;
        this.valid = false;
    }

    public void start() {
        this.startTime = TimeUtils.nanoTime();
        this.valid = false;
    }

    public void stop() {
        if (this.startTime > 0) {
            this.current += ((float) (TimeUtils.nanoTime() - this.startTime)) * 1.0E-9f;
            this.startTime = 0L;
            this.valid = true;
        }
    }

    public void tick() {
        long nanoTime = TimeUtils.nanoTime();
        long j2 = this.lastTick;
        if (j2 > 0) {
            tick(((float) (nanoTime - j2)) * 1.0E-9f);
        }
        this.lastTick = nanoTime;
    }

    public void tick(float f4) {
        if (!this.valid) {
            Gdx.app.error(Application.s("ป"), Application.s("ผ"));
            return;
        }
        this.time.put(this.current);
        float f5 = f4 == 0.0f ? 0.0f : this.current / f4;
        FloatCounter floatCounter = this.load;
        if (f4 <= 1.0f) {
            f5 = (f5 * f4) + ((1.0f - f4) * floatCounter.latest);
        }
        floatCounter.put(f5);
        this.current = 0.0f;
        this.valid = false;
    }

    public StringBuilder toString(StringBuilder stringBuilder) {
        stringBuilder.append(this.name).append(Application.s("ฝ")).append(this.time.value).append(Application.s("พ")).append(this.load.value).append(Application.s("ฟ"));
        return stringBuilder;
    }

    public String toString() {
        return toString(new StringBuilder()).toString();
    }
}
