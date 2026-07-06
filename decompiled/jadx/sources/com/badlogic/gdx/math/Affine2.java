package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class Affine2 implements Serializable {
    private static final long serialVersionUID = 1524569123485049187L;
    public float m00 = 1.0f;
    public float m01 = 0.0f;
    public float m02 = 0.0f;
    public float m10 = 0.0f;
    public float m11 = 1.0f;
    public float m12 = 0.0f;

    public Affine2() {
    }

    public Affine2(Affine2 affine2) {
        set(affine2);
    }

    public void applyTo(Vector2 vector2) {
        float f4 = vector2.f8838x;
        float f5 = vector2.f8839y;
        vector2.f8838x = (this.m00 * f4) + (this.m01 * f5) + this.m02;
        vector2.f8839y = (this.m10 * f4) + (this.m11 * f5) + this.m12;
    }

    public float det() {
        return (this.m00 * this.m11) - (this.m01 * this.m10);
    }

    public Vector2 getTranslation(Vector2 vector2) {
        vector2.f8838x = this.m02;
        vector2.f8839y = this.m12;
        return vector2;
    }

    public Affine2 idt() {
        this.m00 = 1.0f;
        this.m01 = 0.0f;
        this.m02 = 0.0f;
        this.m10 = 0.0f;
        this.m11 = 1.0f;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 inv() {
        float det = det();
        if (det == 0.0f) {
            throw new GdxRuntimeException(Application.s("\u0af2"));
        }
        float f4 = 1.0f / det;
        float f5 = this.m11;
        float f6 = this.m01;
        float f7 = -f6;
        float f8 = this.m12;
        float f9 = this.m02;
        float f10 = this.m10;
        float f11 = -f10;
        float f12 = this.m00;
        this.m00 = f5 * f4;
        this.m01 = f7 * f4;
        this.m02 = ((f6 * f8) - (f5 * f9)) * f4;
        this.m10 = f11 * f4;
        this.m11 = f12 * f4;
        this.m12 = f4 * ((f10 * f9) - (f8 * f12));
        return this;
    }

    public boolean isIdt() {
        return this.m00 == 1.0f && this.m02 == 0.0f && this.m12 == 0.0f && this.m11 == 1.0f && this.m01 == 0.0f && this.m10 == 0.0f;
    }

    public boolean isTranslation() {
        return this.m00 == 1.0f && this.m11 == 1.0f && this.m01 == 0.0f && this.m10 == 0.0f;
    }

    public Affine2 mul(Affine2 affine2) {
        float f4 = this.m00;
        float f5 = affine2.m00;
        float f6 = this.m01;
        float f7 = affine2.m10;
        float f8 = (f4 * f5) + (f6 * f7);
        float f9 = affine2.m01;
        float f10 = affine2.m11;
        float f11 = (f4 * f9) + (f6 * f10);
        float f12 = affine2.m02;
        float f13 = affine2.m12;
        float f14 = (f4 * f12) + (f6 * f13) + this.m02;
        float f15 = this.m10;
        float f16 = this.m11;
        float f17 = (f5 * f15) + (f7 * f16);
        float f18 = (f9 * f15) + (f10 * f16);
        float f19 = (f15 * f12) + (f16 * f13) + this.m12;
        this.m00 = f8;
        this.m01 = f11;
        this.m02 = f14;
        this.m10 = f17;
        this.m11 = f18;
        this.m12 = f19;
        return this;
    }

    public Affine2 preMul(Affine2 affine2) {
        float f4 = affine2.m00;
        float f5 = this.m00;
        float f6 = affine2.m01;
        float f7 = this.m10;
        float f8 = (f4 * f5) + (f6 * f7);
        float f9 = this.m01;
        float f10 = this.m11;
        float f11 = (f4 * f9) + (f6 * f10);
        float f12 = this.m02;
        float f13 = this.m12;
        float f14 = (f4 * f12) + (f6 * f13) + affine2.m02;
        float f15 = affine2.m10;
        float f16 = affine2.m11;
        float f17 = (f5 * f15) + (f7 * f16);
        float f18 = (f9 * f15) + (f10 * f16);
        float f19 = (f15 * f12) + (f16 * f13) + affine2.m12;
        this.m00 = f8;
        this.m01 = f11;
        this.m02 = f14;
        this.m10 = f17;
        this.m11 = f18;
        this.m12 = f19;
        return this;
    }

    public Affine2 preRotate(float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        float cosDeg = MathUtils.cosDeg(f4);
        float sinDeg = MathUtils.sinDeg(f4);
        float f5 = this.m00;
        float f6 = this.m10;
        float f7 = (cosDeg * f5) - (sinDeg * f6);
        float f8 = this.m01;
        float f9 = this.m11;
        float f10 = (cosDeg * f8) - (sinDeg * f9);
        float f11 = this.m02;
        float f12 = this.m12;
        this.m00 = f7;
        this.m01 = f10;
        this.m02 = (cosDeg * f11) - (sinDeg * f12);
        this.m10 = (f5 * sinDeg) + (f6 * cosDeg);
        this.m11 = (f8 * sinDeg) + (f9 * cosDeg);
        this.m12 = (sinDeg * f11) + (cosDeg * f12);
        return this;
    }

    public Affine2 preRotateRad(float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        float cos = MathUtils.cos(f4);
        float sin = MathUtils.sin(f4);
        float f5 = this.m00;
        float f6 = this.m10;
        float f7 = (cos * f5) - (sin * f6);
        float f8 = this.m01;
        float f9 = this.m11;
        float f10 = (cos * f8) - (sin * f9);
        float f11 = this.m02;
        float f12 = this.m12;
        this.m00 = f7;
        this.m01 = f10;
        this.m02 = (cos * f11) - (sin * f12);
        this.m10 = (f5 * sin) + (f6 * cos);
        this.m11 = (f8 * sin) + (f9 * cos);
        this.m12 = (sin * f11) + (cos * f12);
        return this;
    }

    public Affine2 preScale(float f4, float f5) {
        this.m00 *= f4;
        this.m01 *= f4;
        this.m02 *= f4;
        this.m10 *= f5;
        this.m11 *= f5;
        this.m12 *= f5;
        return this;
    }

    public Affine2 preScale(Vector2 vector2) {
        return preScale(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 preShear(float f4, float f5) {
        float f6 = this.m00;
        float f7 = this.m10;
        float f8 = (f4 * f7) + f6;
        float f9 = this.m01;
        float f10 = this.m11;
        float f11 = (f4 * f10) + f9;
        float f12 = this.m02;
        float f13 = this.m12;
        this.m00 = f8;
        this.m01 = f11;
        this.m02 = (f4 * f13) + f12;
        this.m10 = f7 + (f6 * f5);
        this.m11 = f10 + (f9 * f5);
        this.m12 = f13 + (f5 * f12);
        return this;
    }

    public Affine2 preShear(Vector2 vector2) {
        return preShear(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 preTranslate(float f4, float f5) {
        this.m02 += f4;
        this.m12 += f5;
        return this;
    }

    public Affine2 preTranslate(Vector2 vector2) {
        return preTranslate(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 rotate(float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        float cosDeg = MathUtils.cosDeg(f4);
        float sinDeg = MathUtils.sinDeg(f4);
        float f5 = this.m00;
        float f6 = this.m01;
        float f7 = (f5 * cosDeg) + (f6 * sinDeg);
        float f8 = -sinDeg;
        float f9 = (f5 * f8) + (f6 * cosDeg);
        float f10 = this.m10;
        float f11 = this.m11;
        this.m00 = f7;
        this.m01 = f9;
        this.m10 = (f10 * cosDeg) + (sinDeg * f11);
        this.m11 = (f10 * f8) + (f11 * cosDeg);
        return this;
    }

    public Affine2 rotateRad(float f4) {
        if (f4 == 0.0f) {
            return this;
        }
        float cos = MathUtils.cos(f4);
        float sin = MathUtils.sin(f4);
        float f5 = this.m00;
        float f6 = this.m01;
        float f7 = (f5 * cos) + (f6 * sin);
        float f8 = -sin;
        float f9 = (f5 * f8) + (f6 * cos);
        float f10 = this.m10;
        float f11 = this.m11;
        this.m00 = f7;
        this.m01 = f9;
        this.m10 = (f10 * cos) + (sin * f11);
        this.m11 = (f10 * f8) + (f11 * cos);
        return this;
    }

    public Affine2 scale(float f4, float f5) {
        this.m00 *= f4;
        this.m01 *= f5;
        this.m10 *= f4;
        this.m11 *= f5;
        return this;
    }

    public Affine2 scale(Vector2 vector2) {
        return scale(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 set(Affine2 affine2) {
        this.m00 = affine2.m00;
        this.m01 = affine2.m01;
        this.m02 = affine2.m02;
        this.m10 = affine2.m10;
        this.m11 = affine2.m11;
        this.m12 = affine2.m12;
        return this;
    }

    public Affine2 set(Matrix3 matrix3) {
        float[] fArr = matrix3.val;
        this.m00 = fArr[0];
        this.m01 = fArr[3];
        this.m02 = fArr[6];
        this.m10 = fArr[1];
        this.m11 = fArr[4];
        this.m12 = fArr[7];
        return this;
    }

    public Affine2 set(Matrix4 matrix4) {
        float[] fArr = matrix4.val;
        this.m00 = fArr[0];
        this.m01 = fArr[4];
        this.m02 = fArr[12];
        this.m10 = fArr[1];
        this.m11 = fArr[5];
        this.m12 = fArr[13];
        return this;
    }

    public Affine2 setToProduct(Affine2 affine2, Affine2 affine22) {
        float f4 = affine2.m00 * affine22.m00;
        float f5 = affine2.m01;
        float f6 = affine22.m10;
        this.m00 = f4 + (f5 * f6);
        float f7 = affine2.m00;
        float f8 = affine22.m01 * f7;
        float f9 = affine22.m11;
        this.m01 = f8 + (f5 * f9);
        float f10 = f7 * affine22.m02;
        float f11 = affine2.m01;
        float f12 = affine22.m12;
        this.m02 = f10 + (f11 * f12) + affine2.m02;
        float f13 = affine2.m10 * affine22.m00;
        float f14 = affine2.m11;
        this.m10 = f13 + (f6 * f14);
        float f15 = affine2.m10;
        this.m11 = (affine22.m01 * f15) + (f14 * f9);
        this.m12 = (f15 * affine22.m02) + (affine2.m11 * f12) + affine2.m12;
        return this;
    }

    public Affine2 setToRotation(float f4) {
        float cosDeg = MathUtils.cosDeg(f4);
        float sinDeg = MathUtils.sinDeg(f4);
        this.m00 = cosDeg;
        this.m01 = -sinDeg;
        this.m02 = 0.0f;
        this.m10 = sinDeg;
        this.m11 = cosDeg;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToRotation(float f4, float f5) {
        this.m00 = f4;
        this.m01 = -f5;
        this.m02 = 0.0f;
        this.m10 = f5;
        this.m11 = f4;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToRotationRad(float f4) {
        float cos = MathUtils.cos(f4);
        float sin = MathUtils.sin(f4);
        this.m00 = cos;
        this.m01 = -sin;
        this.m02 = 0.0f;
        this.m10 = sin;
        this.m11 = cos;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToScaling(float f4, float f5) {
        this.m00 = f4;
        this.m01 = 0.0f;
        this.m02 = 0.0f;
        this.m10 = 0.0f;
        this.m11 = f5;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToScaling(Vector2 vector2) {
        return setToScaling(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 setToShearing(float f4, float f5) {
        this.m00 = 1.0f;
        this.m01 = f4;
        this.m02 = 0.0f;
        this.m10 = f5;
        this.m11 = 1.0f;
        this.m12 = 0.0f;
        return this;
    }

    public Affine2 setToShearing(Vector2 vector2) {
        return setToShearing(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 setToTranslation(float f4, float f5) {
        this.m00 = 1.0f;
        this.m01 = 0.0f;
        this.m02 = f4;
        this.m10 = 0.0f;
        this.m11 = 1.0f;
        this.m12 = f5;
        return this;
    }

    public Affine2 setToTranslation(Vector2 vector2) {
        return setToTranslation(vector2.f8838x, vector2.f8839y);
    }

    public Affine2 setToTrnRotRadScl(float f4, float f5, float f6, float f7, float f8) {
        this.m02 = f4;
        this.m12 = f5;
        if (f6 == 0.0f) {
            this.m00 = f7;
            this.m01 = 0.0f;
            this.m10 = 0.0f;
            this.m11 = f8;
        } else {
            float sin = MathUtils.sin(f6);
            float cos = MathUtils.cos(f6);
            this.m00 = cos * f7;
            this.m01 = (-sin) * f8;
            this.m10 = sin * f7;
            this.m11 = cos * f8;
        }
        return this;
    }

    public Affine2 setToTrnRotRadScl(Vector2 vector2, float f4, Vector2 vector22) {
        return setToTrnRotRadScl(vector2.f8838x, vector2.f8839y, f4, vector22.f8838x, vector22.f8839y);
    }

    public Affine2 setToTrnRotScl(float f4, float f5, float f6, float f7, float f8) {
        this.m02 = f4;
        this.m12 = f5;
        if (f6 == 0.0f) {
            this.m00 = f7;
            this.m01 = 0.0f;
            this.m10 = 0.0f;
            this.m11 = f8;
        } else {
            float sinDeg = MathUtils.sinDeg(f6);
            float cosDeg = MathUtils.cosDeg(f6);
            this.m00 = cosDeg * f7;
            this.m01 = (-sinDeg) * f8;
            this.m10 = sinDeg * f7;
            this.m11 = cosDeg * f8;
        }
        return this;
    }

    public Affine2 setToTrnRotScl(Vector2 vector2, float f4, Vector2 vector22) {
        return setToTrnRotScl(vector2.f8838x, vector2.f8839y, f4, vector22.f8838x, vector22.f8839y);
    }

    public Affine2 setToTrnScl(float f4, float f5, float f6, float f7) {
        this.m00 = f6;
        this.m01 = 0.0f;
        this.m02 = f4;
        this.m10 = 0.0f;
        this.m11 = f7;
        this.m12 = f5;
        return this;
    }

    public Affine2 setToTrnScl(Vector2 vector2, Vector2 vector22) {
        return setToTrnScl(vector2.f8838x, vector2.f8839y, vector22.f8838x, vector22.f8839y);
    }

    public Affine2 shear(float f4, float f5) {
        float f6 = this.m00;
        float f7 = this.m01;
        this.m00 = (f5 * f7) + f6;
        this.m01 = f7 + (f6 * f4);
        float f8 = this.m10;
        float f9 = this.m11;
        this.m10 = (f5 * f9) + f8;
        this.m11 = f9 + (f4 * f8);
        return this;
    }

    public Affine2 shear(Vector2 vector2) {
        return shear(vector2.f8838x, vector2.f8839y);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("\u0af3"));
        sb.append(this.m00);
        String s4 = Application.s("\u0af4");
        sb.append(s4);
        sb.append(this.m01);
        sb.append(s4);
        sb.append(this.m02);
        sb.append(Application.s("\u0af5"));
        sb.append(this.m10);
        sb.append(s4);
        sb.append(this.m11);
        sb.append(s4);
        sb.append(this.m12);
        sb.append(Application.s("\u0af6"));
        return sb.toString();
    }

    public Affine2 translate(float f4, float f5) {
        this.m02 += (this.m00 * f4) + (this.m01 * f5);
        this.m12 += (this.m10 * f4) + (this.m11 * f5);
        return this;
    }

    public Affine2 translate(Vector2 vector2) {
        return translate(vector2.f8838x, vector2.f8839y);
    }
}
