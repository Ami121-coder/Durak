package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Matrix4 implements Serializable {
    public static final int M00 = 0;
    public static final int M01 = 4;
    public static final int M02 = 8;
    public static final int M03 = 12;
    public static final int M10 = 1;
    public static final int M11 = 5;
    public static final int M12 = 9;
    public static final int M13 = 13;
    public static final int M20 = 2;
    public static final int M21 = 6;
    public static final int M22 = 10;
    public static final int M23 = 14;
    public static final int M30 = 3;
    public static final int M31 = 7;
    public static final int M32 = 11;
    public static final int M33 = 15;
    private static final long serialVersionUID = -2717655254359579617L;
    public final float[] val;
    static final Quaternion quat = new Quaternion();
    static final Quaternion quat2 = new Quaternion();
    static final Vector3 l_vez = new Vector3();
    static final Vector3 l_vex = new Vector3();
    static final Vector3 l_vey = new Vector3();
    static final Vector3 tmpVec = new Vector3();
    static final Matrix4 tmpMat = new Matrix4();
    static final Vector3 right = new Vector3();
    static final Vector3 tmpForward = new Vector3();
    static final Vector3 tmpUp = new Vector3();

    public Matrix4() {
        float[] fArr = new float[16];
        this.val = fArr;
        fArr[0] = 1.0f;
        fArr[5] = 1.0f;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
    }

    public Matrix4(Matrix4 matrix4) {
        this.val = new float[16];
        set(matrix4);
    }

    public Matrix4(Quaternion quaternion) {
        this.val = new float[16];
        set(quaternion);
    }

    public Matrix4(Vector3 vector3, Quaternion quaternion, Vector3 vector32) {
        this.val = new float[16];
        set(vector3, quaternion, vector32);
    }

    public Matrix4(float[] fArr) {
        this.val = new float[16];
        set(fArr);
    }

    public static float det(float[] fArr) {
        float f4 = fArr[3];
        float f5 = fArr[6];
        float f6 = fArr[9];
        float f7 = fArr[12];
        float f8 = fArr[2];
        float f9 = fArr[7];
        float f10 = fArr[5];
        float f11 = fArr[10];
        float f12 = fArr[1];
        float f13 = fArr[11];
        float f14 = fArr[8];
        float f15 = fArr[13];
        float f16 = (((((((((f4 * f5) * f6) * f7) - (((f8 * f9) * f6) * f7)) - (((f4 * f10) * f11) * f7)) + (((f12 * f9) * f11) * f7)) + (((f8 * f10) * f13) * f7)) - (((f12 * f5) * f13) * f7)) - (((f4 * f5) * f14) * f15)) + (f8 * f9 * f14 * f15);
        float f17 = fArr[4];
        float f18 = fArr[0];
        float f19 = (((f16 + (((f4 * f17) * f11) * f15)) - (((f18 * f9) * f11) * f15)) - (((f8 * f17) * f13) * f15)) + (f18 * f5 * f13 * f15);
        float f20 = fArr[14];
        float f21 = fArr[15];
        return (((((((((((f19 + (((f4 * f10) * f14) * f20)) - (((f12 * f9) * f14) * f20)) - (((f4 * f17) * f6) * f20)) + (((f9 * f18) * f6) * f20)) + (((f12 * f17) * f13) * f20)) - (((f18 * f10) * f13) * f20)) - (((f8 * f10) * f14) * f21)) + (((f12 * f5) * f14) * f21)) + (((f8 * f17) * f6) * f21)) - (((f5 * f18) * f6) * f21)) - (((f12 * f17) * f11) * f21)) + (f18 * f10 * f11 * f21);
    }

    public static boolean inv(float[] fArr) {
        float det = det(fArr);
        if (det == 0.0f) {
            return false;
        }
        float f4 = fArr[9];
        float f5 = fArr[14];
        float f6 = fArr[7];
        float f7 = fArr[13];
        float f8 = fArr[10];
        float f9 = fArr[6];
        float f10 = fArr[11];
        float f11 = fArr[5];
        float f12 = fArr[15];
        float f13 = ((((((f4 * f5) * f6) - ((f7 * f8) * f6)) + ((f7 * f9) * f10)) - ((f11 * f5) * f10)) - ((f4 * f9) * f12)) + (f11 * f8 * f12);
        float f14 = fArr[12];
        float f15 = fArr[8];
        float f16 = fArr[4];
        float f17 = ((((((f14 * f8) * f6) - ((f15 * f5) * f6)) - ((f14 * f9) * f10)) + ((f16 * f5) * f10)) + ((f15 * f9) * f12)) - ((f16 * f8) * f12);
        float f18 = ((((((f15 * f7) * f6) - ((f14 * f4) * f6)) + ((f14 * f11) * f10)) - ((f16 * f7) * f10)) - ((f15 * f11) * f12)) + (f16 * f4 * f12);
        float f19 = ((((((f14 * f4) * f9) - ((f15 * f7) * f9)) - ((f14 * f11) * f8)) + ((f16 * f7) * f8)) + ((f15 * f11) * f5)) - ((f16 * f4) * f5);
        float f20 = fArr[3];
        float f21 = fArr[2];
        float f22 = fArr[1];
        float f23 = ((((((f7 * f8) * f20) - ((f4 * f5) * f20)) - ((f7 * f21) * f10)) + ((f22 * f5) * f10)) + ((f4 * f21) * f12)) - ((f22 * f8) * f12);
        float f24 = fArr[0];
        float f25 = ((((((f15 * f5) * f20) - ((f14 * f8) * f20)) + ((f14 * f21) * f10)) - ((f24 * f5) * f10)) - ((f15 * f21) * f12)) + (f24 * f8 * f12);
        float f26 = ((((((f14 * f4) * f20) - ((f15 * f7) * f20)) - ((f14 * f22) * f10)) + ((f24 * f7) * f10)) + ((f15 * f22) * f12)) - ((f24 * f4) * f12);
        float f27 = ((((((f15 * f7) * f21) - ((f14 * f4) * f21)) + ((f14 * f22) * f8)) - ((f24 * f7) * f8)) - ((f15 * f22) * f5)) + (f24 * f4 * f5);
        float f28 = ((((((f11 * f5) * f20) - ((f7 * f9) * f20)) + ((f7 * f21) * f6)) - ((f22 * f5) * f6)) - ((f11 * f21) * f12)) + (f22 * f9 * f12);
        float f29 = ((((((f14 * f9) * f20) - ((f16 * f5) * f20)) - ((f14 * f21) * f6)) + ((f24 * f5) * f6)) + ((f16 * f21) * f12)) - ((f24 * f9) * f12);
        float f30 = ((((((f16 * f7) * f20) - ((f14 * f11) * f20)) + ((f14 * f22) * f6)) - ((f24 * f7) * f6)) - ((f16 * f22) * f12)) + (f24 * f11 * f12);
        float f31 = ((((((f14 * f11) * f21) - ((f16 * f7) * f21)) - ((f14 * f22) * f9)) + ((f7 * f24) * f9)) + ((f16 * f22) * f5)) - ((f24 * f11) * f5);
        float f32 = ((((((f4 * f9) * f20) - ((f11 * f8) * f20)) - ((f4 * f21) * f6)) + ((f22 * f8) * f6)) + ((f11 * f21) * f10)) - ((f22 * f9) * f10);
        float f33 = ((((((f16 * f8) * f20) - ((f15 * f9) * f20)) + ((f15 * f21) * f6)) - ((f24 * f8) * f6)) - ((f16 * f21) * f10)) + (f24 * f9 * f10);
        float f34 = ((((((f15 * f11) * f20) - ((f16 * f4) * f20)) - ((f15 * f22) * f6)) + ((f24 * f4) * f6)) + ((f16 * f22) * f10)) - ((f24 * f11) * f10);
        float f35 = ((((((f16 * f4) * f21) - ((f15 * f11) * f21)) + ((f15 * f22) * f9)) - ((f4 * f24) * f9)) - ((f16 * f22) * f8)) + (f24 * f11 * f8);
        float f36 = 1.0f / det;
        fArr[0] = f13 * f36;
        fArr[1] = f23 * f36;
        fArr[2] = f28 * f36;
        fArr[3] = f32 * f36;
        fArr[4] = f17 * f36;
        fArr[5] = f25 * f36;
        fArr[6] = f29 * f36;
        fArr[7] = f33 * f36;
        fArr[8] = f18 * f36;
        fArr[9] = f26 * f36;
        fArr[10] = f30 * f36;
        fArr[11] = f34 * f36;
        fArr[12] = f19 * f36;
        fArr[13] = f27 * f36;
        fArr[14] = f31 * f36;
        fArr[15] = f35 * f36;
        return true;
    }

    public static void mul(float[] fArr, float[] fArr2) {
        float f4 = fArr[0];
        float f5 = fArr2[0];
        float f6 = fArr[4];
        float f7 = fArr2[1];
        float f8 = fArr[8];
        float f9 = fArr2[2];
        float f10 = fArr[12];
        float f11 = fArr2[3];
        float f12 = (f4 * f5) + (f6 * f7) + (f8 * f9) + (f10 * f11);
        float f13 = fArr2[4];
        float f14 = fArr2[5];
        float f15 = fArr2[6];
        float f16 = fArr2[7];
        float f17 = (f4 * f13) + (f6 * f14) + (f8 * f15) + (f10 * f16);
        float f18 = fArr2[8];
        float f19 = fArr2[9];
        float f20 = fArr2[10];
        float f21 = fArr2[11];
        float f22 = (f4 * f18) + (f6 * f19) + (f8 * f20) + (f10 * f21);
        float f23 = fArr2[12];
        float f24 = fArr2[13];
        float f25 = fArr2[14];
        float f26 = fArr2[15];
        float f27 = (f4 * f23) + (f6 * f24) + (f8 * f25) + (f10 * f26);
        float f28 = fArr[1];
        float f29 = fArr[5];
        float f30 = fArr[9];
        float f31 = fArr[13];
        float f32 = (f28 * f5) + (f29 * f7) + (f30 * f9) + (f31 * f11);
        float f33 = (f28 * f13) + (f29 * f14) + (f30 * f15) + (f31 * f16);
        float f34 = (f28 * f18) + (f29 * f19) + (f30 * f20) + (f31 * f21);
        float f35 = (f28 * f23) + (f29 * f24) + (f30 * f25) + (f31 * f26);
        float f36 = fArr[2];
        float f37 = fArr[6];
        float f38 = fArr[10];
        float f39 = fArr[14];
        float f40 = (f36 * f5) + (f37 * f7) + (f38 * f9) + (f39 * f11);
        float f41 = (f36 * f13) + (f37 * f14) + (f38 * f15) + (f39 * f16);
        float f42 = (f36 * f18) + (f37 * f19) + (f38 * f20) + (f39 * f21);
        float f43 = (f36 * f23) + (f37 * f24) + (f38 * f25) + (f39 * f26);
        float f44 = fArr[3];
        float f45 = fArr[7];
        float f46 = (f5 * f44) + (f7 * f45);
        float f47 = fArr[11];
        float f48 = f46 + (f9 * f47);
        float f49 = fArr[15];
        fArr[0] = f12;
        fArr[1] = f32;
        fArr[2] = f40;
        fArr[3] = f48 + (f11 * f49);
        fArr[4] = f17;
        fArr[5] = f33;
        fArr[6] = f41;
        fArr[7] = (f13 * f44) + (f14 * f45) + (f15 * f47) + (f16 * f49);
        fArr[8] = f22;
        fArr[9] = f34;
        fArr[10] = f42;
        fArr[11] = (f18 * f44) + (f19 * f45) + (f20 * f47) + (f21 * f49);
        fArr[12] = f27;
        fArr[13] = f35;
        fArr[14] = f43;
        fArr[15] = (f44 * f23) + (f45 * f24) + (f47 * f25) + (f49 * f26);
    }

    public static void mulVec(float[] fArr, float[] fArr2) {
        float f4 = fArr2[0];
        float f5 = fArr[0] * f4;
        float f6 = fArr2[1];
        float f7 = f5 + (fArr[4] * f6);
        float f8 = fArr2[2];
        float f9 = f7 + (fArr[8] * f8) + fArr[12];
        float f10 = (fArr[1] * f4) + (fArr[5] * f6) + (fArr[9] * f8) + fArr[13];
        float f11 = (f4 * fArr[2]) + (f6 * fArr[6]) + (f8 * fArr[10]) + fArr[14];
        fArr2[0] = f9;
        fArr2[1] = f10;
        fArr2[2] = f11;
    }

    public static native void mulVec(float[] fArr, float[] fArr2, int i4, int i5, int i6);

    public static void prj(float[] fArr, float[] fArr2) {
        float f4 = fArr2[0];
        float f5 = fArr[3] * f4;
        float f6 = fArr2[1];
        float f7 = f5 + (fArr[7] * f6);
        float f8 = fArr2[2];
        float f9 = 1.0f / ((f7 + (fArr[11] * f8)) + fArr[15]);
        float f10 = ((fArr[0] * f4) + (fArr[4] * f6) + (fArr[8] * f8) + fArr[12]) * f9;
        float f11 = ((fArr[1] * f4) + (fArr[5] * f6) + (fArr[9] * f8) + fArr[13]) * f9;
        float f12 = ((f4 * fArr[2]) + (f6 * fArr[6]) + (f8 * fArr[10]) + fArr[14]) * f9;
        fArr2[0] = f10;
        fArr2[1] = f11;
        fArr2[2] = f12;
    }

    public static native void prj(float[] fArr, float[] fArr2, int i4, int i5, int i6);

    public static void rot(float[] fArr, float[] fArr2) {
        float f4 = fArr2[0];
        float f5 = fArr[0] * f4;
        float f6 = fArr2[1];
        float f7 = f5 + (fArr[4] * f6);
        float f8 = fArr2[2];
        float f9 = f7 + (fArr[8] * f8);
        float f10 = (fArr[1] * f4) + (fArr[5] * f6) + (fArr[9] * f8);
        float f11 = (f4 * fArr[2]) + (f6 * fArr[6]) + (f8 * fArr[10]);
        fArr2[0] = f9;
        fArr2[1] = f10;
        fArr2[2] = f11;
    }

    public static native void rot(float[] fArr, float[] fArr2, int i4, int i5, int i6);

    public Matrix4 avg(Matrix4 matrix4, float f4) {
        Vector3 vector3 = tmpVec;
        getScale(vector3);
        Vector3 vector32 = tmpForward;
        matrix4.getScale(vector32);
        Quaternion quaternion = quat;
        getRotation(quaternion);
        Quaternion quaternion2 = quat2;
        matrix4.getRotation(quaternion2);
        Vector3 vector33 = tmpUp;
        getTranslation(vector33);
        Vector3 vector34 = right;
        matrix4.getTranslation(vector34);
        Vector3 scl = vector3.scl(f4);
        float f5 = 1.0f - f4;
        setToScaling(scl.add(vector32.scl(f5)));
        rotate(quaternion.slerp(quaternion2, f5));
        setTranslation(vector33.scl(f4).add(vector34.scl(f5)));
        return this;
    }

    public Matrix4 avg(Matrix4[] matrix4Arr) {
        float length = 1.0f / matrix4Arr.length;
        Vector3 vector3 = tmpVec;
        Matrix4 matrix4 = matrix4Arr[0];
        Vector3 vector32 = tmpUp;
        vector3.set(matrix4.getScale(vector32).scl(length));
        quat.set(matrix4Arr[0].getRotation(quat2).exp(length));
        tmpForward.set(matrix4Arr[0].getTranslation(vector32).scl(length));
        for (int i4 = 1; i4 < matrix4Arr.length; i4++) {
            Vector3 vector33 = tmpVec;
            Matrix4 matrix42 = matrix4Arr[i4];
            Vector3 vector34 = tmpUp;
            vector33.add(matrix42.getScale(vector34).scl(length));
            quat.mul(matrix4Arr[i4].getRotation(quat2).exp(length));
            tmpForward.add(matrix4Arr[i4].getTranslation(vector34).scl(length));
        }
        Quaternion quaternion = quat;
        quaternion.nor();
        setToScaling(tmpVec);
        rotate(quaternion);
        setTranslation(tmpForward);
        return this;
    }

    public Matrix4 avg(Matrix4[] matrix4Arr, float[] fArr) {
        Vector3 vector3 = tmpVec;
        Matrix4 matrix4 = matrix4Arr[0];
        Vector3 vector32 = tmpUp;
        vector3.set(matrix4.getScale(vector32).scl(fArr[0]));
        quat.set(matrix4Arr[0].getRotation(quat2).exp(fArr[0]));
        tmpForward.set(matrix4Arr[0].getTranslation(vector32).scl(fArr[0]));
        for (int i4 = 1; i4 < matrix4Arr.length; i4++) {
            Vector3 vector33 = tmpVec;
            Matrix4 matrix42 = matrix4Arr[i4];
            Vector3 vector34 = tmpUp;
            vector33.add(matrix42.getScale(vector34).scl(fArr[i4]));
            quat.mul(matrix4Arr[i4].getRotation(quat2).exp(fArr[i4]));
            tmpForward.add(matrix4Arr[i4].getTranslation(vector34).scl(fArr[i4]));
        }
        Quaternion quaternion = quat;
        quaternion.nor();
        setToScaling(tmpVec);
        rotate(quaternion);
        setTranslation(tmpForward);
        return this;
    }

    public Matrix4 cpy() {
        return new Matrix4(this);
    }

    public float det() {
        float[] fArr = this.val;
        float f4 = fArr[3];
        float f5 = fArr[6];
        float f6 = fArr[9];
        float f7 = fArr[12];
        float f8 = fArr[2];
        float f9 = fArr[7];
        float f10 = fArr[5];
        float f11 = fArr[10];
        float f12 = fArr[1];
        float f13 = fArr[11];
        float f14 = fArr[8];
        float f15 = fArr[13];
        float f16 = (((((((((f4 * f5) * f6) * f7) - (((f8 * f9) * f6) * f7)) - (((f4 * f10) * f11) * f7)) + (((f12 * f9) * f11) * f7)) + (((f8 * f10) * f13) * f7)) - (((f12 * f5) * f13) * f7)) - (((f4 * f5) * f14) * f15)) + (f8 * f9 * f14 * f15);
        float f17 = fArr[4];
        float f18 = fArr[0];
        float f19 = (((f16 + (((f4 * f17) * f11) * f15)) - (((f18 * f9) * f11) * f15)) - (((f8 * f17) * f13) * f15)) + (f18 * f5 * f13 * f15);
        float f20 = fArr[14];
        float f21 = fArr[15];
        return (((((((((((f19 + (((f4 * f10) * f14) * f20)) - (((f12 * f9) * f14) * f20)) - (((f4 * f17) * f6) * f20)) + (((f9 * f18) * f6) * f20)) + (((f12 * f17) * f13) * f20)) - (((f18 * f10) * f13) * f20)) - (((f8 * f10) * f14) * f21)) + (((f12 * f5) * f14) * f21)) + (((f8 * f17) * f6) * f21)) - (((f5 * f18) * f6) * f21)) - (((f12 * f17) * f11) * f21)) + (f18 * f10 * f11 * f21);
    }

    public float det3x3() {
        float[] fArr = this.val;
        float f4 = fArr[0];
        float f5 = fArr[5];
        float f6 = fArr[10];
        float f7 = fArr[4];
        float f8 = fArr[9];
        float f9 = fArr[2];
        float f10 = (f4 * f5 * f6) + (f7 * f8 * f9);
        float f11 = fArr[8];
        float f12 = fArr[1];
        float f13 = fArr[6];
        return (((f10 + ((f11 * f12) * f13)) - ((f4 * f8) * f13)) - ((f7 * f12) * f6)) - ((f11 * f5) * f9);
    }

    public void extract4x3Matrix(float[] fArr) {
        float[] fArr2 = this.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[4];
        fArr[4] = fArr2[5];
        fArr[5] = fArr2[6];
        fArr[6] = fArr2[8];
        fArr[7] = fArr2[9];
        fArr[8] = fArr2[10];
        fArr[9] = fArr2[12];
        fArr[10] = fArr2[13];
        fArr[11] = fArr2[14];
    }

    public Quaternion getRotation(Quaternion quaternion) {
        return quaternion.setFromMatrix(this);
    }

    public Quaternion getRotation(Quaternion quaternion, boolean z4) {
        return quaternion.setFromMatrix(z4, this);
    }

    public Vector3 getScale(Vector3 vector3) {
        return vector3.set(getScaleX(), getScaleY(), getScaleZ());
    }

    public float getScaleX() {
        return (MathUtils.isZero(this.val[4]) && MathUtils.isZero(this.val[8])) ? Math.abs(this.val[0]) : (float) Math.sqrt(getScaleXSquared());
    }

    public float getScaleXSquared() {
        float[] fArr = this.val;
        float f4 = fArr[0];
        float f5 = fArr[4];
        float f6 = fArr[8];
        return (f4 * f4) + (f5 * f5) + (f6 * f6);
    }

    public float getScaleY() {
        return (MathUtils.isZero(this.val[1]) && MathUtils.isZero(this.val[9])) ? Math.abs(this.val[5]) : (float) Math.sqrt(getScaleYSquared());
    }

    public float getScaleYSquared() {
        float[] fArr = this.val;
        float f4 = fArr[1];
        float f5 = fArr[5];
        float f6 = fArr[9];
        return (f4 * f4) + (f5 * f5) + (f6 * f6);
    }

    public float getScaleZ() {
        return (MathUtils.isZero(this.val[2]) && MathUtils.isZero(this.val[6])) ? Math.abs(this.val[10]) : (float) Math.sqrt(getScaleZSquared());
    }

    public float getScaleZSquared() {
        float[] fArr = this.val;
        float f4 = fArr[2];
        float f5 = fArr[6];
        float f6 = fArr[10];
        return (f4 * f4) + (f5 * f5) + (f6 * f6);
    }

    public Vector3 getTranslation(Vector3 vector3) {
        float[] fArr = this.val;
        vector3.f8840x = fArr[12];
        vector3.f8841y = fArr[13];
        vector3.f8842z = fArr[14];
        return vector3;
    }

    public float[] getValues() {
        return this.val;
    }

    public boolean hasRotationOrScaling() {
        return (MathUtils.isEqual(this.val[0], 1.0f) && MathUtils.isEqual(this.val[5], 1.0f) && MathUtils.isEqual(this.val[10], 1.0f) && MathUtils.isZero(this.val[4]) && MathUtils.isZero(this.val[8]) && MathUtils.isZero(this.val[1]) && MathUtils.isZero(this.val[9]) && MathUtils.isZero(this.val[2]) && MathUtils.isZero(this.val[6])) ? false : true;
    }

    public Matrix4 idt() {
        float[] fArr = this.val;
        fArr[0] = 1.0f;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = 0.0f;
        fArr[1] = 0.0f;
        fArr[5] = 1.0f;
        fArr[9] = 0.0f;
        fArr[13] = 0.0f;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = 1.0f;
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 inv() {
        float[] fArr = this.val;
        float f4 = fArr[3];
        float f5 = fArr[6];
        float f6 = fArr[9];
        float f7 = fArr[12];
        float f8 = fArr[2];
        float f9 = fArr[7];
        float f10 = fArr[5];
        float f11 = fArr[10];
        float f12 = fArr[1];
        float f13 = fArr[11];
        float f14 = fArr[8];
        float f15 = fArr[13];
        float f16 = fArr[4];
        float f17 = fArr[0];
        float f18 = fArr[14];
        float f19 = fArr[15];
        float f20 = (((((((((((((((((((((((((f4 * f5) * f6) * f7) - (((f8 * f9) * f6) * f7)) - (((f4 * f10) * f11) * f7)) + (((f12 * f9) * f11) * f7)) + (((f8 * f10) * f13) * f7)) - (((f12 * f5) * f13) * f7)) - (((f4 * f5) * f14) * f15)) + (((f8 * f9) * f14) * f15)) + (((f4 * f16) * f11) * f15)) - (((f17 * f9) * f11) * f15)) - (((f8 * f16) * f13) * f15)) + (((f17 * f5) * f13) * f15)) + (((f4 * f10) * f14) * f18)) - (((f12 * f9) * f14) * f18)) - (((f4 * f16) * f6) * f18)) + (((f17 * f9) * f6) * f18)) + (((f12 * f16) * f13) * f18)) - (((f17 * f10) * f13) * f18)) - (((f8 * f10) * f14) * f19)) + (((f12 * f5) * f14) * f19)) + (((f8 * f16) * f6) * f19)) - (((f17 * f5) * f6) * f19)) - (((f12 * f16) * f11) * f19)) + (f17 * f10 * f11 * f19);
        if (f20 == 0.0f) {
            throw new RuntimeException(Application.s("ଙ"));
        }
        float f21 = ((((((f6 * f18) * f9) - ((f15 * f11) * f9)) + ((f15 * f5) * f13)) - ((f10 * f18) * f13)) - ((f6 * f5) * f19)) + (f10 * f11 * f19);
        float f22 = ((((((f7 * f11) * f9) - ((f14 * f18) * f9)) - ((f7 * f5) * f13)) + ((f16 * f18) * f13)) + ((f14 * f5) * f19)) - ((f16 * f11) * f19);
        float f23 = ((((((f14 * f15) * f9) - ((f7 * f6) * f9)) + ((f7 * f10) * f13)) - ((f16 * f15) * f13)) - ((f14 * f10) * f19)) + (f16 * f6 * f19);
        float f24 = ((((((f7 * f6) * f5) - ((f14 * f15) * f5)) - ((f7 * f10) * f11)) + ((f16 * f15) * f11)) + ((f14 * f10) * f18)) - ((f16 * f6) * f18);
        float f25 = ((((((f15 * f11) * f4) - ((f6 * f18) * f4)) - ((f15 * f8) * f13)) + ((f12 * f18) * f13)) + ((f6 * f8) * f19)) - ((f12 * f11) * f19);
        float f26 = ((((((f14 * f18) * f4) - ((f7 * f11) * f4)) + ((f7 * f8) * f13)) - ((f17 * f18) * f13)) - ((f14 * f8) * f19)) + (f17 * f11 * f19);
        float f27 = ((((((f7 * f6) * f4) - ((f14 * f15) * f4)) - ((f7 * f12) * f13)) + ((f17 * f15) * f13)) + ((f14 * f12) * f19)) - ((f17 * f6) * f19);
        float f28 = ((((((f14 * f15) * f8) - ((f7 * f6) * f8)) + ((f7 * f12) * f11)) - ((f17 * f15) * f11)) - ((f14 * f12) * f18)) + (f17 * f6 * f18);
        float f29 = ((((((f10 * f18) * f4) - ((f15 * f5) * f4)) + ((f15 * f8) * f9)) - ((f12 * f18) * f9)) - ((f10 * f8) * f19)) + (f12 * f5 * f19);
        float f30 = ((((((f7 * f5) * f4) - ((f16 * f18) * f4)) - ((f7 * f8) * f9)) + ((f17 * f18) * f9)) + ((f16 * f8) * f19)) - ((f17 * f5) * f19);
        float f31 = ((((((f16 * f15) * f4) - ((f7 * f10) * f4)) + ((f7 * f12) * f9)) - ((f17 * f15) * f9)) - ((f16 * f12) * f19)) + (f17 * f10 * f19);
        float f32 = ((((((f7 * f10) * f8) - ((f16 * f15) * f8)) - ((f7 * f12) * f5)) + ((f15 * f17) * f5)) + ((f16 * f12) * f18)) - ((f17 * f10) * f18);
        float f33 = ((((((f6 * f5) * f4) - ((f10 * f11) * f4)) - ((f6 * f8) * f9)) + ((f12 * f11) * f9)) + ((f10 * f8) * f13)) - ((f12 * f5) * f13);
        float f34 = ((((((f16 * f11) * f4) - ((f14 * f5) * f4)) + ((f14 * f8) * f9)) - ((f17 * f11) * f9)) - ((f16 * f8) * f13)) + (f17 * f5 * f13);
        float f35 = ((((((f14 * f10) * f4) - ((f16 * f6) * f4)) - ((f14 * f12) * f9)) + ((f17 * f6) * f9)) + ((f16 * f12) * f13)) - ((f17 * f10) * f13);
        float f36 = ((((((f16 * f6) * f8) - ((f14 * f10) * f8)) + ((f14 * f12) * f5)) - ((f6 * f17) * f5)) - ((f16 * f12) * f11)) + (f17 * f10 * f11);
        float f37 = 1.0f / f20;
        fArr[0] = f21 * f37;
        fArr[1] = f25 * f37;
        fArr[2] = f29 * f37;
        fArr[3] = f33 * f37;
        fArr[4] = f22 * f37;
        fArr[5] = f26 * f37;
        fArr[6] = f30 * f37;
        fArr[7] = f34 * f37;
        fArr[8] = f23 * f37;
        fArr[9] = f27 * f37;
        fArr[10] = f31 * f37;
        fArr[11] = f35 * f37;
        fArr[12] = f24 * f37;
        fArr[13] = f28 * f37;
        fArr[14] = f32 * f37;
        fArr[15] = f36 * f37;
        return this;
    }

    public Matrix4 lerp(Matrix4 matrix4, float f4) {
        for (int i4 = 0; i4 < 16; i4++) {
            float[] fArr = this.val;
            fArr[i4] = (fArr[i4] * (1.0f - f4)) + (matrix4.val[i4] * f4);
        }
        return this;
    }

    public Matrix4 mul(Matrix4 matrix4) {
        mul(this.val, matrix4.val);
        return this;
    }

    public Matrix4 mulLeft(Matrix4 matrix4) {
        Matrix4 matrix42 = tmpMat;
        matrix42.set(matrix4);
        mul(matrix42.val, this.val);
        return set(matrix42);
    }

    public Matrix4 rotate(float f4, float f5, float f6, float f7) {
        if (f7 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.setFromAxis(f4, f5, f6, f7);
        return rotate(quaternion);
    }

    public Matrix4 rotate(Quaternion quaternion) {
        float f4 = quaternion.f8833x;
        float f5 = quaternion.f8834y;
        float f6 = quaternion.f8835z;
        float f7 = quaternion.f8832w;
        float f8 = f4 * f4;
        float f9 = f4 * f5;
        float f10 = f4 * f6;
        float f11 = f4 * f7;
        float f12 = f5 * f5;
        float f13 = f5 * f6;
        float f14 = f5 * f7;
        float f15 = f6 * f6;
        float f16 = f6 * f7;
        float f17 = 1.0f - ((f12 + f15) * 2.0f);
        float f18 = (f9 - f16) * 2.0f;
        float f19 = (f10 + f14) * 2.0f;
        float f20 = (f9 + f16) * 2.0f;
        float f21 = 1.0f - ((f15 + f8) * 2.0f);
        float f22 = (f13 - f11) * 2.0f;
        float f23 = (f10 - f14) * 2.0f;
        float f24 = (f13 + f11) * 2.0f;
        float f25 = 1.0f - ((f8 + f12) * 2.0f);
        float[] fArr = this.val;
        float f26 = fArr[0];
        float f27 = fArr[4];
        float f28 = fArr[8];
        float f29 = (f26 * f17) + (f27 * f20) + (f28 * f23);
        float f30 = (f26 * f18) + (f27 * f21) + (f28 * f24);
        float f31 = (f26 * f19) + (f27 * f22) + (f28 * f25);
        float f32 = fArr[1];
        float f33 = fArr[5];
        float f34 = fArr[9];
        float f35 = (f32 * f17) + (f33 * f20) + (f34 * f23);
        float f36 = (f32 * f18) + (f33 * f21) + (f34 * f24);
        float f37 = (f32 * f19) + (f33 * f22) + (f34 * f25);
        float f38 = fArr[2];
        float f39 = fArr[6];
        float f40 = fArr[10];
        float f41 = (f38 * f17) + (f39 * f20) + (f40 * f23);
        float f42 = (f38 * f18) + (f39 * f21) + (f40 * f24);
        float f43 = (f38 * f19) + (f39 * f22) + (f40 * f25);
        float f44 = fArr[3];
        float f45 = fArr[7];
        float f46 = fArr[11];
        fArr[0] = f29;
        fArr[1] = f35;
        fArr[2] = f41;
        fArr[3] = (f17 * f44) + (f20 * f45) + (f23 * f46);
        fArr[4] = f30;
        fArr[5] = f36;
        fArr[6] = f42;
        fArr[7] = (f18 * f44) + (f21 * f45) + (f24 * f46);
        fArr[8] = f31;
        fArr[9] = f37;
        fArr[10] = f43;
        fArr[11] = (f44 * f19) + (f45 * f22) + (f46 * f25);
        return this;
    }

    public Matrix4 rotate(Vector3 vector3, float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.set(vector3, f4);
        return rotate(quaternion);
    }

    public Matrix4 rotate(Vector3 vector3, Vector3 vector32) {
        return rotate(quat.setFromCross(vector3, vector32));
    }

    public Matrix4 rotateRad(float f4, float f5, float f6, float f7) {
        if (f7 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.setFromAxisRad(f4, f5, f6, f7);
        return rotate(quaternion);
    }

    public Matrix4 rotateRad(Vector3 vector3, float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        Quaternion quaternion = quat;
        quaternion.setFromAxisRad(vector3, f4);
        return rotate(quaternion);
    }

    public Matrix4 rotateTowardDirection(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = l_vez;
        vector33.set(vector3).nor();
        Vector3 vector34 = l_vex;
        vector34.set(vector3).crs(vector32).nor();
        Vector3 vector35 = l_vey;
        vector35.set(vector34).crs(vector33).nor();
        float[] fArr = this.val;
        float f4 = fArr[0];
        float f5 = vector34.f8840x;
        float f6 = fArr[4];
        float f7 = vector34.f8841y;
        float f8 = fArr[8];
        float f9 = vector34.f8842z;
        float f10 = (f4 * f5) + (f6 * f7) + (f8 * f9);
        float f11 = vector35.f8840x;
        float f12 = vector35.f8841y;
        float f13 = vector35.f8842z;
        float f14 = (f4 * f11) + (f6 * f12) + (f8 * f13);
        float f15 = vector33.f8840x;
        float f16 = vector33.f8841y;
        float f17 = vector33.f8842z;
        float f18 = (f4 * (-f15)) + (f6 * (-f16)) + (f8 * (-f17));
        float f19 = fArr[1];
        float f20 = fArr[5];
        float f21 = fArr[9];
        float f22 = (f19 * f5) + (f20 * f7) + (f21 * f9);
        float f23 = (f19 * f11) + (f20 * f12) + (f21 * f13);
        float f24 = (f19 * (-f15)) + (f20 * (-f16)) + (f21 * (-f17));
        float f25 = fArr[2];
        float f26 = fArr[6];
        float f27 = fArr[10];
        float f28 = (f25 * f5) + (f26 * f7) + (f27 * f9);
        float f29 = (f25 * f11) + (f26 * f12) + (f27 * f13);
        float f30 = (f25 * (-f15)) + (f26 * (-f16)) + (f27 * (-f17));
        float f31 = fArr[3];
        float f32 = fArr[7];
        float f33 = fArr[11];
        fArr[0] = f10;
        fArr[1] = f22;
        fArr[2] = f28;
        fArr[3] = (f5 * f31) + (f7 * f32) + (f9 * f33);
        fArr[4] = f14;
        fArr[5] = f23;
        fArr[6] = f29;
        fArr[7] = (f11 * f31) + (f12 * f32) + (f13 * f33);
        fArr[8] = f18;
        fArr[9] = f24;
        fArr[10] = f30;
        fArr[11] = (f31 * (-f15)) + (f32 * (-f16)) + (f33 * (-f17));
        return this;
    }

    public Matrix4 rotateTowardTarget(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = tmpVec;
        float f4 = vector3.f8840x;
        float[] fArr = this.val;
        vector33.set(f4 - fArr[12], vector3.f8841y - fArr[13], vector3.f8842z - fArr[14]);
        return rotateTowardDirection(vector33, vector32);
    }

    public Matrix4 scale(float f4, float f5, float f6) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f4;
        fArr[4] = fArr[4] * f5;
        fArr[8] = fArr[8] * f6;
        fArr[1] = fArr[1] * f4;
        fArr[5] = fArr[5] * f5;
        fArr[9] = fArr[9] * f6;
        fArr[2] = fArr[2] * f4;
        fArr[6] = fArr[6] * f5;
        fArr[10] = fArr[10] * f6;
        fArr[3] = fArr[3] * f4;
        fArr[7] = fArr[7] * f5;
        fArr[11] = fArr[11] * f6;
        return this;
    }

    public Matrix4 scl(float f4) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f4;
        fArr[5] = fArr[5] * f4;
        fArr[10] = fArr[10] * f4;
        return this;
    }

    public Matrix4 scl(float f4, float f5, float f6) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * f4;
        fArr[5] = fArr[5] * f5;
        fArr[10] = fArr[10] * f6;
        return this;
    }

    public Matrix4 scl(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[0] = fArr[0] * vector3.f8840x;
        fArr[5] = fArr[5] * vector3.f8841y;
        fArr[10] = fArr[10] * vector3.f8842z;
        return this;
    }

    public Matrix4 set(float f4, float f5, float f6, float f7) {
        return set(0.0f, 0.0f, 0.0f, f4, f5, f6, f7);
    }

    public Matrix4 set(float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        float f11 = f7 * 2.0f;
        float f12 = f8 * 2.0f;
        float f13 = 2.0f * f9;
        float f14 = f10 * f11;
        float f15 = f10 * f12;
        float f16 = f10 * f13;
        float f17 = f11 * f7;
        float f18 = f7 * f12;
        float f19 = f7 * f13;
        float f20 = f12 * f8;
        float f21 = f8 * f13;
        float f22 = f13 * f9;
        float[] fArr = this.val;
        fArr[0] = 1.0f - (f20 + f22);
        fArr[4] = f18 - f16;
        fArr[8] = f19 + f15;
        fArr[12] = f4;
        fArr[1] = f18 + f16;
        fArr[5] = 1.0f - (f22 + f17);
        fArr[9] = f21 - f14;
        fArr[13] = f5;
        fArr[2] = f19 - f15;
        fArr[6] = f21 + f14;
        fArr[10] = 1.0f - (f17 + f20);
        fArr[14] = f6;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 set(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        float f14 = f7 * 2.0f;
        float f15 = f8 * 2.0f;
        float f16 = 2.0f * f9;
        float f17 = f10 * f14;
        float f18 = f10 * f15;
        float f19 = f10 * f16;
        float f20 = f14 * f7;
        float f21 = f7 * f15;
        float f22 = f7 * f16;
        float f23 = f15 * f8;
        float f24 = f8 * f16;
        float f25 = f16 * f9;
        float[] fArr = this.val;
        fArr[0] = (1.0f - (f23 + f25)) * f11;
        fArr[4] = (f21 - f19) * f12;
        fArr[8] = (f22 + f18) * f13;
        fArr[12] = f4;
        fArr[1] = (f21 + f19) * f11;
        fArr[5] = (1.0f - (f25 + f20)) * f12;
        fArr[9] = (f24 - f17) * f13;
        fArr[13] = f5;
        fArr[2] = f11 * (f22 - f18);
        fArr[6] = f12 * (f24 + f17);
        fArr[10] = (1.0f - (f20 + f23)) * f13;
        fArr[14] = f6;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 set(Affine2 affine2) {
        float[] fArr = this.val;
        fArr[0] = affine2.m00;
        fArr[1] = affine2.m10;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = affine2.m01;
        fArr[5] = affine2.m11;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = affine2.m02;
        fArr[13] = affine2.m12;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 set(Matrix3 matrix3) {
        float[] fArr = this.val;
        float[] fArr2 = matrix3.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = 0.0f;
        fArr[4] = fArr2[3];
        fArr[5] = fArr2[4];
        fArr[6] = fArr2[5];
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = fArr2[6];
        fArr[13] = fArr2[7];
        fArr[14] = 0.0f;
        fArr[15] = fArr2[8];
        return this;
    }

    public Matrix4 set(Matrix4 matrix4) {
        return set(matrix4.val);
    }

    public Matrix4 set(Quaternion quaternion) {
        return set(quaternion.f8833x, quaternion.f8834y, quaternion.f8835z, quaternion.f8832w);
    }

    public Matrix4 set(Vector3 vector3, Quaternion quaternion) {
        return set(vector3.f8840x, vector3.f8841y, vector3.f8842z, quaternion.f8833x, quaternion.f8834y, quaternion.f8835z, quaternion.f8832w);
    }

    public Matrix4 set(Vector3 vector3, Quaternion quaternion, Vector3 vector32) {
        return set(vector3.f8840x, vector3.f8841y, vector3.f8842z, quaternion.f8833x, quaternion.f8834y, quaternion.f8835z, quaternion.f8832w, vector32.f8840x, vector32.f8841y, vector32.f8842z);
    }

    public Matrix4 set(Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        float[] fArr = this.val;
        fArr[0] = vector3.f8840x;
        fArr[4] = vector3.f8841y;
        fArr[8] = vector3.f8842z;
        fArr[1] = vector32.f8840x;
        fArr[5] = vector32.f8841y;
        fArr[9] = vector32.f8842z;
        fArr[2] = vector33.f8840x;
        fArr[6] = vector33.f8841y;
        fArr[10] = vector33.f8842z;
        fArr[12] = vector34.f8840x;
        fArr[13] = vector34.f8841y;
        fArr[14] = vector34.f8842z;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 set(float[] fArr) {
        float[] fArr2 = this.val;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }

    public Matrix4 setAsAffine(Affine2 affine2) {
        float[] fArr = this.val;
        fArr[0] = affine2.m00;
        fArr[1] = affine2.m10;
        fArr[4] = affine2.m01;
        fArr[5] = affine2.m11;
        fArr[12] = affine2.m02;
        fArr[13] = affine2.m12;
        return this;
    }

    public Matrix4 setAsAffine(Matrix4 matrix4) {
        float[] fArr = this.val;
        float[] fArr2 = matrix4.val;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[4] = fArr2[4];
        fArr[5] = fArr2[5];
        fArr[12] = fArr2[12];
        fArr[13] = fArr2[13];
        return this;
    }

    public Matrix4 setFromEulerAngles(float f4, float f5, float f6) {
        Quaternion quaternion = quat;
        quaternion.setEulerAngles(f4, f5, f6);
        return set(quaternion);
    }

    public Matrix4 setFromEulerAnglesRad(float f4, float f5, float f6) {
        Quaternion quaternion = quat;
        quaternion.setEulerAnglesRad(f4, f5, f6);
        return set(quaternion);
    }

    public Matrix4 setToLookAt(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = l_vez;
        vector33.set(vector3).nor();
        Vector3 vector34 = l_vex;
        vector34.set(vector3).crs(vector32).nor();
        Vector3 vector35 = l_vey;
        vector35.set(vector34).crs(vector33).nor();
        idt();
        float[] fArr = this.val;
        fArr[0] = vector34.f8840x;
        fArr[4] = vector34.f8841y;
        fArr[8] = vector34.f8842z;
        fArr[1] = vector35.f8840x;
        fArr[5] = vector35.f8841y;
        fArr[9] = vector35.f8842z;
        fArr[2] = -vector33.f8840x;
        fArr[6] = -vector33.f8841y;
        fArr[10] = -vector33.f8842z;
        return this;
    }

    public Matrix4 setToLookAt(Vector3 vector3, Vector3 vector32, Vector3 vector33) {
        Vector3 vector34 = tmpVec;
        vector34.set(vector32).sub(vector3);
        setToLookAt(vector34, vector33);
        mul(tmpMat.setToTranslation(-vector3.f8840x, -vector3.f8841y, -vector3.f8842z));
        return this;
    }

    public Matrix4 setToOrtho(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f5 - f4;
        float f11 = f7 - f6;
        float f12 = f9 - f8;
        float f13 = (-(f5 + f4)) / f10;
        float f14 = (-(f7 + f6)) / f11;
        float[] fArr = this.val;
        fArr[0] = 2.0f / f10;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 2.0f / f11;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = (-2.0f) / f12;
        fArr[11] = 0.0f;
        fArr[12] = f13;
        fArr[13] = f14;
        fArr[14] = (-(f9 + f8)) / f12;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 setToOrtho2D(float f4, float f5, float f6, float f7) {
        setToOrtho(f4, f4 + f6, f5, f5 + f7, 0.0f, 1.0f);
        return this;
    }

    public Matrix4 setToOrtho2D(float f4, float f5, float f6, float f7, float f8, float f9) {
        setToOrtho(f4, f4 + f6, f5, f5 + f7, f8, f9);
        return this;
    }

    public Matrix4 setToProjection(float f4, float f5, float f6, float f7) {
        idt();
        float tan = (float) (1.0d / Math.tan((f6 * 0.017453292519943295d) / 2.0d));
        float f8 = f4 - f5;
        float f9 = (f5 + f4) / f8;
        float f10 = ((f5 * 2.0f) * f4) / f8;
        float[] fArr = this.val;
        fArr[0] = tan / f7;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = tan;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = f9;
        fArr[11] = -1.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = f10;
        fArr[15] = 0.0f;
        return this;
    }

    public Matrix4 setToProjection(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f8 * 2.0f;
        float f11 = f5 - f4;
        float f12 = f7 - f6;
        float f13 = (f5 + f4) / f11;
        float f14 = (f7 + f6) / f12;
        float f15 = f8 - f9;
        float f16 = (f9 + f8) / f15;
        float f17 = ((f9 * 2.0f) * f8) / f15;
        float[] fArr = this.val;
        fArr[0] = f10 / f11;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = f10 / f12;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = f13;
        fArr[9] = f14;
        fArr[10] = f16;
        fArr[11] = -1.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = f17;
        fArr[15] = 0.0f;
        return this;
    }

    public Matrix4 setToRotation(float f4, float f5, float f6, float f7) {
        if (f7 != 0.0f) {
            return set(quat.setFromAxis(f4, f5, f6, f7));
        }
        idt();
        return this;
    }

    public Matrix4 setToRotation(float f4, float f5, float f6, float f7, float f8, float f9) {
        return set(quat.setFromCross(f4, f5, f6, f7, f8, f9));
    }

    public Matrix4 setToRotation(Vector3 vector3, float f4) {
        if (f4 != 0.0f) {
            return set(quat.set(vector3, f4));
        }
        idt();
        return this;
    }

    public Matrix4 setToRotation(Vector3 vector3, Vector3 vector32) {
        return set(quat.setFromCross(vector3, vector32));
    }

    public Matrix4 setToRotationRad(float f4, float f5, float f6, float f7) {
        if (f7 != 0.0f) {
            return set(quat.setFromAxisRad(f4, f5, f6, f7));
        }
        idt();
        return this;
    }

    public Matrix4 setToRotationRad(Vector3 vector3, float f4) {
        if (f4 != 0.0f) {
            return set(quat.setFromAxisRad(vector3, f4));
        }
        idt();
        return this;
    }

    public Matrix4 setToScaling(float f4, float f5, float f6) {
        idt();
        float[] fArr = this.val;
        fArr[0] = f4;
        fArr[5] = f5;
        fArr[10] = f6;
        return this;
    }

    public Matrix4 setToScaling(Vector3 vector3) {
        idt();
        float[] fArr = this.val;
        fArr[0] = vector3.f8840x;
        fArr[5] = vector3.f8841y;
        fArr[10] = vector3.f8842z;
        return this;
    }

    public Matrix4 setToTranslation(float f4, float f5, float f6) {
        idt();
        float[] fArr = this.val;
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        return this;
    }

    public Matrix4 setToTranslation(Vector3 vector3) {
        idt();
        float[] fArr = this.val;
        fArr[12] = vector3.f8840x;
        fArr[13] = vector3.f8841y;
        fArr[14] = vector3.f8842z;
        return this;
    }

    public Matrix4 setToTranslationAndScaling(float f4, float f5, float f6, float f7, float f8, float f9) {
        idt();
        float[] fArr = this.val;
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        fArr[0] = f7;
        fArr[5] = f8;
        fArr[10] = f9;
        return this;
    }

    public Matrix4 setToTranslationAndScaling(Vector3 vector3, Vector3 vector32) {
        idt();
        float[] fArr = this.val;
        fArr[12] = vector3.f8840x;
        fArr[13] = vector3.f8841y;
        fArr[14] = vector3.f8842z;
        fArr[0] = vector32.f8840x;
        fArr[5] = vector32.f8841y;
        fArr[10] = vector32.f8842z;
        return this;
    }

    public Matrix4 setToWorld(Vector3 vector3, Vector3 vector32, Vector3 vector33) {
        Vector3 vector34 = tmpForward;
        vector34.set(vector32).nor();
        Vector3 vector35 = right;
        vector35.set(vector34).crs(vector33).nor();
        Vector3 vector36 = tmpUp;
        vector36.set(vector35).crs(vector34).nor();
        set(vector35, vector36, vector34.scl(-1.0f), vector3);
        return this;
    }

    public Matrix4 setTranslation(float f4, float f5, float f6) {
        float[] fArr = this.val;
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        return this;
    }

    public Matrix4 setTranslation(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[12] = vector3.f8840x;
        fArr[13] = vector3.f8841y;
        fArr[14] = vector3.f8842z;
        return this;
    }

    public Matrix4 toNormalMatrix() {
        float[] fArr = this.val;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        return inv().tra();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ଚ"));
        sb.append(this.val[0]);
        String s4 = Application.s("ଛ");
        sb.append(s4);
        sb.append(this.val[4]);
        sb.append(s4);
        sb.append(this.val[8]);
        sb.append(s4);
        sb.append(this.val[12]);
        String s5 = Application.s("ଜ");
        sb.append(s5);
        sb.append(this.val[1]);
        sb.append(s4);
        sb.append(this.val[5]);
        sb.append(s4);
        sb.append(this.val[9]);
        sb.append(s4);
        sb.append(this.val[13]);
        sb.append(s5);
        sb.append(this.val[2]);
        sb.append(s4);
        sb.append(this.val[6]);
        sb.append(s4);
        sb.append(this.val[10]);
        sb.append(s4);
        sb.append(this.val[14]);
        sb.append(s5);
        sb.append(this.val[3]);
        sb.append(s4);
        sb.append(this.val[7]);
        sb.append(s4);
        sb.append(this.val[11]);
        sb.append(s4);
        sb.append(this.val[15]);
        sb.append(Application.s("ଝ"));
        return sb.toString();
    }

    public Matrix4 tra() {
        float[] fArr = this.val;
        float f4 = fArr[4];
        float f5 = fArr[8];
        float f6 = fArr[12];
        float f7 = fArr[9];
        float f8 = fArr[13];
        float f9 = fArr[14];
        fArr[4] = fArr[1];
        fArr[8] = fArr[2];
        fArr[12] = fArr[3];
        fArr[1] = f4;
        fArr[9] = fArr[6];
        fArr[13] = fArr[7];
        fArr[2] = f5;
        fArr[6] = f7;
        fArr[14] = fArr[11];
        fArr[3] = f6;
        fArr[7] = f8;
        fArr[11] = f9;
        return this;
    }

    public Matrix4 translate(float f4, float f5, float f6) {
        float[] fArr = this.val;
        fArr[12] = fArr[12] + (fArr[0] * f4) + (fArr[4] * f5) + (fArr[8] * f6);
        fArr[13] = fArr[13] + (fArr[1] * f4) + (fArr[5] * f5) + (fArr[9] * f6);
        fArr[14] = fArr[14] + (fArr[2] * f4) + (fArr[6] * f5) + (fArr[10] * f6);
        fArr[15] = fArr[15] + (fArr[3] * f4) + (fArr[7] * f5) + (fArr[11] * f6);
        return this;
    }

    public Matrix4 translate(Vector3 vector3) {
        return translate(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public Matrix4 trn(float f4, float f5, float f6) {
        float[] fArr = this.val;
        fArr[12] = fArr[12] + f4;
        fArr[13] = fArr[13] + f5;
        fArr[14] = fArr[14] + f6;
        return this;
    }

    public Matrix4 trn(Vector3 vector3) {
        float[] fArr = this.val;
        fArr[12] = fArr[12] + vector3.f8840x;
        fArr[13] = fArr[13] + vector3.f8841y;
        fArr[14] = fArr[14] + vector3.f8842z;
        return this;
    }
}
