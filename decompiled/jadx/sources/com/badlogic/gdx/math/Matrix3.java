package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Matrix3 implements Serializable {
    public static final int M00 = 0;
    public static final int M01 = 3;
    public static final int M02 = 6;
    public static final int M10 = 1;
    public static final int M11 = 4;
    public static final int M12 = 7;
    public static final int M20 = 2;
    public static final int M21 = 5;
    public static final int M22 = 8;
    private static final long serialVersionUID = 7907569533774959788L;
    private float[] tmp;
    public float[] val;

    public Matrix3() {
        this.val = new float[9];
        float[] fArr = new float[9];
        this.tmp = fArr;
        fArr[8] = 1.0f;
        idt();
    }

    public Matrix3(Matrix3 matrix3) {
        this.val = new float[9];
        float[] fArr = new float[9];
        this.tmp = fArr;
        fArr[8] = 1.0f;
        set(matrix3);
    }

    public Matrix3(float[] fArr) {
        this.val = new float[9];
        float[] fArr2 = new float[9];
        this.tmp = fArr2;
        fArr2[8] = 1.0f;
        set(fArr);
    }

    private static void mul(float[] fArr, float[] fArr2) {
        float f4 = fArr[0];
        float f5 = fArr2[0];
        float f6 = fArr[3];
        float f7 = fArr2[1];
        float f8 = fArr[6];
        float f9 = fArr2[2];
        float f10 = (f4 * f5) + (f6 * f7) + (f8 * f9);
        float f11 = fArr2[3];
        float f12 = fArr2[4];
        float f13 = fArr2[5];
        float f14 = (f4 * f11) + (f6 * f12) + (f8 * f13);
        float f15 = fArr2[6];
        float f16 = fArr2[7];
        float f17 = fArr2[8];
        float f18 = (f4 * f15) + (f6 * f16) + (f8 * f17);
        float f19 = fArr[1];
        float f20 = fArr[4];
        float f21 = fArr[7];
        float f22 = (f19 * f5) + (f20 * f7) + (f21 * f9);
        float f23 = (f19 * f11) + (f20 * f12) + (f21 * f13);
        float f24 = (f19 * f15) + (f20 * f16) + (f21 * f17);
        float f25 = fArr[2];
        float f26 = fArr[5];
        float f27 = (f5 * f25) + (f7 * f26);
        float f28 = fArr[8];
        fArr[0] = f10;
        fArr[1] = f22;
        fArr[2] = f27 + (f9 * f28);
        fArr[3] = f14;
        fArr[4] = f23;
        fArr[5] = (f11 * f25) + (f12 * f26) + (f13 * f28);
        fArr[6] = f18;
        fArr[7] = f24;
        fArr[8] = (f25 * f15) + (f26 * f16) + (f28 * f17);
    }

    public float det() {
        float[] fArr = this.val;
        float f4 = fArr[0];
        float f5 = fArr[4];
        float f6 = fArr[8];
        float f7 = fArr[3];
        float f8 = fArr[7];
        float f9 = fArr[2];
        float f10 = (f4 * f5 * f6) + (f7 * f8 * f9);
        float f11 = fArr[6];
        float f12 = fArr[1];
        float f13 = fArr[5];
        return (((f10 + ((f11 * f12) * f13)) - ((f4 * f8) * f13)) - ((f7 * f12) * f6)) - ((f11 * f5) * f9);
    }

    public float getRotation() {
        float[] fArr = this.val;
        return ((float) Math.atan2(fArr[1], fArr[0])) * 57.295776f;
    }

    public float getRotationRad() {
        float[] fArr = this.val;
        return (float) Math.atan2(fArr[1], fArr[0]);
    }

    public Vector2 getScale(Vector2 vector2) {
        float[] fArr = this.val;
        float f4 = fArr[0];
        float f5 = fArr[3];
        vector2.f8838x = (float) Math.sqrt((f4 * f4) + (f5 * f5));
        float f6 = fArr[1];
        float f7 = fArr[4];
        vector2.f8839y = (float) Math.sqrt((f6 * f6) + (f7 * f7));
        return vector2;
    }

    public Vector2 getTranslation(Vector2 vector2) {
        float[] fArr = this.val;
        vector2.f8838x = fArr[6];
        vector2.f8839y = fArr[7];
        return vector2;
    }

    public float[] getValues() {
        return this.val;
    }

    public Matrix3 idt() {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 inv() {
        float det = det();
        if (det == 0.0f) {
            throw new GdxRuntimeException(Application.s("ଔ"));
        }
        float f4 = 1.0f / det;
        float[] fArr = this.val;
        float f5 = fArr[4];
        float f6 = fArr[8];
        float f7 = fArr[5];
        float f8 = fArr[7];
        float f9 = (f5 * f6) - (f7 * f8);
        float f10 = fArr[2];
        float f11 = fArr[1];
        float f12 = (f10 * f8) - (f11 * f6);
        float f13 = (f11 * f7) - (f10 * f5);
        float f14 = fArr[6];
        float f15 = fArr[3];
        float f16 = (f7 * f14) - (f15 * f6);
        float f17 = fArr[0];
        float f18 = (f6 * f17) - (f10 * f14);
        float f19 = (f10 * f15) - (f7 * f17);
        float f20 = (f15 * f8) - (f5 * f14);
        fArr[0] = f9 * f4;
        fArr[1] = f12 * f4;
        fArr[2] = f13 * f4;
        fArr[3] = f16 * f4;
        fArr[4] = f18 * f4;
        fArr[5] = f19 * f4;
        fArr[6] = f20 * f4;
        fArr[7] = ((f14 * f11) - (f8 * f17)) * f4;
        fArr[8] = f4 * ((f17 * f5) - (f11 * f15));
        return this;
    }

    public Matrix3 mul(Matrix3 matrix3) {
        float[] fArr = this.val;
        float f4 = fArr[0];
        float[] fArr2 = matrix3.val;
        float f5 = fArr2[0];
        float f6 = fArr[3];
        float f7 = fArr2[1];
        float f8 = fArr[6];
        float f9 = fArr2[2];
        float f10 = (f4 * f5) + (f6 * f7) + (f8 * f9);
        float f11 = fArr2[3];
        float f12 = fArr2[4];
        float f13 = fArr2[5];
        float f14 = (f4 * f11) + (f6 * f12) + (f8 * f13);
        float f15 = fArr2[6];
        float f16 = fArr2[7];
        float f17 = fArr2[8];
        float f18 = (f4 * f15) + (f6 * f16) + (f8 * f17);
        float f19 = fArr[1];
        float f20 = fArr[4];
        float f21 = fArr[7];
        float f22 = (f19 * f5) + (f20 * f7) + (f21 * f9);
        float f23 = (f19 * f11) + (f20 * f12) + (f21 * f13);
        float f24 = (f19 * f15) + (f20 * f16) + (f21 * f17);
        float f25 = fArr[2];
        float f26 = fArr[5];
        float f27 = (f5 * f25) + (f7 * f26);
        float f28 = fArr[8];
        fArr[0] = f10;
        fArr[1] = f22;
        fArr[2] = f27 + (f9 * f28);
        fArr[3] = f14;
        fArr[4] = f23;
        fArr[5] = (f11 * f25) + (f12 * f26) + (f13 * f28);
        fArr[6] = f18;
        fArr[7] = f24;
        fArr[8] = (f25 * f15) + (f26 * f16) + (f28 * f17);
        return this;
    }

    public Matrix3 mulLeft(Matrix3 matrix3) {
        float[] fArr = this.val;
        float[] fArr2 = matrix3.val;
        float f4 = fArr2[0];
        float f5 = fArr[0];
        float f6 = fArr2[3];
        float f7 = fArr[1];
        float f8 = fArr2[6];
        float f9 = fArr[2];
        float f10 = (f4 * f5) + (f6 * f7) + (f8 * f9);
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = (f4 * f11) + (f6 * f12) + (f8 * f13);
        float f15 = fArr[6];
        float f16 = fArr[7];
        float f17 = fArr[8];
        float f18 = (f4 * f15) + (f6 * f16) + (f8 * f17);
        float f19 = fArr2[1];
        float f20 = fArr2[4];
        float f21 = fArr2[7];
        float f22 = (f19 * f5) + (f20 * f7) + (f21 * f9);
        float f23 = (f19 * f11) + (f20 * f12) + (f21 * f13);
        float f24 = (f19 * f15) + (f20 * f16) + (f21 * f17);
        float f25 = fArr2[2];
        float f26 = fArr2[5];
        float f27 = fArr2[8];
        fArr[0] = f10;
        fArr[1] = f22;
        fArr[2] = (f5 * f25) + (f7 * f26) + (f9 * f27);
        fArr[3] = f14;
        fArr[4] = f23;
        fArr[5] = (f11 * f25) + (f12 * f26) + (f13 * f27);
        fArr[6] = f18;
        fArr[7] = f24;
        fArr[8] = (f25 * f15) + (f26 * f16) + (f27 * f17);
        return this;
    }

    public Matrix3 rotate(float f4) {
        return rotateRad(f4 * 0.017453292f);
    }

    public Matrix3 rotateRad(float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        double d3 = f4;
        float cos = (float) Math.cos(d3);
        float sin = (float) Math.sin(d3);
        float[] fArr = this.tmp;
        fArr[0] = cos;
        fArr[1] = sin;
        fArr[3] = -sin;
        fArr[4] = cos;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 scale(float f4, float f5) {
        float[] fArr = this.tmp;
        fArr[0] = f4;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = f5;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 scale(Vector2 vector2) {
        float[] fArr = this.tmp;
        fArr[0] = vector2.f8838x;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = vector2.f8839y;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 scl(float f4) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f4;
        fArr[4] = fArr[4] * f4;
        return this;
    }

    public Matrix3 scl(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * vector2.f8838x;
        fArr[4] = fArr[4] * vector2.f8839y;
        return this;
    }

    public Matrix3 scl(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * vector3.f8840x;
        fArr[4] = fArr[4] * vector3.f8841y;
        return this;
    }

    public Matrix3 set(Affine2 affine2) {
        float[] fArr = this.val;
        fArr[0] = affine2.m00;
        fArr[1] = affine2.m10;
        fArr[2] = 0.0f;
        fArr[3] = affine2.m01;
        fArr[4] = affine2.m11;
        fArr[5] = 0.0f;
        fArr[6] = affine2.m02;
        fArr[7] = affine2.m12;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 set(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        float[] fArr2 = this.val;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }

    public Matrix3 set(Matrix4 matrix4) {
        float[] fArr = this.val;
        float[] fArr2 = matrix4.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[4];
        fArr[4] = fArr2[5];
        fArr[5] = fArr2[6];
        fArr[6] = fArr2[8];
        fArr[7] = fArr2[9];
        fArr[8] = fArr2[10];
        return this;
    }

    public Matrix3 set(float[] fArr) {
        float[] fArr2 = this.val;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }

    public Matrix3 setToRotation(float f4) {
        return setToRotationRad(f4 * 0.017453292f);
    }

    public Matrix3 setToRotation(Vector3 vector3, float f4) {
        return setToRotation(vector3, MathUtils.cosDeg(f4), MathUtils.sinDeg(f4));
    }

    public Matrix3 setToRotation(Vector3 vector3, float f4, float f5) {
        float[] fArr = this.val;
        float f6 = 1.0f - f4;
        float f7 = vector3.f8840x;
        fArr[0] = (f6 * f7 * f7) + f4;
        float f8 = vector3.f8841y;
        float f9 = vector3.f8842z;
        fArr[3] = ((f6 * f7) * f8) - (f9 * f5);
        fArr[6] = (f6 * f9 * f7) + (f8 * f5);
        fArr[1] = (f6 * f7 * f8) + (f9 * f5);
        fArr[4] = (f6 * f8 * f8) + f4;
        fArr[7] = ((f6 * f8) * f9) - (f7 * f5);
        fArr[2] = ((f6 * f9) * f7) - (f8 * f5);
        fArr[5] = (f8 * f6 * f9) + (f7 * f5);
        fArr[8] = (f6 * f9 * f9) + f4;
        return this;
    }

    public Matrix3 setToRotationRad(float f4) {
        double d3 = f4;
        float cos = (float) Math.cos(d3);
        float sin = (float) Math.sin(d3);
        float[] fArr = this.val;
        fArr[0] = cos;
        fArr[1] = sin;
        fArr[2] = 0.0f;
        fArr[3] = -sin;
        fArr[4] = cos;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToScaling(float f4, float f5) {
        float[] fArr = this.val;
        fArr[0] = f4;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = f5;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToScaling(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[0] = vector2.f8838x;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = vector2.f8839y;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToTranslation(float f4, float f5) {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = f4;
        fArr[7] = f5;
        fArr[8] = 1.0f;
        return this;
    }

    public Matrix3 setToTranslation(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = vector2.f8838x;
        fArr[7] = vector2.f8839y;
        fArr[8] = 1.0f;
        return this;
    }

    public String toString() {
        float[] fArr = this.val;
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("କ"));
        sb.append(fArr[0]);
        String s4 = Application.s("ଖ");
        sb.append(s4);
        sb.append(fArr[3]);
        sb.append(s4);
        sb.append(fArr[6]);
        String s5 = Application.s("ଗ");
        sb.append(s5);
        sb.append(fArr[1]);
        sb.append(s4);
        sb.append(fArr[4]);
        sb.append(s4);
        sb.append(fArr[7]);
        sb.append(s5);
        sb.append(fArr[2]);
        sb.append(s4);
        sb.append(fArr[5]);
        sb.append(s4);
        sb.append(fArr[8]);
        sb.append(Application.s("ଘ"));
        return sb.toString();
    }

    public Matrix3 translate(float f4, float f5) {
        float[] fArr = this.tmp;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[6] = f4;
        fArr[7] = f5;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 translate(Vector2 vector2) {
        float[] fArr = this.tmp;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[6] = vector2.f8838x;
        fArr[7] = vector2.f8839y;
        mul(this.val, fArr);
        return this;
    }

    public Matrix3 transpose() {
        float[] fArr = this.val;
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        fArr[3] = f4;
        fArr[6] = f5;
        fArr[1] = f6;
        fArr[7] = f7;
        fArr[2] = f8;
        fArr[5] = f9;
        return this;
    }

    public Matrix3 trn(float f4, float f5) {
        float[] fArr = this.val;
        fArr[6] = fArr[6] + f4;
        fArr[7] = fArr[7] + f5;
        return this;
    }

    public Matrix3 trn(Vector2 vector2) {
        float[] fArr = this.val;
        fArr[6] = fArr[6] + vector2.f8838x;
        fArr[7] = fArr[7] + vector2.f8839y;
        return this;
    }

    public Matrix3 trn(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[6] = fArr[6] + vector3.f8840x;
        fArr[7] = fArr[7] + vector3.f8841y;
        return this;
    }
}
