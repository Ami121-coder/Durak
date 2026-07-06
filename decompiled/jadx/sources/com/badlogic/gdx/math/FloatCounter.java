package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.Pool;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class FloatCounter implements Pool.Poolable {
    public float average;
    public int count;
    public float latest;
    public float max;
    public final WindowedMean mean;
    public float min;
    public float total;
    public float value;

    public FloatCounter(int i4) {
        this.mean = i4 > 1 ? new WindowedMean(i4) : null;
        reset();
    }

    public void put(float f4) {
        this.latest = f4;
        float f5 = this.total + f4;
        this.total = f5;
        int i4 = this.count + 1;
        this.count = i4;
        this.average = f5 / i4;
        WindowedMean windowedMean = this.mean;
        if (windowedMean != null) {
            windowedMean.addValue(f4);
            this.value = this.mean.getMean();
        } else {
            this.value = f4;
        }
        WindowedMean windowedMean2 = this.mean;
        if (windowedMean2 == null || windowedMean2.hasEnoughData()) {
            float f6 = this.value;
            if (f6 < this.min) {
                this.min = f6;
            }
            if (f6 > this.max) {
                this.max = f6;
            }
        }
    }

    @Override // com.badlogic.gdx.utils.Pool.Poolable
    public void reset() {
        this.count = 0;
        this.total = 0.0f;
        this.min = Float.MAX_VALUE;
        this.max = -3.4028235E38f;
        this.average = 0.0f;
        this.latest = 0.0f;
        this.value = 0.0f;
        WindowedMean windowedMean = this.mean;
        if (windowedMean != null) {
            windowedMean.clear();
        }
    }

    public String toString() {
        return Application.s("ૻ") + this.count + Application.s("ૼ") + this.total + Application.s("૽") + this.min + Application.s("૾") + this.max + Application.s("૿") + this.average + Application.s("\u0b00") + this.latest + Application.s("ଁ") + this.value + '}';
    }
}
