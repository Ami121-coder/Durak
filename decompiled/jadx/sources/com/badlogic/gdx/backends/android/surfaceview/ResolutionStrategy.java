package com.badlogic.gdx.backends.android.surfaceview;

/* loaded from: classes.dex */
public interface ResolutionStrategy {

    /* loaded from: classes.dex */
    public static class MeasuredDimension {
        public final int height;
        public final int width;

        public MeasuredDimension(int i4, int i5) {
            this.width = i4;
            this.height = i5;
        }
    }

    MeasuredDimension calcMeasures(int i4, int i5);
}
