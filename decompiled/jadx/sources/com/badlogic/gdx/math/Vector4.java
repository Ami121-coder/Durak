package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Vector4 implements Serializable, Vector<Vector4> {
    private static final long serialVersionUID = -5394070284130414492L;

    /* renamed from: w, reason: collision with root package name */
    public float f8843w;

    /* renamed from: x, reason: collision with root package name */
    public float f8844x;

    /* renamed from: y, reason: collision with root package name */
    public float f8845y;

    /* renamed from: z, reason: collision with root package name */
    public float f8846z;
    public static final Vector4 X = new Vector4(1.0f, 0.0f, 0.0f, 0.0f);
    public static final Vector4 Y = new Vector4(0.0f, 1.0f, 0.0f, 0.0f);
    public static final Vector4 Z = new Vector4(0.0f, 0.0f, 1.0f, 0.0f);
    public static final Vector4 W = new Vector4(0.0f, 0.0f, 0.0f, 1.0f);
    public static final Vector4 Zero = new Vector4(0.0f, 0.0f, 0.0f, 0.0f);

    public Vector4() {
    }

    public Vector4(float f4, float f5, float f6, float f7) {
        set(f4, f5, f6, f7);
    }

    public Vector4(Vector2 vector2, float f4, float f5) {
        set(vector2.f8838x, vector2.f8839y, f4, f5);
    }

    public Vector4(Vector3 vector3, float f4) {
        set(vector3.f8840x, vector3.f8841y, vector3.f8842z, f4);
    }

    public Vector4(Vector4 vector4) {
        set(vector4.f8844x, vector4.f8845y, vector4.f8846z, vector4.f8843w);
    }

    public Vector4(float[] fArr) {
        set(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public static float dot(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        return (f4 * f8) + (f5 * f9) + (f6 * f10) + (f7 * f11);
    }

    public static float dst(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = f8 - f4;
        float f13 = f9 - f5;
        float f14 = f10 - f6;
        float f15 = f11 - f7;
        return (float) Math.sqrt((f12 * f12) + (f13 * f13) + (f14 * f14) + (f15 * f15));
    }

    public static float dst2(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = f8 - f4;
        float f13 = f9 - f5;
        float f14 = f10 - f6;
        float f15 = f11 - f7;
        return (f12 * f12) + (f13 * f13) + (f14 * f14) + (f15 * f15);
    }

    public static float len(float f4, float f5, float f6, float f7) {
        return (float) Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6) + (f7 * f7));
    }

    public static float len2(float f4, float f5, float f6, float f7) {
        return (f4 * f4) + (f5 * f5) + (f6 * f6) + (f7 * f7);
    }

    public Vector4 add(float f4) {
        return set(this.f8844x + f4, this.f8845y + f4, this.f8846z + f4, this.f8843w + f4);
    }

    public Vector4 add(float f4, float f5, float f6, float f7) {
        return set(this.f8844x + f4, this.f8845y + f5, this.f8846z + f6, this.f8843w + f7);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 add(Vector4 vector4) {
        return add(vector4.f8844x, vector4.f8845y, vector4.f8846z, vector4.f8843w);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 clamp(float f4, float f5) {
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
    public Vector4 cpy() {
        return new Vector4(this);
    }

    public float dot(float f4, float f5, float f6, float f7) {
        return (this.f8844x * f4) + (this.f8845y * f5) + (this.f8846z * f6) + (this.f8843w * f7);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dot(Vector4 vector4) {
        return (this.f8844x * vector4.f8844x) + (this.f8845y * vector4.f8845y) + (this.f8846z * vector4.f8846z) + (this.f8843w * vector4.f8843w);
    }

    public float dst(float f4, float f5, float f6, float f7) {
        float f8 = f4 - this.f8844x;
        float f9 = f5 - this.f8845y;
        float f10 = f6 - this.f8846z;
        float f11 = f7 - this.f8843w;
        return (float) Math.sqrt((f8 * f8) + (f9 * f9) + (f10 * f10) + (f11 * f11));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst(Vector4 vector4) {
        float f4 = vector4.f8844x - this.f8844x;
        float f5 = vector4.f8845y - this.f8845y;
        float f6 = vector4.f8846z - this.f8846z;
        float f7 = vector4.f8843w - this.f8843w;
        return (float) Math.sqrt((f4 * f4) + (f5 * f5) + (f6 * f6) + (f7 * f7));
    }

    public float dst2(float f4, float f5, float f6, float f7) {
        float f8 = f4 - this.f8844x;
        float f9 = f5 - this.f8845y;
        float f10 = f6 - this.f8846z;
        float f11 = f7 - this.f8843w;
        return (f8 * f8) + (f9 * f9) + (f10 * f10) + (f11 * f11);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst2(Vector4 vector4) {
        float f4 = vector4.f8844x - this.f8844x;
        float f5 = vector4.f8845y - this.f8845y;
        float f6 = vector4.f8846z - this.f8846z;
        float f7 = vector4.f8843w - this.f8843w;
        return (f4 * f4) + (f5 * f5) + (f6 * f6) + (f7 * f7);
    }

    public boolean epsilonEquals(float f4, float f5, float f6, float f7) {
        return epsilonEquals(f4, f5, f6, f7, 1.0E-6f);
    }

    public boolean epsilonEquals(float f4, float f5, float f6, float f7, float f8) {
        return Math.abs(f4 - this.f8844x) <= f8 && Math.abs(f5 - this.f8845y) <= f8 && Math.abs(f6 - this.f8846z) <= f8 && Math.abs(f7 - this.f8843w) <= f8;
    }

    public boolean epsilonEquals(Vector4 vector4) {
        return epsilonEquals(vector4, 1.0E-6f);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean epsilonEquals(Vector4 vector4, float f4) {
        return vector4 != null && Math.abs(vector4.f8844x - this.f8844x) <= f4 && Math.abs(vector4.f8845y - this.f8845y) <= f4 && Math.abs(vector4.f8846z - this.f8846z) <= f4 && Math.abs(vector4.f8843w - this.f8843w) <= f4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector4 vector4 = (Vector4) obj;
        return NumberUtils.floatToIntBits(this.f8844x) == NumberUtils.floatToIntBits(vector4.f8844x) && NumberUtils.floatToIntBits(this.f8845y) == NumberUtils.floatToIntBits(vector4.f8845y) && NumberUtils.floatToIntBits(this.f8846z) == NumberUtils.floatToIntBits(vector4.f8846z) && NumberUtils.floatToIntBits(this.f8843w) == NumberUtils.floatToIntBits(vector4.f8843w);
    }

    public Vector4 fromString(String str) {
        int indexOf = str.indexOf(44, 1);
        int i4 = indexOf + 1;
        int indexOf2 = str.indexOf(44, i4);
        int i5 = indexOf2 + 1;
        int indexOf3 = str.indexOf(44, i5);
        if (indexOf != -1 && indexOf2 != -1 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            try {
                return set(Float.parseFloat(str.substring(1, indexOf)), Float.parseFloat(str.substring(i4, indexOf2)), Float.parseFloat(str.substring(i5, indexOf3)), Float.parseFloat(str.substring(indexOf3 + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException(Application.s("ଲ") + str);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean hasOppositeDirection(Vector4 vector4) {
        return dot(vector4) < 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean hasSameDirection(Vector4 vector4) {
        return dot(vector4) > 0.0f;
    }

    public int hashCode() {
        return ((((((NumberUtils.floatToIntBits(this.f8844x) + 31) * 31) + NumberUtils.floatToIntBits(this.f8845y)) * 31) + NumberUtils.floatToIntBits(this.f8846z)) * 31) + NumberUtils.floatToIntBits(this.f8843w);
    }

    public boolean idt(Vector4 vector4) {
        return this.f8844x == vector4.f8844x && this.f8845y == vector4.f8845y && this.f8846z == vector4.f8846z && this.f8843w == vector4.f8843w;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 interpolate(Vector4 vector4, float f4, Interpolation interpolation) {
        return lerp(vector4, interpolation.apply(f4));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinear(Vector4 vector4) {
        return isOnLine(vector4) && hasSameDirection(vector4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinear(Vector4 vector4, float f4) {
        return isOnLine(vector4, f4) && hasSameDirection(vector4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinearOpposite(Vector4 vector4) {
        return isOnLine(vector4) && hasOppositeDirection(vector4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinearOpposite(Vector4 vector4, float f4) {
        return isOnLine(vector4, f4) && hasOppositeDirection(vector4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isOnLine(Vector4 vector4) {
        return isOnLine(vector4, 1.0E-6f);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isOnLine(Vector4 vector4, float f4) {
        float f5;
        int i4;
        float f6;
        float f7;
        float f8 = 0.0f;
        if (!MathUtils.isZero(this.f8844x, f4)) {
            f5 = this.f8844x / vector4.f8844x;
            i4 = 1;
        } else {
            if (!MathUtils.isZero(vector4.f8844x, f4)) {
                return false;
            }
            i4 = 0;
            f5 = 0.0f;
        }
        if (!MathUtils.isZero(this.f8845y, f4)) {
            f6 = this.f8845y / vector4.f8845y;
            i4 |= 2;
        } else {
            if (!MathUtils.isZero(vector4.f8845y, f4)) {
                return false;
            }
            f6 = 0.0f;
        }
        if (!MathUtils.isZero(this.f8846z, f4)) {
            f7 = this.f8846z / vector4.f8846z;
            i4 |= 4;
        } else {
            if (!MathUtils.isZero(vector4.f8846z, f4)) {
                return false;
            }
            f7 = 0.0f;
        }
        if (!MathUtils.isZero(this.f8843w, f4)) {
            f8 = this.f8843w / vector4.f8843w;
            i4 |= 8;
        } else if (!MathUtils.isZero(vector4.f8843w, f4)) {
            return false;
        }
        switch (i4) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 8:
                return true;
            case 3:
                return MathUtils.isEqual(f5, f6, f4);
            case 5:
                return MathUtils.isEqual(f5, f7, f4);
            case 6:
                return MathUtils.isEqual(f6, f7, f4);
            case 7:
                return MathUtils.isEqual(f5, f6, f4) && MathUtils.isEqual(f5, f7, f4);
            case 9:
                return MathUtils.isEqual(f5, f8, f4);
            case 10:
                return MathUtils.isEqual(f6, f8, f4);
            case 11:
                return MathUtils.isEqual(f5, f6, f4) && MathUtils.isEqual(f5, f8, f4);
            case 12:
                return MathUtils.isEqual(f7, f8, f4);
            case 13:
                return MathUtils.isEqual(f5, f7, f4) && MathUtils.isEqual(f5, f8, f4);
            case 14:
                return MathUtils.isEqual(f6, f7, f4) && MathUtils.isEqual(f6, f8, f4);
            default:
                return MathUtils.isEqual(f5, f6, f4) && MathUtils.isEqual(f5, f7, f4) && MathUtils.isEqual(f5, f8, f4);
        }
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isPerpendicular(Vector4 vector4) {
        return MathUtils.isZero(dot(vector4));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isPerpendicular(Vector4 vector4, float f4) {
        return MathUtils.isZero(dot(vector4), f4);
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
        return this.f8844x == 0.0f && this.f8845y == 0.0f && this.f8846z == 0.0f && this.f8843w == 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isZero(float f4) {
        return len2() < f4;
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len() {
        float f4 = this.f8844x;
        float f5 = this.f8845y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.f8846z;
        float f8 = f6 + (f7 * f7);
        float f9 = this.f8843w;
        return (float) Math.sqrt(f8 + (f9 * f9));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len2() {
        float f4 = this.f8844x;
        float f5 = this.f8845y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.f8846z;
        float f8 = f6 + (f7 * f7);
        float f9 = this.f8843w;
        return f8 + (f9 * f9);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 lerp(Vector4 vector4, float f4) {
        float f5 = this.f8844x;
        this.f8844x = f5 + ((vector4.f8844x - f5) * f4);
        float f6 = this.f8845y;
        this.f8845y = f6 + ((vector4.f8845y - f6) * f4);
        float f7 = this.f8846z;
        this.f8846z = f7 + ((vector4.f8846z - f7) * f4);
        float f8 = this.f8843w;
        this.f8843w = f8 + (f4 * (vector4.f8843w - f8));
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 limit(float f4) {
        return limit2(f4 * f4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 limit2(float f4) {
        if (len2() > f4) {
            scl((float) Math.sqrt(f4 / r0));
        }
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 mulAdd(Vector4 vector4, float f4) {
        this.f8844x += vector4.f8844x * f4;
        this.f8845y += vector4.f8845y * f4;
        this.f8846z += vector4.f8846z * f4;
        this.f8843w += vector4.f8843w * f4;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 mulAdd(Vector4 vector4, Vector4 vector42) {
        this.f8844x += vector4.f8844x * vector42.f8844x;
        this.f8845y += vector4.f8845y * vector42.f8845y;
        this.f8846z += vector4.f8846z * vector42.f8846z;
        this.f8843w += vector4.f8843w * vector42.f8843w;
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 nor() {
        float len2 = len2();
        return (len2 == 0.0f || len2 == 1.0f) ? this : scl(1.0f / ((float) Math.sqrt(len2)));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 scl(float f4) {
        return set(this.f8844x * f4, this.f8845y * f4, this.f8846z * f4, this.f8843w * f4);
    }

    public Vector4 scl(float f4, float f5, float f6, float f7) {
        return set(this.f8844x * f4, this.f8845y * f5, this.f8846z * f6, this.f8843w * f7);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 scl(Vector4 vector4) {
        return set(this.f8844x * vector4.f8844x, this.f8845y * vector4.f8845y, this.f8846z * vector4.f8846z, this.f8843w * vector4.f8843w);
    }

    public Vector4 set(float f4, float f5, float f6, float f7) {
        this.f8844x = f4;
        this.f8845y = f5;
        this.f8846z = f6;
        this.f8843w = f7;
        return this;
    }

    public Vector4 set(Vector2 vector2, float f4, float f5) {
        return set(vector2.f8838x, vector2.f8839y, f4, f5);
    }

    public Vector4 set(Vector3 vector3, float f4) {
        return set(vector3.f8840x, vector3.f8841y, vector3.f8842z, f4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 set(Vector4 vector4) {
        return set(vector4.f8844x, vector4.f8845y, vector4.f8846z, vector4.f8843w);
    }

    public Vector4 set(float[] fArr) {
        return set(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 setLength(float f4) {
        return setLength2(f4 * f4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 setLength2(float f4) {
        float len2 = len2();
        return (len2 == 0.0f || len2 == f4) ? this : scl((float) Math.sqrt(f4 / len2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 setToRandomDirection() {
        float random;
        float random2;
        float f4;
        while (true) {
            random = (MathUtils.random() - 0.5f) * 2.0f;
            random2 = (MathUtils.random() - 0.5f) * 2.0f;
            f4 = (random * random) + (random2 * random2);
            if (f4 < 1.0f && f4 != 0.0f) {
                break;
            }
        }
        double d3 = f4;
        float sqrt = (float) Math.sqrt((Math.log(d3) * (-2.0d)) / d3);
        this.f8844x = random * sqrt;
        this.f8845y = random2 * sqrt;
        while (true) {
            float random3 = (MathUtils.random() - 0.5f) * 2.0f;
            float random4 = (MathUtils.random() - 0.5f) * 2.0f;
            float f5 = (random3 * random3) + (random4 * random4);
            if (f5 < 1.0f && f5 != 0.0f) {
                double d4 = f5;
                float sqrt2 = (float) Math.sqrt((Math.log(d4) * (-2.0d)) / d4);
                this.f8846z = random3 * sqrt2;
                this.f8843w = random4 * sqrt2;
                return nor();
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector4 setZero() {
        this.f8844x = 0.0f;
        this.f8845y = 0.0f;
        this.f8846z = 0.0f;
        this.f8843w = 0.0f;
        return this;
    }

    public Vector4 sub(float f4) {
        return set(this.f8844x - f4, this.f8845y - f4, this.f8846z - f4, this.f8843w - f4);
    }

    public Vector4 sub(float f4, float f5, float f6, float f7) {
        return set(this.f8844x - f4, this.f8845y - f5, this.f8846z - f6, this.f8843w - f7);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector4 sub(Vector4 vector4) {
        return sub(vector4.f8844x, vector4.f8845y, vector4.f8846z, vector4.f8843w);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ଳ"));
        sb.append(this.f8844x);
        String s4 = Application.s("\u0b34");
        sb.append(s4);
        sb.append(this.f8845y);
        sb.append(s4);
        sb.append(this.f8846z);
        sb.append(s4);
        sb.append(this.f8843w);
        sb.append(Application.s("ଵ"));
        return sb.toString();
    }
}
