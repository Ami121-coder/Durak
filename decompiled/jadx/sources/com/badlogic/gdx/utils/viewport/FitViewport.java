package com.badlogic.gdx.utils.viewport;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.utils.Scaling;

/* loaded from: classes.dex */
public class FitViewport extends ScalingViewport {
    public FitViewport(float f4, float f5) {
        super(Scaling.fit, f4, f5);
    }

    public FitViewport(float f4, float f5, Camera camera) {
        super(Scaling.fit, f4, f5, camera);
    }
}
