package com.badlogic.gdx.utils;

/* loaded from: classes.dex */
public final class NumberUtils {
    public static long doubleToLongBits(double d3) {
        return Double.doubleToLongBits(d3);
    }

    public static int floatToIntBits(float f4) {
        return Float.floatToIntBits(f4);
    }

    public static int floatToIntColor(float f4) {
        return Float.floatToRawIntBits(f4) | (((int) ((r2 >>> 24) * 1.003937f)) << 24);
    }

    public static int floatToRawIntBits(float f4) {
        return Float.floatToRawIntBits(f4);
    }

    public static float intBitsToFloat(int i4) {
        return Float.intBitsToFloat(i4);
    }

    public static float intToFloatColor(int i4) {
        return Float.intBitsToFloat(i4 & (-16777217));
    }

    public static double longBitsToDouble(long j2) {
        return Double.longBitsToDouble(j2);
    }
}
