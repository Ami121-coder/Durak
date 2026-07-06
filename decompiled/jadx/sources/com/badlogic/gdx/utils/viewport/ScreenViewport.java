package com.badlogic.gdx.utils.viewport;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;

/* loaded from: classes.dex */
public class ScreenViewport extends Viewport {
    private float unitsPerPixel;

    public ScreenViewport() {
        this(new OrthographicCamera());
    }

    public ScreenViewport(Camera camera) {
        this.unitsPerPixel = 1.0f;
        setCamera(camera);
    }

    public float getUnitsPerPixel() {
        return this.unitsPerPixel;
    }

    public void setUnitsPerPixel(float f4) {
        this.unitsPerPixel = f4;
    }

    @Override // com.badlogic.gdx.utils.viewport.Viewport
    public void update(int i4, int i5, boolean z4) {
        setScreenBounds(0, 0, i4, i5);
        float f4 = this.unitsPerPixel;
        setWorldSize(i4 * f4, i5 * f4);
        apply(z4);
    }
}
