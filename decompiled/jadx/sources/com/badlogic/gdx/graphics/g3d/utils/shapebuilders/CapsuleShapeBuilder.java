package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class CapsuleShapeBuilder extends BaseShapeBuilder {
    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4) {
        float f6 = 2.0f * f4;
        if (f5 < f6) {
            throw new GdxRuntimeException(Application.s("आ"));
        }
        float f7 = f5 - f6;
        CylinderShapeBuilder.build(meshPartBuilder, f6, f7, f6, i4, 0.0f, 360.0f, false);
        Matrix4 matrix4 = BaseShapeBuilder.matTmp1;
        SphereShapeBuilder.build(meshPartBuilder, matrix4.setToTranslation(0.0f, 0.5f * f7, 0.0f), f6, f6, f6, i4, i4, 0.0f, 360.0f, 0.0f, 90.0f);
        SphereShapeBuilder.build(meshPartBuilder, matrix4.setToTranslation(0.0f, f7 * (-0.5f), 0.0f), f6, f6, f6, i4, i4, 0.0f, 360.0f, 90.0f, 180.0f);
    }
}
