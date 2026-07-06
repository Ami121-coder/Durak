package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Vector2 implements Serializable, Vector<Vector2> {
    public static final Vector2 X = new Vector2(1.0f, 0.0f);
    public static final Vector2 Y = new Vector2(0.0f, 1.0f);
    public static final Vector2 Zero = new Vector2(0.0f, 0.0f);
    private static final long serialVersionUID = 913902788239530931L;

    /* renamed from: x, reason: collision with root package name */
    public float f8838x;

    /* renamed from: y, reason: collision with root package name */
    public float f8839y;

    public Vector2() {
    }

    public Vector2(float f4, float f5) {
        this.f8838x = f4;
        this.f8839y = f5;
    }

    public Vector2(Vector2 vector2) {
        set(vector2);
    }

    public static float angleDeg(float f4, float f5) {
        float atan2 = ((float) Math.atan2(f5, f4)) * 57.295776f;
        return atan2 < 0.0f ? atan2 + 360.0f : atan2;
    }

    public static float angleRad(float f4, float f5) {
        return (float) Math.atan2(f5, f4);
    }

    public static float dot(float f4, float f5, float f6, float f7) {
        return (f4 * f6) + (f5 * f7);
    }

    public static float dst(float f4, float f5, float f6, float f7) {
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        return (float) Math.sqrt((f8 * f8) + (f9 * f9));
    }

    public static float dst2(float f4, float f5, float f6, float f7) {
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        return (f8 * f8) + (f9 * f9);
    }

    public static float len(float f4, float f5) {
        return (float) Math.sqrt((f4 * f4) + (f5 * f5));
    }

    public static float len2(float f4, float f5) {
        return (f4 * f4) + (f5 * f5);
    }

    public Vector2 add(float f4, float f5) {
        this.f8838x += f4;
        this.f8839y += f5;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 add(Vector2 vector2) {
        this.f8838x += vector2.f8838x;
        this.f8839y += vector2.f8839y;
        return this;
    }

    @Deprecated
    public float angle() {
        float atan2 = ((float) Math.atan2(this.f8839y, this.f8838x)) * 57.295776f;
        return atan2 < 0.0f ? atan2 + 360.0f : atan2;
    }

    @Deprecated
    public float angle(Vector2 vector2) {
        return ((float) Math.atan2(crs(vector2), dot(vector2))) * 57.295776f;
    }

    public float angleDeg() {
        float atan2 = ((float) Math.atan2(this.f8839y, this.f8838x)) * 57.295776f;
        return atan2 < 0.0f ? atan2 + 360.0f : atan2;
    }

    public float angleDeg(Vector2 vector2) {
        float atan2 = ((float) Math.atan2(vector2.crs(this), vector2.dot(this))) * 57.295776f;
        return atan2 < 0.0f ? atan2 + 360.0f : atan2;
    }

    public float angleRad() {
        return (float) Math.atan2(this.f8839y, this.f8838x);
    }

    public float angleRad(Vector2 vector2) {
        return (float) Math.atan2(vector2.crs(this), vector2.dot(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 clamp(float f4, float f5) {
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
    public Vector2 cpy() {
        return new Vector2(this);
    }

    public float crs(float f4, float f5) {
        return (this.f8838x * f5) - (this.f8839y * f4);
    }

    public float crs(Vector2 vector2) {
        return (this.f8838x * vector2.f8839y) - (this.f8839y * vector2.f8838x);
    }

    public float dot(float f4, float f5) {
        return (this.f8838x * f4) + (this.f8839y * f5);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dot(Vector2 vector2) {
        return (this.f8838x * vector2.f8838x) + (this.f8839y * vector2.f8839y);
    }

    public float dst(float f4, float f5) {
        float f6 = f4 - this.f8838x;
        float f7 = f5 - this.f8839y;
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst(Vector2 vector2) {
        float f4 = vector2.f8838x - this.f8838x;
        float f5 = vector2.f8839y - this.f8839y;
        return (float) Math.sqrt((f4 * f4) + (f5 * f5));
    }

    public float dst2(float f4, float f5) {
        float f6 = f4 - this.f8838x;
        float f7 = f5 - this.f8839y;
        return (f6 * f6) + (f7 * f7);
    }

    @Override // com.badlogic.gdx.math.Vector
    public float dst2(Vector2 vector2) {
        float f4 = vector2.f8838x - this.f8838x;
        float f5 = vector2.f8839y - this.f8839y;
        return (f4 * f4) + (f5 * f5);
    }

    public boolean epsilonEquals(float f4, float f5) {
        return epsilonEquals(f4, f5, 1.0E-6f);
    }

    public boolean epsilonEquals(float f4, float f5, float f6) {
        return Math.abs(f4 - this.f8838x) <= f6 && Math.abs(f5 - this.f8839y) <= f6;
    }

    public boolean epsilonEquals(Vector2 vector2) {
        return epsilonEquals(vector2, 1.0E-6f);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean epsilonEquals(Vector2 vector2, float f4) {
        return vector2 != null && Math.abs(vector2.f8838x - this.f8838x) <= f4 && Math.abs(vector2.f8839y - this.f8839y) <= f4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vector2 vector2 = (Vector2) obj;
        return NumberUtils.floatToIntBits(this.f8838x) == NumberUtils.floatToIntBits(vector2.f8838x) && NumberUtils.floatToIntBits(this.f8839y) == NumberUtils.floatToIntBits(vector2.f8839y);
    }

    public Vector2 fromString(String str) {
        int indexOf = str.indexOf(44, 1);
        if (indexOf != -1 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            try {
                return set(Float.parseFloat(str.substring(1, indexOf)), Float.parseFloat(str.substring(indexOf + 1, str.length() - 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw new GdxRuntimeException(Application.s("ପ") + str);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean hasOppositeDirection(Vector2 vector2) {
        return dot(vector2) < 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean hasSameDirection(Vector2 vector2) {
        return dot(vector2) > 0.0f;
    }

    public int hashCode() {
        return ((NumberUtils.floatToIntBits(this.f8838x) + 31) * 31) + NumberUtils.floatToIntBits(this.f8839y);
    }

    public boolean idt(Vector2 vector2) {
        return this.f8838x == vector2.f8838x && this.f8839y == vector2.f8839y;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 interpolate(Vector2 vector2, float f4, Interpolation interpolation) {
        return lerp(vector2, interpolation.apply(f4));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinear(Vector2 vector2) {
        return isOnLine(vector2) && dot(vector2) > 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinear(Vector2 vector2, float f4) {
        return isOnLine(vector2, f4) && dot(vector2) > 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinearOpposite(Vector2 vector2) {
        return isOnLine(vector2) && dot(vector2) < 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isCollinearOpposite(Vector2 vector2, float f4) {
        return isOnLine(vector2, f4) && dot(vector2) < 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isOnLine(Vector2 vector2) {
        return MathUtils.isZero((this.f8838x * vector2.f8839y) - (this.f8839y * vector2.f8838x));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isOnLine(Vector2 vector2, float f4) {
        return MathUtils.isZero((this.f8838x * vector2.f8839y) - (this.f8839y * vector2.f8838x), f4);
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isPerpendicular(Vector2 vector2) {
        return MathUtils.isZero(dot(vector2));
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isPerpendicular(Vector2 vector2, float f4) {
        return MathUtils.isZero(dot(vector2), f4);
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
        return this.f8838x == 0.0f && this.f8839y == 0.0f;
    }

    @Override // com.badlogic.gdx.math.Vector
    public boolean isZero(float f4) {
        return len2() < f4;
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len() {
        float f4 = this.f8838x;
        float f5 = this.f8839y;
        return (float) Math.sqrt((f4 * f4) + (f5 * f5));
    }

    @Override // com.badlogic.gdx.math.Vector
    public float len2() {
        float f4 = this.f8838x;
        float f5 = this.f8839y;
        return (f4 * f4) + (f5 * f5);
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 lerp(Vector2 vector2, float f4) {
        float f5 = 1.0f - f4;
        this.f8838x = (this.f8838x * f5) + (vector2.f8838x * f4);
        this.f8839y = (this.f8839y * f5) + (vector2.f8839y * f4);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 limit(float f4) {
        return limit2(f4 * f4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 limit2(float f4) {
        return len2() > f4 ? scl((float) Math.sqrt(f4 / r0)) : this;
    }

    public Vector2 mul(Matrix3 matrix3) {
        float f4 = this.f8838x;
        float[] fArr = matrix3.val;
        float f5 = fArr[0] * f4;
        float f6 = this.f8839y;
        float f7 = f5 + (fArr[3] * f6) + fArr[6];
        float f8 = (f4 * fArr[1]) + (f6 * fArr[4]) + fArr[7];
        this.f8838x = f7;
        this.f8839y = f8;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 mulAdd(Vector2 vector2, float f4) {
        this.f8838x += vector2.f8838x * f4;
        this.f8839y += vector2.f8839y * f4;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 mulAdd(Vector2 vector2, Vector2 vector22) {
        this.f8838x += vector2.f8838x * vector22.f8838x;
        this.f8839y += vector2.f8839y * vector22.f8839y;
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 nor() {
        float len = len();
        if (len != 0.0f) {
            this.f8838x /= len;
            this.f8839y /= len;
        }
        return this;
    }

    @Deprecated
    public Vector2 rotate(float f4) {
        return rotateRad(f4 * 0.017453292f);
    }

    public Vector2 rotate90(int i4) {
        float f4 = this.f8838x;
        if (i4 >= 0) {
            this.f8838x = -this.f8839y;
            this.f8839y = f4;
        } else {
            this.f8838x = this.f8839y;
            this.f8839y = -f4;
        }
        return this;
    }

    @Deprecated
    public Vector2 rotateAround(Vector2 vector2, float f4) {
        return sub(vector2).rotateDeg(f4).add(vector2);
    }

    public Vector2 rotateAroundDeg(Vector2 vector2, float f4) {
        return sub(vector2).rotateDeg(f4).add(vector2);
    }

    public Vector2 rotateAroundRad(Vector2 vector2, float f4) {
        return sub(vector2).rotateRad(f4).add(vector2);
    }

    public Vector2 rotateDeg(float f4) {
        return rotateRad(f4 * 0.017453292f);
    }

    public Vector2 rotateRad(float f4) {
        double d3 = f4;
        float cos = (float) Math.cos(d3);
        float sin = (float) Math.sin(d3);
        float f5 = this.f8838x;
        float f6 = this.f8839y;
        this.f8838x = (f5 * cos) - (f6 * sin);
        this.f8839y = (f5 * sin) + (f6 * cos);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 scl(float f4) {
        this.f8838x *= f4;
        this.f8839y *= f4;
        return this;
    }

    public Vector2 scl(float f4, float f5) {
        this.f8838x *= f4;
        this.f8839y *= f5;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 scl(Vector2 vector2) {
        this.f8838x *= vector2.f8838x;
        this.f8839y *= vector2.f8839y;
        return this;
    }

    public Vector2 set(float f4, float f5) {
        this.f8838x = f4;
        this.f8839y = f5;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 set(Vector2 vector2) {
        this.f8838x = vector2.f8838x;
        this.f8839y = vector2.f8839y;
        return this;
    }

    @Deprecated
    public Vector2 setAngle(float f4) {
        return setAngleRad(f4 * 0.017453292f);
    }

    public Vector2 setAngleDeg(float f4) {
        return setAngleRad(f4 * 0.017453292f);
    }

    public Vector2 setAngleRad(float f4) {
        set(len(), 0.0f);
        rotateRad(f4);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 setLength(float f4) {
        return setLength2(f4 * f4);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 setLength2(float f4) {
        float len2 = len2();
        return (len2 == 0.0f || len2 == f4) ? this : scl((float) Math.sqrt(f4 / len2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 setToRandomDirection() {
        float random = MathUtils.random(0.0f, 6.2831855f);
        return set(MathUtils.cos(random), MathUtils.sin(random));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.math.Vector
    public Vector2 setZero() {
        this.f8838x = 0.0f;
        this.f8839y = 0.0f;
        return this;
    }

    public Vector2 sub(float f4, float f5) {
        this.f8838x -= f4;
        this.f8839y -= f5;
        return this;
    }

    @Override // com.badlogic.gdx.math.Vector
    public Vector2 sub(Vector2 vector2) {
        this.f8838x -= vector2.f8838x;
        this.f8839y -= vector2.f8839y;
        return this;
    }

    public String toString() {
        return Application.s("ଫ") + this.f8838x + Application.s("ବ") + this.f8839y + Application.s("ଭ");
    }
}
