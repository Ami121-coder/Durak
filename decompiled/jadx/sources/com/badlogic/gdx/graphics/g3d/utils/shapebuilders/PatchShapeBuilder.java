package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class PatchShapeBuilder extends BaseShapeBuilder {
    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i4, int i5) {
        build(meshPartBuilder, BaseShapeBuilder.vertTmp1.set(null).setPos(f4, f5, f6).setNor(f16, f17, f18).setUV(0.0f, 1.0f), BaseShapeBuilder.vertTmp2.set(null).setPos(f7, f8, f9).setNor(f16, f17, f18).setUV(1.0f, 1.0f), BaseShapeBuilder.vertTmp3.set(null).setPos(f10, f11, f12).setNor(f16, f17, f18).setUV(1.0f, 0.0f), BaseShapeBuilder.vertTmp4.set(null).setPos(f13, f14, f15).setNor(f16, f17, f18).setUV(0.0f, 0.0f), i4, i5);
    }

    public static void build(MeshPartBuilder meshPartBuilder, MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2, MeshPartBuilder.VertexInfo vertexInfo3, MeshPartBuilder.VertexInfo vertexInfo4, int i4, int i5) {
        if (i4 < 1 || i5 < 1) {
            throw new GdxRuntimeException(Application.s("ई") + i4 + Application.s("उ") + i5);
        }
        meshPartBuilder.ensureVertices((i5 + 1) * (i4 + 1));
        meshPartBuilder.ensureRectangleIndices(i5 * i4);
        for (int i6 = 0; i6 <= i4; i6++) {
            float f4 = i6 / i4;
            BaseShapeBuilder.vertTmp5.set(vertexInfo).lerp(vertexInfo2, f4);
            BaseShapeBuilder.vertTmp6.set(vertexInfo4).lerp(vertexInfo3, f4);
            for (int i7 = 0; i7 <= i5; i7++) {
                short vertex = meshPartBuilder.vertex(BaseShapeBuilder.vertTmp7.set(BaseShapeBuilder.vertTmp5).lerp(BaseShapeBuilder.vertTmp6, i7 / i5));
                if (i6 > 0 && i7 > 0) {
                    int i8 = vertex - i5;
                    meshPartBuilder.rect((short) (i8 - 2), (short) (vertex - 1), vertex, (short) (i8 - 1));
                }
            }
        }
    }

    public static void build(MeshPartBuilder meshPartBuilder, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, Vector3 vector35, int i4, int i5) {
        build(meshPartBuilder, BaseShapeBuilder.vertTmp1.set(vector3, vector35, null, null).setUV(0.0f, 1.0f), BaseShapeBuilder.vertTmp2.set(vector32, vector35, null, null).setUV(1.0f, 1.0f), BaseShapeBuilder.vertTmp3.set(vector33, vector35, null, null).setUV(1.0f, 0.0f), BaseShapeBuilder.vertTmp4.set(vector34, vector35, null, null).setUV(0.0f, 0.0f), i4, i5);
    }
}
