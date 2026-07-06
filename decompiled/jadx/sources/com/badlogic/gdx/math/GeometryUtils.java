package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public final class GeometryUtils {
    private static final Vector2 tmp1 = new Vector2();
    private static final Vector2 tmp2 = new Vector2();
    private static final Vector2 tmp3 = new Vector2();

    private GeometryUtils() {
    }

    public static boolean barycoordInsideTriangle(Vector2 vector2) {
        float f4 = vector2.f8838x;
        if (f4 >= 0.0f) {
            float f5 = vector2.f8839y;
            if (f5 >= 0.0f && f4 + f5 <= 1.0f) {
                return true;
            }
        }
        return false;
    }

    public static boolean colinear(float f4, float f5, float f6, float f7, float f8, float f9) {
        return Math.abs(((f8 - f6) * (f7 - f5)) - ((f6 - f4) * (f9 - f7))) < 1.0E-6f;
    }

    public static void ensureCCW(float[] fArr) {
        ensureCCW(fArr, 0, fArr.length);
    }

    public static void ensureCCW(float[] fArr, int i4, int i5) {
        if (isClockwise(fArr, i4, i5)) {
            reverseVertices(fArr, i4, i5);
        }
    }

    public static void ensureClockwise(float[] fArr) {
        ensureClockwise(fArr, 0, fArr.length);
    }

    public static void ensureClockwise(float[] fArr, int i4, int i5) {
        if (isClockwise(fArr, i4, i5)) {
            return;
        }
        reverseVertices(fArr, i4, i5);
    }

    public static float fromBarycoord(Vector2 vector2, float f4, float f5, float f6) {
        float f7 = vector2.f8838x;
        float f8 = vector2.f8839y;
        return (((1.0f - f7) - f8) * f4) + (f7 * f5) + (f8 * f6);
    }

    public static Vector2 fromBarycoord(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24, Vector2 vector25) {
        float f4 = vector2.f8838x;
        float f5 = vector2.f8839y;
        float f6 = (1.0f - f4) - f5;
        vector25.f8838x = (vector22.f8838x * f6) + (f4 * vector23.f8838x) + (vector24.f8838x * f5);
        vector25.f8839y = (f6 * vector22.f8839y) + (vector2.f8838x * vector23.f8839y) + (f5 * vector24.f8839y);
        return vector25;
    }

    public static boolean isCCW(float[] fArr, int i4, int i5) {
        return !isClockwise(fArr, i4, i5);
    }

    public static boolean isClockwise(float[] fArr, int i4, int i5) {
        if (i5 <= 2) {
            return false;
        }
        int i6 = i5 + i4;
        int i7 = i6 - 2;
        float f4 = fArr[i7];
        float f5 = fArr[i6 - 1];
        float f6 = 0.0f;
        while (i4 <= i7) {
            float f7 = fArr[i4];
            float f8 = fArr[i4 + 1];
            f6 += (f4 * f8) - (f5 * f7);
            i4 += 2;
            f4 = f7;
            f5 = f8;
        }
        return f6 < 0.0f;
    }

    public static float lowestPositiveRoot(float f4, float f5, float f6) {
        float f7 = (f5 * f5) - ((4.0f * f4) * f6);
        if (f7 < 0.0f) {
            return Float.NaN;
        }
        float sqrt = (float) Math.sqrt(f7);
        float f8 = 1.0f / (f4 * 2.0f);
        float f9 = -f5;
        float f10 = (f9 - sqrt) * f8;
        float f11 = (f9 + sqrt) * f8;
        if (f10 > f11) {
            f10 = f11;
            f11 = f10;
        }
        if (f10 > 0.0f) {
            return f10;
        }
        if (f11 > 0.0f) {
            return f11;
        }
        return Float.NaN;
    }

    public static float polygonArea(float[] fArr, int i4, int i5) {
        int i6 = i5 + i4;
        int i7 = i6 - 2;
        float f4 = fArr[i7];
        float f5 = fArr[i6 - 1];
        float f6 = 0.0f;
        while (i4 <= i7) {
            float f7 = fArr[i4];
            float f8 = fArr[i4 + 1];
            f6 += (f4 * f8) - (f5 * f7);
            i4 += 2;
            f4 = f7;
            f5 = f8;
        }
        return f6 * 0.5f;
    }

    public static Vector2 polygonCentroid(float[] fArr, int i4, int i5, Vector2 vector2) {
        if (i5 < 6) {
            throw new IllegalArgumentException(Application.s("ଂ"));
        }
        int i6 = i5 + i4;
        int i7 = i6 - 2;
        float f4 = fArr[i7];
        float f5 = fArr[i6 - 1];
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        while (i4 <= i7) {
            float f9 = fArr[i4];
            float f10 = fArr[i4 + 1];
            float f11 = (f4 * f10) - (f9 * f5);
            f6 += f11;
            f7 += (f4 + f9) * f11;
            f8 += (f5 + f10) * f11;
            i4 += 2;
            f4 = f9;
            f5 = f10;
        }
        if (f6 == 0.0f) {
            vector2.f8838x = 0.0f;
            vector2.f8839y = 0.0f;
        } else {
            float f12 = f6 * 0.5f * 6.0f;
            vector2.f8838x = f7 / f12;
            vector2.f8839y = f8 / f12;
        }
        return vector2;
    }

    public static Vector2 quadrilateralCentroid(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, Vector2 vector2) {
        float f12 = ((f6 + f4) + f8) / 3.0f;
        float f13 = ((f7 + f5) + f9) / 3.0f;
        vector2.f8838x = f12 - ((f12 - (((f4 + f10) + f8) / 3.0f)) / 2.0f);
        vector2.f8839y = f13 - ((f13 - (((f5 + f11) + f9) / 3.0f)) / 2.0f);
        return vector2;
    }

    public static void reverseVertices(float[] fArr, int i4, int i5) {
        int i6 = (i4 + i5) - 2;
        int i7 = (i5 / 2) + i4;
        while (i4 < i7) {
            int i8 = i6 - i4;
            float f4 = fArr[i4];
            int i9 = i4 + 1;
            float f5 = fArr[i9];
            fArr[i4] = fArr[i8];
            int i10 = i8 + 1;
            fArr[i9] = fArr[i10];
            fArr[i8] = f4;
            fArr[i10] = f5;
            i4 += 2;
        }
    }

    public static Vector2 toBarycoord(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24, Vector2 vector25) {
        Vector2 sub = tmp1.set(vector23).sub(vector22);
        Vector2 sub2 = tmp2.set(vector24).sub(vector22);
        Vector2 sub3 = tmp3.set(vector2).sub(vector22);
        float dot = sub.dot(sub);
        float dot2 = sub.dot(sub2);
        float dot3 = sub2.dot(sub2);
        float dot4 = sub3.dot(sub);
        float dot5 = sub3.dot(sub2);
        float f4 = (dot * dot3) - (dot2 * dot2);
        vector25.f8838x = ((dot3 * dot4) - (dot2 * dot5)) / f4;
        vector25.f8839y = ((dot * dot5) - (dot2 * dot4)) / f4;
        return vector25;
    }

    public static float triangleArea(float f4, float f5, float f6, float f7, float f8, float f9) {
        return Math.abs(((f4 - f8) * (f7 - f5)) - ((f4 - f6) * (f9 - f5))) * 0.5f;
    }

    public static Vector2 triangleCentroid(float f4, float f5, float f6, float f7, float f8, float f9, Vector2 vector2) {
        vector2.f8838x = ((f4 + f6) + f8) / 3.0f;
        vector2.f8839y = ((f5 + f7) + f9) / 3.0f;
        return vector2;
    }

    public static Vector2 triangleCircumcenter(float f4, float f5, float f6, float f7, float f8, float f9, Vector2 vector2) {
        float f10 = f6 - f4;
        float f11 = f7 - f5;
        float f12 = f8 - f6;
        float f13 = f9 - f7;
        float f14 = f4 - f8;
        float f15 = f5 - f9;
        float f16 = (f12 * f11) - (f10 * f13);
        if (Math.abs(f16) < 1.0E-6f) {
            throw new IllegalArgumentException(Application.s("ଃ"));
        }
        float f17 = f16 * 2.0f;
        float f18 = (f4 * f4) + (f5 * f5);
        float f19 = (f6 * f6) + (f7 * f7);
        float f20 = (f8 * f8) + (f9 * f9);
        vector2.set((((f13 * f18) + (f15 * f19)) + (f11 * f20)) / f17, (-(((f18 * f12) + (f19 * f14)) + (f20 * f10))) / f17);
        return vector2;
    }

    public static float triangleCircumradius(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10;
        float f11;
        float f12 = f7 - f5;
        if (Math.abs(f12) < 1.0E-6f) {
            float f13 = (-(f8 - f6)) / (f9 - f7);
            float f14 = (f8 + f6) / 2.0f;
            f10 = (f6 + f4) / 2.0f;
            f11 = (f13 * (f10 - f14)) + ((f7 + f9) / 2.0f);
        } else {
            float f15 = f9 - f7;
            if (Math.abs(f15) < 1.0E-6f) {
                float f16 = (-(f6 - f4)) / f12;
                float f17 = (f4 + f6) / 2.0f;
                f10 = (f8 + f6) / 2.0f;
                f11 = (f16 * (f10 - f17)) + ((f7 + f5) / 2.0f);
            } else {
                float f18 = (-(f6 - f4)) / f12;
                float f19 = (-(f8 - f6)) / f15;
                float f20 = (f4 + f6) / 2.0f;
                float f21 = (f6 + f8) / 2.0f;
                float f22 = (f5 + f7) / 2.0f;
                f10 = ((((f18 * f20) - (f21 * f19)) + ((f7 + f9) / 2.0f)) - f22) / (f18 - f19);
                f11 = (f18 * (f10 - f20)) + f22;
            }
        }
        float f23 = f4 - f10;
        float f24 = f5 - f11;
        return (float) Math.sqrt((f23 * f23) + (f24 * f24));
    }

    public static float triangleQuality(float f4, float f5, float f6, float f7, float f8, float f9) {
        return ((float) Math.sqrt(Math.min((f4 * f4) + (f5 * f5), Math.min((f6 * f6) + (f7 * f7), (f8 * f8) + (f9 * f9))))) / triangleCircumradius(f4, f5, f6, f7, f8, f9);
    }
}
