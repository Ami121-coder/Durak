package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.ShortArray;

/* loaded from: classes.dex */
public class SphereShapeBuilder extends BaseShapeBuilder {
    private static final ShortArray tmpIndices = new ShortArray();
    private static final Matrix3 normalTransform = new Matrix3();

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, int i4, int i5) {
        build(meshPartBuilder, f4, f5, f6, i4, i5, 0.0f, 360.0f, 0.0f, 180.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, int i4, int i5, float f7, float f8, float f9, float f10) {
        build(meshPartBuilder, BaseShapeBuilder.matTmp1.idt(), f4, f5, f6, i4, i5, f7, f8, f9, f10);
    }

    @Deprecated
    public static void build(MeshPartBuilder meshPartBuilder, Matrix4 matrix4, float f4, float f5, float f6, int i4, int i5) {
        build(meshPartBuilder, matrix4, f4, f5, f6, i4, i5, 0.0f, 360.0f, 0.0f, 180.0f);
    }

    @Deprecated
    public static void build(MeshPartBuilder meshPartBuilder, Matrix4 matrix4, float f4, float f5, float f6, int i4, int i5, float f7, float f8, float f9, float f10) {
        float f11;
        float f12;
        float f13;
        int i6 = i4;
        int i7 = i5;
        boolean isEqual = MathUtils.isEqual(f9, 0.0f);
        boolean isEqual2 = MathUtils.isEqual(f10, 180.0f);
        float f14 = f4 * 0.5f;
        float f15 = f5 * 0.5f;
        float f16 = f6 * 0.5f;
        float f17 = f7 * 0.017453292f;
        float f18 = i6;
        float f19 = ((f8 - f7) * 0.017453292f) / f18;
        float f20 = f9 * 0.017453292f;
        float f21 = i7;
        float f22 = ((f10 - f9) * 0.017453292f) / f21;
        float f23 = 1.0f / f18;
        float f24 = 1.0f / f21;
        MeshPartBuilder.VertexInfo vertexInfo = BaseShapeBuilder.vertTmp3.set(null, null, null, null);
        vertexInfo.hasNormal = true;
        vertexInfo.hasPosition = true;
        vertexInfo.hasUV = true;
        normalTransform.set(matrix4);
        int i8 = i6 + 3;
        ShortArray shortArray = tmpIndices;
        shortArray.clear();
        shortArray.ensureCapacity(i6 * 2);
        shortArray.size = i8;
        int i9 = i6 + 1;
        meshPartBuilder.ensureVertices((i7 + 1) * i9);
        meshPartBuilder.ensureRectangleIndices(i6);
        int i10 = 0;
        int i11 = 0;
        while (i10 <= i7) {
            int i12 = i9;
            float f25 = i10;
            float f26 = f20 + (f22 * f25);
            float f27 = f25 * f24;
            float sin = MathUtils.sin(f26);
            float f28 = f22;
            float cos = MathUtils.cos(f26) * f15;
            float f29 = f24;
            int i13 = i11;
            float f30 = f15;
            int i14 = 0;
            while (i14 <= i6) {
                float f31 = i14;
                float f32 = f17 + (f19 * f31);
                if ((i10 == 0 && isEqual) || (i10 == i7 && isEqual2)) {
                    f12 = (f31 - 0.5f) * f23;
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                    f12 = f31 * f23;
                }
                float f33 = f11 - f12;
                float f34 = f17;
                float f35 = f14;
                float f36 = f19;
                vertexInfo.position.set(MathUtils.cos(f32) * f14 * sin, cos, MathUtils.sin(f32) * f16 * sin);
                vertexInfo.normal.set(vertexInfo.position).mul(normalTransform).nor();
                vertexInfo.position.mul(matrix4);
                vertexInfo.uv.set(f33, f27);
                ShortArray shortArray2 = tmpIndices;
                shortArray2.set(i13, meshPartBuilder.vertex(vertexInfo));
                int i15 = i13 + i8;
                if (i10 <= 0 || i14 <= 0) {
                    f13 = cos;
                } else if (i10 == 1 && isEqual) {
                    f13 = cos;
                    meshPartBuilder.triangle(shortArray2.get(i13), shortArray2.get((i15 - 1) % i8), shortArray2.get((i15 - i12) % i8));
                } else {
                    f13 = cos;
                    if (i10 == i7 && isEqual2) {
                        meshPartBuilder.triangle(shortArray2.get(i13), shortArray2.get((i15 - (i4 + 2)) % i8), shortArray2.get((i15 - i12) % i8));
                    } else {
                        meshPartBuilder.rect(shortArray2.get(i13), shortArray2.get((i15 - 1) % i8), shortArray2.get((i15 - (i4 + 2)) % i8), shortArray2.get((i15 - i12) % i8));
                    }
                }
                i13 = (i13 + 1) % shortArray2.size;
                i14++;
                f17 = f34;
                i6 = i4;
                i7 = i5;
                f19 = f36;
                f14 = f35;
                cos = f13;
            }
            i10++;
            f17 = f17;
            i6 = i4;
            i7 = i5;
            i9 = i12;
            f22 = f28;
            f15 = f30;
            i11 = i13;
            f24 = f29;
        }
    }
}
