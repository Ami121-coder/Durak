package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;

import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public class ArrowShapeBuilder extends BaseShapeBuilder {
    public static void build(MeshPartBuilder meshPartBuilder, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i4) {
        Vector3 vector3 = BaseShapeBuilder.obtainV3().set(f4, f5, f6);
        Vector3 vector32 = BaseShapeBuilder.obtainV3().set(f7, f8, f9);
        float dst = vector3.dst(vector32);
        float f12 = dst * f10;
        float sqrt = ((float) (f12 * Math.sqrt(0.3333333432674408d))) * 2.0f;
        float f13 = dst - f12;
        float f14 = sqrt * f11;
        Vector3 nor = BaseShapeBuilder.obtainV3().set(vector32).sub(vector3).nor();
        Vector3 crs = BaseShapeBuilder.obtainV3().set(nor).crs(Vector3.Z);
        if (crs.isZero()) {
            crs.set(Vector3.X);
        }
        crs.crs(nor).nor();
        Vector3 nor2 = BaseShapeBuilder.obtainV3().set(nor).crs(crs).nor();
        Vector3 nor3 = BaseShapeBuilder.obtainV3().set(vector32).sub(vector3).nor();
        Matrix4 vertexTransform = meshPartBuilder.getVertexTransform(BaseShapeBuilder.obtainM4());
        Matrix4 obtainM4 = BaseShapeBuilder.obtainM4();
        float[] fArr = obtainM4.val;
        fArr[0] = nor2.f8840x;
        fArr[4] = nor.f8840x;
        fArr[8] = crs.f8840x;
        fArr[1] = nor2.f8841y;
        fArr[5] = nor.f8841y;
        fArr[9] = crs.f8841y;
        fArr[2] = nor2.f8842z;
        fArr[6] = nor.f8842z;
        fArr[10] = crs.f8842z;
        Matrix4 obtainM42 = BaseShapeBuilder.obtainM4();
        obtainM4.setTranslation(BaseShapeBuilder.obtainV3().set(nor3).scl(f13 / 2.0f).add(f4, f5, f6));
        meshPartBuilder.setVertexTransform(obtainM42.set(obtainM4).mul(vertexTransform));
        CylinderShapeBuilder.build(meshPartBuilder, f14, f13, f14, i4);
        obtainM4.setTranslation(BaseShapeBuilder.obtainV3().set(nor3).scl(f13).add(f4, f5, f6));
        meshPartBuilder.setVertexTransform(obtainM42.set(obtainM4).mul(vertexTransform));
        ConeShapeBuilder.build(meshPartBuilder, sqrt, f12, sqrt, i4);
        meshPartBuilder.setVertexTransform(vertexTransform);
        BaseShapeBuilder.freeAll();
    }
}
