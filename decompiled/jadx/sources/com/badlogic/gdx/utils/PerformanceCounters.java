package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class PerformanceCounters {
    private static final float nano2seconds = 1.0E-9f;
    private long lastTick = 0;
    public final Array<PerformanceCounter> counters = new Array<>();

    public PerformanceCounter add(String str) {
        PerformanceCounter performanceCounter = new PerformanceCounter(str);
        this.counters.add(performanceCounter);
        return performanceCounter;
    }

    public PerformanceCounter add(String str, int i4) {
        PerformanceCounter performanceCounter = new PerformanceCounter(str, i4);
        this.counters.add(performanceCounter);
        return performanceCounter;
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
        int i4 = 0;
        while (true) {
            Array<PerformanceCounter> array = this.counters;
            if (i4 >= array.size) {
                return;
            }
            array.get(i4).tick(f4);
            i4++;
        }
    }

    public StringBuilder toString(StringBuilder stringBuilder) {
        stringBuilder.setLength(0);
        for (int i4 = 0; i4 < this.counters.size; i4++) {
            if (i4 != 0) {
                stringBuilder.append(Application.s("ภ"));
            }
            this.counters.get(i4).toString(stringBuilder);
        }
        return stringBuilder;
    }
}
