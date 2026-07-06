package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.MathUtils;

/* loaded from: classes.dex */
public class ConeShapeBuilder extends BaseShapeBuilder {
    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, int i4) {
        build(meshPartBuilder, f4, f5, f6, i4, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, int i4, float f7, float f8) {
        build(meshPartBuilder, f4, f5, f6, i4, f7, f8, true);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, int i4, float f7, float f8, boolean z4) {
        meshPartBuilder.ensureVertices(i4 + 2);
        meshPartBuilder.ensureTriangleIndices(i4);
        float f9 = f4 * 0.5f;
        float f10 = f5 * 0.5f;
        float f11 = f6 * 0.5f;
        float f12 = f7 * 0.017453292f;
        float f13 = i4;
        float f14 = ((f8 - f7) * 0.017453292f) / f13;
        float f15 = 1.0f;
        float f16 = 1.0f / f13;
        MeshPartBuilder.VertexInfo vertexInfo = BaseShapeBuilder.vertTmp3.set(null, null, null, null);
        vertexInfo.hasNormal = true;
        vertexInfo.hasPosition = true;
        vertexInfo.hasUV = true;
        short vertex = meshPartBuilder.vertex(BaseShapeBuilder.vertTmp4.set(null, null, null, null).setPos(0.0f, f10, 0.0f).setNor(0.0f, 1.0f, 0.0f).setUV(0.5f, 0.0f));
        int i5 = 0;
        short s4 = 0;
        while (i5 <= i4) {
            float f17 = i5;
            float f18 = (f14 * f17) + f12;
            float f19 = f9;
            vertexInfo.position.set(MathUtils.cos(f18) * f9, 0.0f, MathUtils.sin(f18) * f11);
            vertexInfo.normal.set(vertexInfo.position).nor();
            vertexInfo.position.f8841y = -f10;
            vertexInfo.uv.set(f15 - (f17 * f16), 1.0f);
            short vertex2 = meshPartBuilder.vertex(vertexInfo);
            if (i5 != 0) {
                meshPartBuilder.triangle(vertex, vertex2, s4);
            }
            i5++;
            s4 = vertex2;
            f15 = 1.0f;
            f9 = f19;
        }
        if (z4) {
            EllipseShapeBuilder.build(meshPartBuilder, f4, f6, 0.0f, 0.0f, i4, 0.0f, -f10, 0.0f, 0.0f, -1.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 180.0f - f8, 180.0f - f7);
        }
    }
}
