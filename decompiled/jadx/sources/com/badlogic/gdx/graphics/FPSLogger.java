package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.TimeUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class FPSLogger {
    int bound;
    long startTime;

    public FPSLogger() {
        this(Integer.MAX_VALUE);
    }

    public FPSLogger(int i4) {
        this.bound = i4;
        this.startTime = TimeUtils.nanoTime();
    }

    public void log() {
        int framesPerSecond;
        long nanoTime = TimeUtils.nanoTime();
        if (nanoTime - this.startTime <= 1000000000 || (framesPerSecond = Gdx.graphics.getFramesPerSecond()) >= this.bound) {
            return;
        }
        Gdx.app.log(Application.s("ֶ"), Application.s("ֵ") + framesPerSecond);
        this.startTime = nanoTime;
    }

    public void setBound(int i4) {
        this.bound = i4;
        this.startTime = TimeUtils.nanoTime();
    }
}
