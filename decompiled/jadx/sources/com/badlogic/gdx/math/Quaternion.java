package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Quaternion implements Serializable {
    private static final long serialVersionUID = -7661875440774897168L;
    private static Quaternion tmp1 = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);
    private static Quaternion tmp2 = new Quaternion(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: w, reason: collision with root package name */
    public float f8832w;

    /* renamed from: x, reason: collision with root package name */
    public float f8833x;

    /* renamed from: y, reason: collision with root package name */
    public float f8834y;

    /* renamed from: z, reason: collision with root package name */
    public float f8835z;

    public Quaternion() {
        idt();
    }

    public Quaternion(float f4, float f5, float f6, float f7) {
        set(f4, f5, f6, f7);
    }

    public Quaternion(Quaternion quaternion) {
        set(quaternion);
    }

    public Quaternion(Vector3 vector3, float f4) {
        set(vector3, f4);
    }

    public static final float dot(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        return (f4 * f8) + (f5 * f9) + (f6 * f10) + (f7 * f11);
    }

    public static final float len(float f4, float f5, float f6, float f7) {
        return (float) Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6) + (f7 * f7));
    }

    public static final float len2(float f4, float f5, float f6, float f7) {
        return (f4 * f4) + (f5 * f5) + (f6 * f6) + (f7 * f7);
    }

    public Quaternion add(float f4, float f5, float f6, float f7) {
        this.f8833x += f4;
        this.f8834y += f5;
        this.f8835z += f6;
        this.f8832w += f7;
        return this;
    }

    public Quaternion add(Quaternion quaternion) {
        this.f8833x += quaternion.f8833x;
        this.f8834y += quaternion.f8834y;
        this.f8835z += quaternion.f8835z;
        this.f8832w += quaternion.f8832w;
        return this;
    }

    public Quaternion conjugate() {
        this.f8833x = -this.f8833x;
        this.f8834y = -this.f8834y;
        this.f8835z = -this.f8835z;
        return this;
    }

    public Quaternion cpy() {
        return new Quaternion(this);
    }

    public float dot(float f4, float f5, float f6, float f7) {
        return (this.f8833x * f4) + (this.f8834y * f5) + (this.f8835z * f6) + (this.f8832w * f7);
    }

    public float dot(Quaternion quaternion) {
        return (this.f8833x * quaternion.f8833x) + (this.f8834y * quaternion.f8834y) + (this.f8835z * quaternion.f8835z) + (this.f8832w * quaternion.f8832w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Quaternion)) {
            return false;
        }
        Quaternion quaternion = (Quaternion) obj;
        return NumberUtils.floatToRawIntBits(this.f8832w) == NumberUtils.floatToRawIntBits(quaternion.f8832w) && NumberUtils.floatToRawIntBits(this.f8833x) == NumberUtils.floatToRawIntBits(quaternion.f8833x) && NumberUtils.floatToRawIntBits(this.f8834y) == NumberUtils.floatToRawIntBits(quaternion.f8834y) && NumberUtils.floatToRawIntBits(this.f8835z) == NumberUtils.floatToRawIntBits(quaternion.f8835z);
    }

    public Quaternion exp(float f4) {
        float len = len();
        double d3 = len;
        float pow = (float) Math.pow(d3, f4);
        float acos = (float) Math.acos(this.f8832w / len);
        float sin = ((double) Math.abs(acos)) < 0.001d ? (pow * f4) / len : (float) ((pow * Math.sin(f4 * acos)) / (d3 * Math.sin(acos)));
        this.f8832w = (float) (pow * Math.cos(f4 * acos));
        this.f8833x *= sin;
        this.f8834y *= sin;
        this.f8835z *= sin;
        nor();
        return this;
    }

    public float getAngle() {
        return getAngleRad() * 57.295776f;
    }

    public float getAngleAround(float f4, float f5, float f6) {
        return getAngleAroundRad(f4, f5, f6) * 57.295776f;
    }

    public float getAngleAround(Vector3 vector3) {
        return getAngleAround(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public float getAngleAroundRad(float f4, float f5, float f6) {
        float dot = Vector3.dot(this.f8833x, this.f8834y, this.f8835z, f4, f5, f6);
        if (MathUtils.isZero(len2(f4 * dot, f5 * dot, f6 * dot, this.f8832w))) {
            return 0.0f;
        }
        return (float) (Math.acos(MathUtils.clamp((float) ((dot < 0.0f ? -this.f8832w : this.f8832w) / Math.sqrt(r7)), -1.0f, 1.0f)) * 2.0d);
    }

    public float getAngleAroundRad(Vector3 vector3) {
        return getAngleAroundRad(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public float getAngleRad() {
        float f4 = this.f8832w;
        if (f4 > 1.0f) {
            f4 /= len();
        }
        return (float) (Math.acos(f4) * 2.0d);
    }

    public float getAxisAngle(Vector3 vector3) {
        return getAxisAngleRad(vector3) * 57.295776f;
    }

    public float getAxisAngleRad(Vector3 vector3) {
        if (this.f8832w > 1.0f) {
            nor();
        }
        float acos = (float) (Math.acos(this.f8832w) * 2.0d);
        float f4 = this.f8832w;
        double sqrt = Math.sqrt(1.0f - (f4 * f4));
        if (sqrt < 9.999999974752427E-7d) {
            vector3.f8840x = this.f8833x;
            vector3.f8841y = this.f8834y;
            vector3.f8842z = this.f8835z;
        } else {
            vector3.f8840x = (float) (this.f8833x / sqrt);
            vector3.f8841y = (float) (this.f8834y / sqrt);
            vector3.f8842z = (float) (this.f8835z / sqrt);
        }
        return acos;
    }

    public int getGimbalPole() {
        float f4 = (this.f8834y * this.f8833x) + (this.f8835z * this.f8832w);
        if (f4 > 0.499f) {
            return 1;
        }
        return f4 < -0.499f ? -1 : 0;
    }

    public float getPitch() {
        return getPitchRad() * 57.295776f;
    }

    public float getPitchRad() {
        int gimbalPole = getGimbalPole();
        return gimbalPole == 0 ? (float) Math.asin(MathUtils.clamp(((this.f8832w * this.f8833x) - (this.f8835z * this.f8834y)) * 2.0f, -1.0f, 1.0f)) : gimbalPole * 3.1415927f * 0.5f;
    }

    public float getRoll() {
        return getRollRad() * 57.295776f;
    }

    public float getRollRad() {
        int gimbalPole = getGimbalPole();
        if (gimbalPole != 0) {
            return gimbalPole * 2.0f * MathUtils.atan2(this.f8834y, this.f8832w);
        }
        float f4 = this.f8832w;
        float f5 = this.f8835z;
        float f6 = this.f8834y;
        float f7 = this.f8833x;
        return MathUtils.atan2(((f4 * f5) + (f6 * f7)) * 2.0f, 1.0f - (((f7 * f7) + (f5 * f5)) * 2.0f));
    }

    public void getSwingTwist(float f4, float f5, float f6, Quaternion quaternion, Quaternion quaternion2) {
        float dot = Vector3.dot(this.f8833x, this.f8834y, this.f8835z, f4, f5, f6);
        quaternion2.set(f4 * dot, f5 * dot, f6 * dot, this.f8832w).nor();
        if (dot < 0.0f) {
            quaternion2.mul(-1.0f);
        }
        quaternion.set(quaternion2).conjugate().mulLeft(this);
    }

    public void getSwingTwist(Vector3 vector3, Quaternion quaternion, Quaternion quaternion2) {
        getSwingTwist(vector3.f8840x, vector3.f8841y, vector3.f8842z, quaternion, quaternion2);
    }

    public float getYaw() {
        return getYawRad() * 57.295776f;
    }

    public float getYawRad() {
        if (getGimbalPole() != 0) {
            return 0.0f;
        }
        float f4 = this.f8834y;
        float f5 = this.f8832w * f4;
        float f6 = this.f8833x;
        return MathUtils.atan2((f5 + (this.f8835z * f6)) * 2.0f, 1.0f - (((f4 * f4) + (f6 * f6)) * 2.0f));
    }

    public int hashCode() {
        return ((((((NumberUtils.floatToRawIntBits(this.f8832w) + 31) * 31) + NumberUtils.floatToRawIntBits(this.f8833x)) * 31) + NumberUtils.floatToRawIntBits(this.f8834y)) * 31) + NumberUtils.floatToRawIntBits(this.f8835z);
    }

    public Quaternion idt() {
        return set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public boolean isIdentity() {
        return MathUtils.isZero(this.f8833x) && MathUtils.isZero(this.f8834y) && MathUtils.isZero(this.f8835z) && MathUtils.isEqual(this.f8832w, 1.0f);
    }

    public boolean isIdentity(float f4) {
        return MathUtils.isZero(this.f8833x, f4) && MathUtils.isZero(this.f8834y, f4) && MathUtils.isZero(this.f8835z, f4) && MathUtils.isEqual(this.f8832w, 1.0f, f4);
    }

    public float len() {
        float f4 = this.f8833x;
        float f5 = this.f8834y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.f8835z;
        float f8 = f6 + (f7 * f7);
        float f9 = this.f8832w;
        return (float) Math.sqrt(f8 + (f9 * f9));
    }

    public float len2() {
        float f4 = this.f8833x;
        float f5 = this.f8834y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.f8835z;
        float f8 = f6 + (f7 * f7);
        float f9 = this.f8832w;
        return f8 + (f9 * f9);
    }

    public Quaternion mul(float f4) {
        this.f8833x *= f4;
        this.f8834y *= f4;
        this.f8835z *= f4;
        this.f8832w *= f4;
        return this;
    }

    public Quaternion mul(float f4, float f5, float f6, float f7) {
        float f8 = this.f8832w;
        float f9 = this.f8833x;
        float f10 = this.f8834y;
        float f11 = this.f8835z;
        this.f8833x = (((f8 * f4) + (f9 * f7)) + (f10 * f6)) - (f11 * f5);
        this.f8834y = (((f8 * f5) + (f10 * f7)) + (f11 * f4)) - (f9 * f6);
        this.f8835z = (((f8 * f6) + (f11 * f7)) + (f9 * f5)) - (f10 * f4);
        this.f8832w = (((f8 * f7) - (f9 * f4)) - (f10 * f5)) - (f11 * f6);
        return this;
    }

    public Quaternion mul(Quaternion quaternion) {
        float f4 = this.f8832w;
        float f5 = quaternion.f8833x;
        float f6 = this.f8833x;
        float f7 = quaternion.f8832w;
        float f8 = this.f8834y;
        float f9 = quaternion.f8835z;
        float f10 = this.f8835z;
        float f11 = quaternion.f8834y;
        this.f8833x = (((f4 * f5) + (f6 * f7)) + (f8 * f9)) - (f10 * f11);
        this.f8834y = (((f4 * f11) + (f8 * f7)) + (f10 * f5)) - (f6 * f9);
        this.f8835z = (((f4 * f9) + (f10 * f7)) + (f6 * f11)) - (f8 * f5);
        this.f8832w = (((f4 * f7) - (f6 * f5)) - (f8 * f11)) - (f10 * f9);
        return this;
    }

    public Quaternion mulLeft(float f4, float f5, float f6, float f7) {
        float f8 = this.f8833x;
        float f9 = this.f8832w;
        float f10 = this.f8835z;
        float f11 = this.f8834y;
        this.f8833x = (((f7 * f8) + (f4 * f9)) + (f5 * f10)) - (f6 * f11);
        this.f8834y = (((f7 * f11) + (f5 * f9)) + (f6 * f8)) - (f4 * f10);
        this.f8835z = (((f7 * f10) + (f6 * f9)) + (f4 * f11)) - (f5 * f8);
        this.f8832w = (((f7 * f9) - (f4 * f8)) - (f5 * f11)) - (f6 * f10);
        return this;
    }

    public Quaternion mulLeft(Quaternion quaternion) {
        float f4 = quaternion.f8832w;
        float f5 = this.f8833x;
        float f6 = quaternion.f8833x;
        float f7 = this.f8832w;
        float f8 = quaternion.f8834y;
        float f9 = this.f8835z;
        float f10 = quaternion.f8835z;
        float f11 = this.f8834y;
        this.f8833x = (((f4 * f5) + (f6 * f7)) + (f8 * f9)) - (f10 * f11);
        this.f8834y = (((f4 * f11) + (f8 * f7)) + (f10 * f5)) - (f6 * f9);
        this.f8835z = (((f4 * f9) + (f10 * f7)) + (f6 * f11)) - (f8 * f5);
        this.f8832w = (((f4 * f7) - (f6 * f5)) - (f8 * f11)) - (f10 * f9);
        return this;
    }

    public Quaternion nor() {
        float len2 = len2();
        if (len2 != 0.0f && !MathUtils.isEqual(len2, 1.0f)) {
            float sqrt = (float) Math.sqrt(len2);
            this.f8832w /= sqrt;
            this.f8833x /= sqrt;
            this.f8834y /= sqrt;
            this.f8835z /= sqrt;
        }
        return this;
    }

    public Quaternion set(float f4, float f5, float f6, float f7) {
        this.f8833x = f4;
        this.f8834y = f5;
        this.f8835z = f6;
        this.f8832w = f7;
        return this;
    }

    public Quaternion set(Quaternion quaternion) {
        return set(quaternion.f8833x, quaternion.f8834y, quaternion.f8835z, quaternion.f8832w);
    }

    public Quaternion set(Vector3 vector3, float f4) {
        return setFromAxis(vector3.f8840x, vector3.f8841y, vector3.f8842z, f4);
    }

    public Quaternion setEulerAngles(float f4, float f5, float f6) {
        return setEulerAnglesRad(f4 * 0.017453292f, f5 * 0.017453292f, f6 * 0.017453292f);
    }

    public Quaternion setEulerAnglesRad(float f4, float f5, float f6) {
        double d3 = f6 * 0.5f;
        float sin = (float) Math.sin(d3);
        float cos = (float) Math.cos(d3);
        double d4 = f5 * 0.5f;
        float sin2 = (float) Math.sin(d4);
        float cos2 = (float) Math.cos(d4);
        double d5 = f4 * 0.5f;
        float sin3 = (float) Math.sin(d5);
        float cos3 = (float) Math.cos(d5);
        float f7 = cos3 * sin2;
        float f8 = sin3 * cos2;
        float f9 = cos3 * cos2;
        float f10 = sin3 * sin2;
        this.f8833x = (f7 * cos) + (f8 * sin);
        this.f8834y = (f8 * cos) - (f7 * sin);
        this.f8835z = (f9 * sin) - (f10 * cos);
        this.f8832w = (f9 * cos) + (f10 * sin);
        return this;
    }

    public Quaternion setFromAxes(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        return setFromAxes(false, f4, f5, f6, f7, f8, f9, f10, f11, f12);
    }

    public Quaternion setFromAxes(boolean z4, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        if (z4) {
            float len = 1.0f / Vector3.len(f4, f5, f6);
            float len2 = 1.0f / Vector3.len(f7, f8, f9);
            float len3 = 1.0f / Vector3.len(f10, f11, f12);
            f4 *= len;
            f5 *= len;
            f6 *= len;
            f7 *= len2;
            f8 *= len2;
            f9 *= len2;
            f10 *= len3;
            f11 *= len3;
            f12 *= len3;
        }
        if (f4 + f8 + f12 >= 0.0f) {
            float sqrt = (float) Math.sqrt(r6 + 1.0f);
            this.f8832w = sqrt * 0.5f;
            float f13 = 0.5f / sqrt;
            this.f8833x = (f11 - f9) * f13;
            this.f8834y = (f6 - f10) * f13;
            this.f8835z = (f7 - f5) * f13;
        } else if (f4 > f8 && f4 > f12) {
            float sqrt2 = (float) Math.sqrt(((f4 + 1.0d) - f8) - f12);
            this.f8833x = sqrt2 * 0.5f;
            float f14 = 0.5f / sqrt2;
            this.f8834y = (f7 + f5) * f14;
            this.f8835z = (f6 + f10) * f14;
            this.f8832w = (f11 - f9) * f14;
        } else if (f8 > f12) {
            float sqrt3 = (float) Math.sqrt(((f8 + 1.0d) - f4) - f12);
            this.f8834y = sqrt3 * 0.5f;
            float f15 = 0.5f / sqrt3;
            this.f8833x = (f7 + f5) * f15;
            this.f8835z = (f11 + f9) * f15;
            this.f8832w = (f6 - f10) * f15;
        } else {
            float sqrt4 = (float) Math.sqrt(((f12 + 1.0d) - f4) - f8);
            this.f8835z = sqrt4 * 0.5f;
            float f16 = 0.5f / sqrt4;
            this.f8833x = (f6 + f10) * f16;
            this.f8834y = (f11 + f9) * f16;
            this.f8832w = (f7 - f5) * f16;
        }
        return this;
    }

    public Quaternion setFromAxis(float f4, float f5, float f6, float f7) {
        return setFromAxisRad(f4, f5, f6, f7 * 0.017453292f);
    }

    public Quaternion setFromAxis(Vector3 vector3, float f4) {
        return setFromAxis(vector3.f8840x, vector3.f8841y, vector3.f8842z, f4);
    }

    public Quaternion setFromAxisRad(float f4, float f5, float f6, float f7) {
        float len = Vector3.len(f4, f5, f6);
        if (len == 0.0f) {
            return idt();
        }
        float f8 = 1.0f / len;
        double d3 = (f7 < 0.0f ? 6.2831855f - ((-f7) % 6.2831855f) : f7 % 6.2831855f) / 2.0f;
        float sin = (float) Math.sin(d3);
        return set(f4 * f8 * sin, f5 * f8 * sin, f8 * f6 * sin, (float) Math.cos(d3)).nor();
    }

    public Quaternion setFromAxisRad(Vector3 vector3, float f4) {
        return setFromAxisRad(vector3.f8840x, vector3.f8841y, vector3.f8842z, f4);
    }

    public Quaternion setFromCross(float f4, float f5, float f6, float f7, float f8, float f9) {
        return setFromAxisRad((f5 * f9) - (f6 * f8), (f6 * f7) - (f9 * f4), (f4 * f8) - (f5 * f7), (float) Math.acos(MathUtils.clamp(Vector3.dot(f4, f5, f6, f7, f8, f9), -1.0f, 1.0f)));
    }

    public Quaternion setFromCross(Vector3 vector3, Vector3 vector32) {
        float acos = (float) Math.acos(MathUtils.clamp(vector3.dot(vector32), -1.0f, 1.0f));
        float f4 = vector3.f8841y;
        float f5 = vector32.f8842z;
        float f6 = vector3.f8842z;
        float f7 = vector32.f8841y;
        float f8 = vector32.f8840x;
        float f9 = vector3.f8840x;
        return setFromAxisRad((f4 * f5) - (f6 * f7), (f6 * f8) - (f5 * f9), (f9 * f7) - (f4 * f8), acos);
    }

    public Quaternion setFromMatrix(Matrix3 matrix3) {
        return setFromMatrix(false, matrix3);
    }

    public Quaternion setFromMatrix(Matrix4 matrix4) {
        return setFromMatrix(false, matrix4);
    }

    public Quaternion setFromMatrix(boolean z4, Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        return setFromAxes(z4, fArr[0], fArr[3], fArr[6], fArr[1], fArr[4], fArr[7], fArr[2], fArr[5], fArr[8]);
    }

    public Quaternion setFromMatrix(boolean z4, Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        return setFromAxes(z4, fArr[0], fArr[4], fArr[8], fArr[1], fArr[5], fArr[9], fArr[2], fArr[6], fArr[10]);
    }

    public Quaternion slerp(Quaternion quaternion, float f4) {
        float f5 = (this.f8833x * quaternion.f8833x) + (this.f8834y * quaternion.f8834y) + (this.f8835z * quaternion.f8835z) + (this.f8832w * quaternion.f8832w);
        if (f5 < 0.0f) {
            f5 = -f5;
        }
        float f6 = 1.0f - f4;
        if (1.0f - f5 > 0.1d) {
            float sin = 1.0f / ((float) Math.sin((float) Math.acos(f5)));
            f6 = ((float) Math.sin(f6 * r0)) * sin;
            f4 = ((float) Math.sin(f4 * r0)) * sin;
        }
        if (f5 < 0.0f) {
            f4 = -f4;
        }
        this.f8833x = (this.f8833x * f6) + (quaternion.f8833x * f4);
        this.f8834y = (this.f8834y * f6) + (quaternion.f8834y * f4);
        this.f8835z = (this.f8835z * f6) + (quaternion.f8835z * f4);
        this.f8832w = (f6 * this.f8832w) + (f4 * quaternion.f8832w);
        return this;
    }

    public Quaternion slerp(Quaternion[] quaternionArr) {
        float length = 1.0f / quaternionArr.length;
        set(quaternionArr[0]).exp(length);
        for (int i4 = 1; i4 < quaternionArr.length; i4++) {
            mul(tmp1.set(quaternionArr[i4]).exp(length));
        }
        nor();
        return this;
    }

    public Quaternion slerp(Quaternion[] quaternionArr, float[] fArr) {
        set(quaternionArr[0]).exp(fArr[0]);
        for (int i4 = 1; i4 < quaternionArr.length; i4++) {
            mul(tmp1.set(quaternionArr[i4]).exp(fArr[i4]));
        }
        nor();
        return this;
    }

    public void toMatrix(float[] fArr) {
        float f4 = this.f8833x;
        float f5 = f4 * f4;
        float f6 = this.f8834y;
        float f7 = f4 * f6;
        float f8 = this.f8835z;
        float f9 = f4 * f8;
        float f10 = this.f8832w;
        float f11 = f4 * f10;
        float f12 = f6 * f6;
        float f13 = f6 * f8;
        float f14 = f6 * f10;
        float f15 = f8 * f8;
        float f16 = f8 * f10;
        fArr[0] = 1.0f - ((f12 + f15) * 2.0f);
        fArr[4] = (f7 - f16) * 2.0f;
        fArr[8] = (f9 + f14) * 2.0f;
        fArr[12] = 0.0f;
        fArr[1] = (f7 + f16) * 2.0f;
        fArr[5] = 1.0f - ((f15 + f5) * 2.0f);
        fArr[9] = (f13 - f11) * 2.0f;
        fArr[13] = 0.0f;
        fArr[2] = (f9 - f14) * 2.0f;
        fArr[6] = (f13 + f11) * 2.0f;
        fArr[10] = 1.0f - ((f5 + f12) * 2.0f);
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ଦ"));
        sb.append(this.f8833x);
        String s4 = Application.s("ଧ");
        sb.append(s4);
        sb.append(this.f8834y);
        sb.append(s4);
        sb.append(this.f8835z);
        sb.append(s4);
        sb.append(this.f8832w);
        sb.append(Application.s("ନ"));
        return sb.toString();
    }

    public Vector3 transform(Vector3 vector3) {
        tmp2.set(this);
        tmp2.conjugate();
        tmp2.mulLeft(tmp1.set(vector3.f8840x, vector3.f8841y, vector3.f8842z, 0.0f)).mulLeft(this);
        Quaternion quaternion = tmp2;
        vector3.f8840x = quaternion.f8833x;
        vector3.f8841y = quaternion.f8834y;
        vector3.f8842z = quaternion.f8835z;
        return vector3;
    }
}
