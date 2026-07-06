package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class EllipseShapeBuilder extends BaseShapeBuilder {
    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, int i4, float f8, float f9, float f10, float f11, float f12, float f13) {
        build(meshPartBuilder, f4, f5, f6, f7, i4, f8, f9, f10, f11, f12, f13, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, int i4, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        Vector3 vector3 = BaseShapeBuilder.tmpV1;
        vector3.set(f11, f12, f13).crs(0.0f, 0.0f, 1.0f);
        Vector3 vector32 = BaseShapeBuilder.tmpV2;
        vector32.set(f11, f12, f13).crs(0.0f, 1.0f, 0.0f);
        if (vector32.len2() > vector3.len2()) {
            vector3.set(vector32);
        }
        vector32.set(vector3.nor()).crs(f11, f12, f13).nor();
        build(meshPartBuilder, f4, f5, f6, f7, i4, f8, f9, f10, f11, f12, f13, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, f14, f15);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, int i4, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21) {
        Vector3 vector3;
        short s4;
        short s5;
        char c2;
        short s6;
        int i5 = i4;
        float f22 = f8;
        if (f6 <= 0.0f || f7 <= 0.0f) {
            meshPartBuilder.ensureVertices(i5 + 2);
            meshPartBuilder.ensureTriangleIndices(i5);
        } else if (f6 == f4 && f7 == f5) {
            int i6 = i5 + 1;
            meshPartBuilder.ensureVertices(i6);
            meshPartBuilder.ensureIndices(i6);
            if (meshPartBuilder.getPrimitiveType() != 1) {
                throw new GdxRuntimeException(Application.s("इ"));
            }
        } else {
            int i7 = i5 + 1;
            meshPartBuilder.ensureVertices(i7 * 2);
            meshPartBuilder.ensureRectangleIndices(i7);
        }
        float f23 = f20 * 0.017453292f;
        float f24 = ((f21 - f20) * 0.017453292f) / i5;
        Vector3 scl = BaseShapeBuilder.tmpV1.set(f14, f15, f16).scl(f4 * 0.5f);
        Vector3 scl2 = BaseShapeBuilder.tmpV2.set(f17, f18, f19).scl(f5 * 0.5f);
        Vector3 scl3 = BaseShapeBuilder.tmpV3.set(f14, f15, f16).scl(f6 * 0.5f);
        Vector3 scl4 = BaseShapeBuilder.tmpV4.set(f17, f18, f19).scl(f7 * 0.5f);
        MeshPartBuilder.VertexInfo vertexInfo = BaseShapeBuilder.vertTmp3.set(null, null, null, null);
        vertexInfo.hasNormal = true;
        vertexInfo.hasPosition = true;
        vertexInfo.hasUV = true;
        vertexInfo.uv.set(0.5f, 0.5f);
        vertexInfo.position.set(f22, f9, f10);
        vertexInfo.normal.set(f11, f12, f13);
        MeshPartBuilder.VertexInfo vertexInfo2 = BaseShapeBuilder.vertTmp4.set(null, null, null, null);
        vertexInfo2.hasNormal = true;
        vertexInfo2.hasPosition = true;
        vertexInfo2.hasUV = true;
        vertexInfo2.uv.set(0.5f, 0.5f);
        vertexInfo2.position.set(f22, f9, f10);
        vertexInfo2.normal.set(f11, f12, f13);
        short vertex = meshPartBuilder.vertex(vertexInfo2);
        float f25 = (f6 / f4) * 0.5f;
        float f26 = (f7 / f5) * 0.5f;
        int i8 = 0;
        short s7 = 0;
        short s8 = 0;
        short s9 = 0;
        while (i8 <= i5) {
            float f27 = f23 + (i8 * f24);
            float cos = MathUtils.cos(f27);
            float sin = MathUtils.sin(f27);
            short s10 = vertex;
            float f28 = f26;
            float f29 = f25;
            Vector3 vector32 = scl4;
            vertexInfo2.position.set(f22, f9, f10).add((scl.f8840x * cos) + (scl2.f8840x * sin), (scl.f8841y * cos) + (scl2.f8841y * sin), (scl.f8842z * cos) + (scl2.f8842z * sin));
            vertexInfo2.uv.set((cos * 0.5f) + 0.5f, (sin * 0.5f) + 0.5f);
            short vertex2 = meshPartBuilder.vertex(vertexInfo2);
            if (f6 <= 0.0f || f7 <= 0.0f) {
                vector3 = vector32;
                s4 = s8;
                s5 = s9;
                c2 = 0;
                s6 = s10;
                if (i8 != 0) {
                    meshPartBuilder.triangle(vertex2, s7, s6);
                }
            } else if (f6 == f4 && f7 == f5) {
                if (i8 != 0) {
                    meshPartBuilder.line(vertex2, s7);
                }
                s6 = s10;
                vector3 = vector32;
                s4 = s8;
                s5 = s9;
                c2 = 0;
            } else {
                vector3 = vector32;
                vertexInfo.position.set(f22, f9, f10).add((scl3.f8840x * cos) + (vector3.f8840x * sin), (scl3.f8841y * cos) + (vector3.f8841y * sin), (scl3.f8842z * cos) + (vector3.f8842z * sin));
                c2 = 0;
                vertexInfo.uv.set((f29 * cos) + 0.5f, (f28 * sin) + 0.5f);
                short vertex3 = meshPartBuilder.vertex(vertexInfo);
                if (i8 != 0) {
                    meshPartBuilder.rect(vertex3, vertex2, s9, s8);
                }
                s9 = vertex2;
                s8 = vertex3;
                s6 = s10;
                i8++;
                f25 = f29;
                s7 = vertex2;
                scl4 = vector3;
                i5 = i4;
                f26 = f28;
                vertex = s6;
                f22 = f8;
            }
            s8 = s4;
            s9 = s5;
            i8++;
            f25 = f29;
            s7 = vertex2;
            scl4 = vector3;
            i5 = i4;
            f26 = f28;
            vertex = s6;
            f22 = f8;
        }
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, int i4, Vector3 vector3, Vector3 vector32) {
        build(meshPartBuilder, f4, f5, f6, f7, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11) {
        build(meshPartBuilder, f4, f5, i4, f6, f7, f8, f9, f10, f11, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        build(meshPartBuilder, f4, f5, 0.0f, 0.0f, i4, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        build(meshPartBuilder, f4, f5, i4, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        build(meshPartBuilder, f4, f5, 0.0f, 0.0f, i4, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, Vector3 vector3, Vector3 vector32) {
        build(meshPartBuilder, f4, f5, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, Vector3 vector3, Vector3 vector32, float f6, float f7) {
        build(meshPartBuilder, f4, f5, 0.0f, 0.0f, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, f6, f7);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        build(meshPartBuilder, f4, f5, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, vector33.f8840x, vector33.f8841y, vector33.f8842z, vector34.f8840x, vector34.f8841y, vector34.f8842z);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, float f6, float f7) {
        build(meshPartBuilder, f4, f5, 0.0f, 0.0f, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, vector33.f8840x, vector33.f8841y, vector33.f8842z, vector34.f8840x, vector34.f8841y, vector34.f8842z, f6, f7);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10) {
        build(meshPartBuilder, f4, i4, f5, f6, f7, f8, f9, f10, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        float f13 = f4 * 2.0f;
        build(meshPartBuilder, f13, f13, i4, f5, f6, f7, f8, f9, f10, f11, f12);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        build(meshPartBuilder, f4, i4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, 0.0f, 360.0f);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        float f19 = f4 * 2.0f;
        build(meshPartBuilder, f19, f19, 0.0f, 0.0f, i4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, Vector3 vector3, Vector3 vector32) {
        build(meshPartBuilder, f4, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, Vector3 vector3, Vector3 vector32, float f5, float f6) {
        build(meshPartBuilder, f4, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, f5, f6);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        build(meshPartBuilder, f4, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, vector33.f8840x, vector33.f8841y, vector33.f8842z, vector34.f8840x, vector34.f8841y, vector34.f8842z);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, float f5, float f6) {
        build(meshPartBuilder, f4, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, vector33.f8840x, vector33.f8841y, vector33.f8842z, vector34.f8840x, vector34.f8841y, vector34.f8842z, f5, f6);
    }
}
