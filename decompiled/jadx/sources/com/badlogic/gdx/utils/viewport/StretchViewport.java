package com.badlogic.gdx.utils.viewport;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.utils.Scaling;

/* loaded from: classes.dex */
public class StretchViewport extends ScalingViewport {
    public StretchViewport(float f4, float f5) {
        super(Scaling.stretch, f4, f5);
    }

    public StretchViewport(float f4, float f5, Camera camera) {
        super(Scaling.stretch, f4, f5, camera);
    }
}
