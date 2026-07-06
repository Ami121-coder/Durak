package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Texture;

/* loaded from: classes.dex */
public interface PolygonBatch extends Batch {
    void draw(Texture texture, float[] fArr, int i4, int i5, short[] sArr, int i6, int i7);

    void draw(PolygonRegion polygonRegion, float f4, float f5);

    void draw(PolygonRegion polygonRegion, float f4, float f5, float f6, float f7);

    void draw(PolygonRegion polygonRegion, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12);
}
