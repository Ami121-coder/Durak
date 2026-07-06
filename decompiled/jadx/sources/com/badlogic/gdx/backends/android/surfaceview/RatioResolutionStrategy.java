package com.badlogic.gdx.backends.android.surfaceview;

import android.view.View;
import com.badlogic.gdx.backends.android.surfaceview.ResolutionStrategy;

/* loaded from: classes.dex */
public class RatioResolutionStrategy implements ResolutionStrategy {
    private final float ratio;

    public RatioResolutionStrategy(float f4) {
        this.ratio = f4;
    }

    public RatioResolutionStrategy(float f4, float f5) {
        this.ratio = f4 / f5;
    }

    @Override // com.badlogic.gdx.backends.android.surfaceview.ResolutionStrategy
    public ResolutionStrategy.MeasuredDimension calcMeasures(int i4, int i5) {
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        float f4 = this.ratio;
        float f5 = size;
        float f6 = size2;
        if (f5 / f6 < f4) {
            size2 = Math.round(f5 / f4);
        } else {
            size = Math.round(f6 * f4);
        }
        return new ResolutionStrategy.MeasuredDimension(size, size2);
    }
}
