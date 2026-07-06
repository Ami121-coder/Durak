package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Vector3 implements Serializable, Vector<Vector3> {
    private static final long serialVersionUID = 3840054589595372522L;

    /* renamed from: x, reason: collision with root package name */
    public float f8840x;

    /* renamed from: y, reason: collision with root package name */
    public float f8841y;

    /* renamed from: z, reason: collision with root package name */
    public float f8842z;
    public static final Vector3 X = new Vector3(1.0f, 0.0f, 0.0f);
    public static final Vector3 Y = new Vector3(0.0f, 1.0f, 0.0f);
    public static final Vector3 Z = new Vector3(0.0f, 0.0f, 1.0f);
    public static final Vector3 Zero = new Vector3(0.0f, 0.0f, 0.0f);
    private static final Matrix4 tmpMat = new Matrix4();

    public Vector3() {
    }

    public Vector3(float f4, float f5, float f6) {
        set(f4, f5, f6);
    }

    public Vector3(Vector2 vector2, float f4) {
        set(vector2.f8838x, vector2.f8839y, f4);
    }

    public Vector3(Vector3 vector3) {
        set(vector3);
    }

    public Vector3(float[] fArr) {
        set(fArr[0], fArr[1], fArr[2]);
    }

    public static float dot(float f4, float f5, float f6, float f7, float f8, float f9) {
        return (f4 * f7) + (f5 * f8) + (f6 * f9);
    }

    public static float dst(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f7 - f4;
        float f11 = f8 - f5;
        float f12 = f9 - f6;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12));
    }

    public static float dst2(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f7 - f4;
        float f11 = f8 - f5;
        float f12 = f9 - f6;
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public static float len(float f4, float f5, float f6) {
        return (float) Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6));
    }

    public static float len2(float f4, float f5, float f6) {
        return (f4 * f4) + (f5 * f5) + (f6 * f6);
    }

    public Vector3 add(float f4) {
        return set(this.f8840x + f4, this.f8841y + f4, this.f8842z + f4);
    }

    public Vector3 add(float f4, float f5, float f6) {
        return set(this.f8840x + f4, this.f8841y + f5, this.f8842z + f6);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 add(Vector3 vector3) {
        return add(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 clamp(float f4, float f5) {
        float len2 = len2();
        if (len2 == 0.0f) {
            return this;
        }
        if (len2 > f5 * f5) {
            return scl((float) Math.sqrt(r4 / len2));
        }
        return len2 < f4 * f4 ? scl((float) Math.sqrt(r3 / len2)) : this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 cpy() {
        return new Vector3(this);
    }

    public Vector3 crs(float f4, float f5, float f6) {
        float f7 = this.f8841y;
        float f8 = this.f8842z;
        float f9 = (f7 * f6) - (f8 * f5);
        float f10 = this.f8840x;
        return set(f9, (f8 * f4) - (f6 * f10), (f10 * f5) - (f7 * f4));
    }

    public Vector3 crs(Vector3 vector3) {
        float f4 = this.f8841y;
        float f5 = vector3.f8842z;
        float f6 = this.f8842z;
        float f7 = vector3.f8841y;
        float f8 = (f4 * f5) - (f6 * f7);
        float f9 = vector3.f8840x;
        float f10 = this.f8840x;
        return set(f8, (f6 * f9) - (f5 * f10), (f10 * f7) - (f4 * f9));
    }

    public float dot(float f4, float f5, float f6) {
        return (this.f8840x * f4) + (this.f8841y * f5) + (this.f8842z * f6);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dot(Vector3 vector3) {
        return (this.f8840x * vector3.f8840x) + (this.f8841y * vector3.f8841y) + (this.f8842z * vector3.f8842z);
    }

    public float dst(float f4, float f5, float f6) {
        float f7 = f4 - this.f8840x;
        float f8 = f5 - this.f8841y;
        float f9 = f6 - this.f8842z;
        return (float) Math.sqrt((f7 * f7) + (f8 * f8) + (f9 * f9));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst(Vector3 vector3) {
        float f4 = vector3.f8840x - this.f8840x;
        float f5 = vector3.f8841y - this.f8841y;
        float f6 = vector3.f8842z - this.f8842z;
        return (float) Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6));
    }

    public float dst2(float f4, float f5, float f6) {
        float f7 = f4 - this.f8840x;
        float f8 = f5 - this.f8841y;
        float f9 = f6 - this.f8842z;
        return (f7 * f7) + (f8 * f8) + (f9 * f9);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst2(Vector3 vector3) {
        float f4 = vector3.f8840x - this.f8840x;
        float f5 = vector3.f8841y - this.f8841y;
        float f6 = vector3.f8842z - this.f8842z;
        return (f4 * f4) + (f5 * f5) + (f6 * f6);
    }

    public boolean epsilonEquals(float f4, float f5, float f6) {
        return epsilonEquals(f4, f5, f6, 1.0E-6f);
    }

    public boolean epsilonEquals(float f4, float f5, float f6, float f7) {
        return Math.abs(f4 - this.f8840x) <= f7 && Math.abs(f5 - this.f8841y) <= f7 && Math.abs(f6 - this.f8842z) <= f7;
    }

    public boolean epsilonEquals(Vector3 vector3) {
        return epsilonEquals(vector3, 1.0E-6f);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean epsilonEquals(Vector3 vector3, float f4) {
        return vector3 != null && Math.abs(vector3.f8840x - this.f8840x) <= f4 && Math.abs(vector3.f8841y - this.f8841y) <= f4 && Math.abs(vector3.f8842z - this.f8842z) <= f4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector3 vector3 = (Vector3) obj;
        return NumberUtils.floatToIntBits(this.f8840x) == NumberUtils.floatToIntBits(vector3.f8840x) && NumberUtils.floatToIntBits(this.f8841y) == NumberUtils.floatToIntBits(vector3.f8841y) && NumberUtils.floatToIntBits(this.f8842z) == NumberUtils.floatToIntBits(vector3.f8842z);
    }

    public Vector3 fromString(String str) {
        int indexOf = str.indexOf(44, 1);
        int i4 = indexOf + 1;
        int indexOf2 = str.indexOf(44, i4);
        if (indexOf != -1 && indexOf2 != -1 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            try {
                return set(Float.parseFloat(str.substring(1, indexOf)), Float.parseFloat(str.substring(i4, indexOf2)), Float.parseFloat(str.substring(indexOf2 + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException(Application.s("ମ") + str);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean hasOppositeDirection(Vector3 vector3) {
        return dot(vector3) < 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean hasSameDirection(Vector3 vector3) {
        return dot(vector3) > 0.0f;
    }

    public int hashCode() {
        return ((((NumberUtils.floatToIntBits(this.f8840x) + 31) * 31) + NumberUtils.floatToIntBits(this.f8841y)) * 31) + NumberUtils.floatToIntBits(this.f8842z);
    }

    public boolean idt(Vector3 vector3) {
        return this.f8840x == vector3.f8840x && this.f8841y == vector3.f8841y && this.f8842z == vector3.f8842z;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 interpolate(Vector3 vector3, float f4, Interpolation interpolation) {
        return lerp(vector3, interpolation.apply(0.0f, 1.0f, f4));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinear(Vector3 vector3) {
        return isOnLine(vector3) && hasSameDirection(vector3);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinear(Vector3 vector3, float f4) {
        return isOnLine(vector3, f4) && hasSameDirection(vector3);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinearOpposite(Vector3 vector3) {
        return isOnLine(vector3) && hasOppositeDirection(vector3);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinearOpposite(Vector3 vector3, float f4) {
        return isOnLine(vector3, f4) && hasOppositeDirection(vector3);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isOnLine(Vector3 vector3) {
        float f4 = this.f8841y;
        float f5 = vector3.f8842z;
        float f6 = this.f8842z;
        float f7 = vector3.f8841y;
        float f8 = (f4 * f5) - (f6 * f7);
        float f9 = vector3.f8840x;
        float f10 = this.f8840x;
        return len2(f8, (f6 * f9) - (f5 * f10), (f10 * f7) - (f4 * f9)) <= 1.0E-6f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isOnLine(Vector3 vector3, float f4) {
        float f5 = this.f8841y;
        float f6 = vector3.f8842z;
        float f7 = this.f8842z;
        float f8 = vector3.f8841y;
        float f9 = (f5 * f6) - (f7 * f8);
        float f10 = vector3.f8840x;
        float f11 = this.f8840x;
        return len2(f9, (f7 * f10) - (f6 * f11), (f11 * f8) - (f5 * f10)) <= f4;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isPerpendicular(Vector3 vector3) {
        return MathUtils.isZero(dot(vector3));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isPerpendicular(Vector3 vector3, float f4) {
        return MathUtils.isZero(dot(vector3), f4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isUnit() {
        return isUnit(1.0E-9f);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isUnit(float f4) {
        return Math.abs(len2() - 1.0f) < f4;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isZero() {
        return this.f8840x == 0.0f && this.f8841y == 0.0f && this.f8842z == 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isZero(float f4) {
        return len2() < f4;
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len() {
        float f4 = this.f8840x;
        float f5 = this.f8841y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.f8842z;
        return (float) Math.sqrt(f6 + (f7 * f7));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len2() {
        float f4 = this.f8840x;
        float f5 = this.f8841y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.f8842z;
        return f6 + (f7 * f7);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 lerp(Vector3 vector3, float f4) {
        float f5 = this.f8840x;
        this.f8840x = f5 + ((vector3.f8840x - f5) * f4);
        float f6 = this.f8841y;
        this.f8841y = f6 + ((vector3.f8841y - f6) * f4);
        float f7 = this.f8842z;
        this.f8842z = f7 + (f4 * (vector3.f8842z - f7));
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 limit(float f4) {
        return limit2(f4 * f4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 limit2(float f4) {
        if (len2() > f4) {
            scl((float) Math.sqrt(f4 / r0));
        }
        return this;
    }

    public Vector3 mul(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[3] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[6] * f8), (fArr[1] * f4) + (fArr[4] * f6) + (fArr[7] * f8), (f4 * fArr[2]) + (f6 * fArr[5]) + (f8 * fArr[8]));
    }

    public Vector3 mul(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[4] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[8] * f8) + fArr[12], (fArr[1] * f4) + (fArr[5] * f6) + (fArr[9] * f8) + fArr[13], (f4 * fArr[2]) + (f6 * fArr[6]) + (f8 * fArr[10]) + fArr[14]);
    }

    public Vector3 mul(Quaternion quaternion) {
        return quaternion.transform(this);
    }

    public Vector3 mul4x3(float[] fArr) {
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[3] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[6] * f8) + fArr[9], (fArr[1] * f4) + (fArr[4] * f6) + (fArr[7] * f8) + fArr[10], (f4 * fArr[2]) + (f6 * fArr[5]) + (f8 * fArr[8]) + fArr[11]);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 mulAdd(Vector3 vector3, float f4) {
        this.f8840x += vector3.f8840x * f4;
        this.f8841y += vector3.f8841y * f4;
        this.f8842z += vector3.f8842z * f4;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 mulAdd(Vector3 vector3, Vector3 vector32) {
        this.f8840x += vector3.f8840x * vector32.f8840x;
        this.f8841y += vector3.f8841y * vector32.f8841y;
        this.f8842z += vector3.f8842z * vector32.f8842z;
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 nor() {
        float len2 = len2();
        return (len2 == 0.0f || len2 == 1.0f) ? this : scl(1.0f / ((float) Math.sqrt(len2)));
    }

    public Vector3 prj(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f4 = this.f8840x;
        float f5 = fArr[3] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[7] * f6);
        float f8 = this.f8842z;
        float f9 = 1.0f / ((f7 + (fArr[11] * f8)) + fArr[15]);
        return set(((fArr[0] * f4) + (fArr[4] * f6) + (fArr[8] * f8) + fArr[12]) * f9, ((fArr[1] * f4) + (fArr[5] * f6) + (fArr[9] * f8) + fArr[13]) * f9, ((f4 * fArr[2]) + (f6 * fArr[6]) + (f8 * fArr[10]) + fArr[14]) * f9);
    }

    public Vector3 rot(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[4] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[8] * f8), (fArr[1] * f4) + (fArr[5] * f6) + (fArr[9] * f8), (f4 * fArr[2]) + (f6 * fArr[6]) + (f8 * fArr[10]));
    }

    public Vector3 rotate(float f4, float f5, float f6, float f7) {
        return mul(tmpMat.setToRotation(f5, f6, f7, f4));
    }

    public Vector3 rotate(Vector3 vector3, float f4) {
        Matrix4 matrix4 = tmpMat;
        matrix4.setToRotation(vector3, f4);
        return mul(matrix4);
    }

    public Vector3 rotateRad(float f4, float f5, float f6, float f7) {
        return mul(tmpMat.setToRotationRad(f5, f6, f7, f4));
    }

    public Vector3 rotateRad(Vector3 vector3, float f4) {
        Matrix4 matrix4 = tmpMat;
        matrix4.setToRotationRad(vector3, f4);
        return mul(matrix4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 scl(float f4) {
        return set(this.f8840x * f4, this.f8841y * f4, this.f8842z * f4);
    }

    public Vector3 scl(float f4, float f5, float f6) {
        return set(this.f8840x * f4, this.f8841y * f5, this.f8842z * f6);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 scl(Vector3 vector3) {
        return set(this.f8840x * vector3.f8840x, this.f8841y * vector3.f8841y, this.f8842z * vector3.f8842z);
    }

    public Vector3 set(float f4, float f5, float f6) {
        this.f8840x = f4;
        this.f8841y = f5;
        this.f8842z = f6;
        return this;
    }

    public Vector3 set(Vector2 vector2, float f4) {
        return set(vector2.f8838x, vector2.f8839y, f4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 set(Vector3 vector3) {
        return set(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public Vector3 set(float[] fArr) {
        return set(fArr[0], fArr[1], fArr[2]);
    }

    public Vector3 setFromSpherical(float f4, float f5) {
        float cos = MathUtils.cos(f5);
        float sin = MathUtils.sin(f5);
        return set(MathUtils.cos(f4) * sin, MathUtils.sin(f4) * sin, cos);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 setLength(float f4) {
        return setLength2(f4 * f4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 setLength2(float f4) {
        float len2 = len2();
        return (len2 == 0.0f || len2 == f4) ? this : scl((float) Math.sqrt(f4 / len2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 setToRandomDirection() {
        return setFromSpherical(MathUtils.random() * 6.2831855f, (float) Math.acos((MathUtils.random() * 2.0f) - 1.0f));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector3 setZero() {
        this.f8840x = 0.0f;
        this.f8841y = 0.0f;
        this.f8842z = 0.0f;
        return this;
    }

    public Vector3 slerp(Vector3 vector3, float f4) {
        float dot = dot(vector3);
        double d3 = dot;
        if (d3 > 0.9995d || d3 < -0.9995d) {
            return lerp(vector3, f4);
        }
        double acos = ((float) Math.acos(d3)) * f4;
        float sin = (float) Math.sin(acos);
        float f5 = vector3.f8840x - (this.f8840x * dot);
        float f6 = vector3.f8841y - (this.f8841y * dot);
        float f7 = vector3.f8842z - (this.f8842z * dot);
        float f8 = (f5 * f5) + (f6 * f6) + (f7 * f7);
        float sqrt = sin * (f8 >= 1.0E-4f ? 1.0f / ((float) Math.sqrt(f8)) : 1.0f);
        return scl((float) Math.cos(acos)).add(f5 * sqrt, f6 * sqrt, f7 * sqrt).nor();
    }

    public Vector3 sub(float f4) {
        return set(this.f8840x - f4, this.f8841y - f4, this.f8842z - f4);
    }

    public Vector3 sub(float f4, float f5, float f6) {
        return set(this.f8840x - f4, this.f8841y - f5, this.f8842z - f6);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector3 sub(Vector3 vector3) {
        return sub(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ଯ"));
        sb.append(this.f8840x);
        String s4 = Application.s("ର");
        sb.append(s4);
        sb.append(this.f8841y);
        sb.append(s4);
        sb.append(this.f8842z);
        sb.append(Application.s("\u0b31"));
        return sb.toString();
    }

    public Vector3 traMul(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[1] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[2] * f8), (fArr[3] * f4) + (fArr[4] * f6) + (fArr[5] * f8), (f4 * fArr[6]) + (f6 * fArr[7]) + (f8 * fArr[8]));
    }

    public Vector3 traMul(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[1] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[2] * f8) + fArr[3], (fArr[4] * f4) + (fArr[5] * f6) + (fArr[6] * f8) + fArr[7], (f4 * fArr[8]) + (f6 * fArr[9]) + (f8 * fArr[10]) + fArr[11]);
    }

    public Vector3 unrotate(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f4 = this.f8840x;
        float f5 = fArr[0] * f4;
        float f6 = this.f8841y;
        float f7 = f5 + (fArr[1] * f6);
        float f8 = this.f8842z;
        return set(f7 + (fArr[2] * f8), (fArr[4] * f4) + (fArr[5] * f6) + (fArr[6] * f8), (f4 * fArr[8]) + (f6 * fArr[9]) + (f8 * fArr[10]));
    }

    public Vector3 untransform(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        float f4 = this.f8840x;
        float f5 = fArr[12];
        float f6 = f4 - f5;
        this.f8840x = f6;
        float f7 = this.f8841y - f5;
        this.f8841y = f7;
        float f8 = this.f8842z - f5;
        this.f8842z = f8;
        return set((fArr[0] * f6) + (fArr[1] * f7) + (fArr[2] * f8), (fArr[4] * f6) + (fArr[5] * f7) + (fArr[6] * f8), (f6 * fArr[8]) + (f7 * fArr[9]) + (f8 * fArr[10]));
    }
}
