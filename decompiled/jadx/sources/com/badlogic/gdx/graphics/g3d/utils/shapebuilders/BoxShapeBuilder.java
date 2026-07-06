package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;

/* loaded from: classes.dex */
public class BoxShapeBuilder extends BaseShapeBuilder {
    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6) {
        build(meshPartBuilder, 0.0f, 0.0f, 0.0f, f4, f5, f6);
    }

    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f7 * 0.5f;
        float f11 = f8 * 0.5f;
        float f12 = 0.5f * f9;
        float f13 = f4 - f10;
        float f14 = f5 - f11;
        float f15 = f6 - f12;
        float f16 = f4 + f10;
        float f17 = f5 + f11;
        float f18 = f6 + f12;
        build(meshPartBuilder, BaseShapeBuilder.obtainV3().set(f13, f14, f15), BaseShapeBuilder.obtainV3().set(f13, f17, f15), BaseShapeBuilder.obtainV3().set(f16, f14, f15), BaseShapeBuilder.obtainV3().set(f16, f17, f15), BaseShapeBuilder.obtainV3().set(f13, f14, f18), BaseShapeBuilder.obtainV3().set(f13, f17, f18), BaseShapeBuilder.obtainV3().set(f16, f14, f18), BaseShapeBuilder.obtainV3().set(f16, f17, f18));
        BaseShapeBuilder.freeAll();
    }

    public static void build(MeshPartBuilder meshPartBuilder, MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2, MeshPartBuilder.VertexInfo vertexInfo3, MeshPartBuilder.VertexInfo vertexInfo4, MeshPartBuilder.VertexInfo vertexInfo5, MeshPartBuilder.VertexInfo vertexInfo6, MeshPartBuilder.VertexInfo vertexInfo7, MeshPartBuilder.VertexInfo vertexInfo8) {
        meshPartBuilder.ensureVertices(8);
        short vertex = meshPartBuilder.vertex(vertexInfo);
        short vertex2 = meshPartBuilder.vertex(vertexInfo3);
        short vertex3 = meshPartBuilder.vertex(vertexInfo4);
        short vertex4 = meshPartBuilder.vertex(vertexInfo2);
        short vertex5 = meshPartBuilder.vertex(vertexInfo5);
        short vertex6 = meshPartBuilder.vertex(vertexInfo7);
        short vertex7 = meshPartBuilder.vertex(vertexInfo8);
        short vertex8 = meshPartBuilder.vertex(vertexInfo6);
        int primitiveType = meshPartBuilder.getPrimitiveType();
        if (primitiveType == 1) {
            meshPartBuilder.ensureIndices(24);
            meshPartBuilder.rect(vertex, vertex2, vertex3, vertex4);
            meshPartBuilder.rect(vertex6, vertex5, vertex8, vertex7);
            meshPartBuilder.index(vertex, vertex5, vertex4, vertex8, vertex3, vertex7, vertex2, vertex6);
            return;
        }
        if (primitiveType == 0) {
            meshPartBuilder.ensureRectangleIndices(2);
            meshPartBuilder.rect(vertex, vertex2, vertex3, vertex4);
            meshPartBuilder.rect(vertex6, vertex5, vertex8, vertex7);
            return;
        }
        meshPartBuilder.ensureRectangleIndices(6);
        meshPartBuilder.rect(vertex, vertex2, vertex3, vertex4);
        meshPartBuilder.rect(vertex6, vertex5, vertex8, vertex7);
        meshPartBuilder.rect(vertex, vertex4, vertex8, vertex5);
        meshPartBuilder.rect(vertex6, vertex7, vertex3, vertex2);
        meshPartBuilder.rect(vertex6, vertex2, vertex, vertex5);
        meshPartBuilder.rect(vertex3, vertex7, vertex8, vertex4);
    }

    public static void build(MeshPartBuilder meshPartBuilder, Matrix4 matrix4) {
        build(meshPartBuilder, BaseShapeBuilder.obtainV3().set(-0.5f, -0.5f, -0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(-0.5f, 0.5f, -0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(0.5f, -0.5f, -0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(0.5f, 0.5f, -0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(-0.5f, -0.5f, 0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(-0.5f, 0.5f, 0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(0.5f, -0.5f, 0.5f).mul(matrix4), BaseShapeBuilder.obtainV3().set(0.5f, 0.5f, 0.5f).mul(matrix4));
        BaseShapeBuilder.freeAll();
    }

    public static void build(MeshPartBuilder meshPartBuilder, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, Vector3 vector35, Vector3 vector36, Vector3 vector37, Vector3 vector38) {
        if ((meshPartBuilder.getAttributes().getMask() & 408) == 0) {
            build(meshPartBuilder, BaseShapeBuilder.vertTmp1.set(vector3, null, null, null), BaseShapeBuilder.vertTmp2.set(vector32, null, null, null), BaseShapeBuilder.vertTmp3.set(vector33, null, null, null), BaseShapeBuilder.vertTmp4.set(vector34, null, null, null), BaseShapeBuilder.vertTmp5.set(vector35, null, null, null), BaseShapeBuilder.vertTmp6.set(vector36, null, null, null), BaseShapeBuilder.vertTmp7.set(vector37, null, null, null), BaseShapeBuilder.vertTmp8.set(vector38, null, null, null));
            return;
        }
        meshPartBuilder.ensureVertices(24);
        meshPartBuilder.ensureRectangleIndices(6);
        Vector3 vector39 = BaseShapeBuilder.tmpV1;
        Vector3 lerp = vector39.set(vector3).lerp(vector34, 0.5f);
        Vector3 vector310 = BaseShapeBuilder.tmpV2;
        Vector3 nor = lerp.sub(vector310.set(vector35).lerp(vector38, 0.5f)).nor();
        meshPartBuilder.rect(vector3, vector32, vector34, vector33, nor);
        meshPartBuilder.rect(vector36, vector35, vector37, vector38, nor.scl(-1.0f));
        Vector3 nor2 = vector39.set(vector3).lerp(vector37, 0.5f).sub(vector310.set(vector32).lerp(vector38, 0.5f)).nor();
        meshPartBuilder.rect(vector35, vector3, vector33, vector37, nor2);
        meshPartBuilder.rect(vector32, vector36, vector38, vector34, nor2.scl(-1.0f));
        Vector3 nor3 = vector39.set(vector3).lerp(vector36, 0.5f).sub(vector310.set(vector33).lerp(vector38, 0.5f)).nor();
        meshPartBuilder.rect(vector35, vector36, vector32, vector3, nor3);
        meshPartBuilder.rect(vector33, vector34, vector38, vector37, nor3.scl(-1.0f));
    }

    public static void build(MeshPartBuilder meshPartBuilder, BoundingBox boundingBox) {
        meshPartBuilder.box(boundingBox.getCorner000(BaseShapeBuilder.obtainV3()), boundingBox.getCorner010(BaseShapeBuilder.obtainV3()), boundingBox.getCorner100(BaseShapeBuilder.obtainV3()), boundingBox.getCorner110(BaseShapeBuilder.obtainV3()), boundingBox.getCorner001(BaseShapeBuilder.obtainV3()), boundingBox.getCorner011(BaseShapeBuilder.obtainV3()), boundingBox.getCorner101(BaseShapeBuilder.obtainV3()), boundingBox.getCorner111(BaseShapeBuilder.obtainV3()));
        BaseShapeBuilder.freeAll();
    }
}
