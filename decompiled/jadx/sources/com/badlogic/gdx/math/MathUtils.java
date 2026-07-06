package com.badlogic.gdx.math;

import com.badlogic.gdx.graphics.GL20;
import java.util.Random;

/* loaded from: classes.dex */
public final class MathUtils {
    private static final double BIG_ENOUGH_CEIL = 16384.999999999996d;
    private static final double BIG_ENOUGH_FLOOR = 16384.0d;
    private static final int BIG_ENOUGH_INT = 16384;
    private static final double BIG_ENOUGH_ROUND = 16384.5d;
    private static final double CEIL = 0.9999999d;
    public static final float E = 2.7182817f;
    public static final float FLOAT_ROUNDING_ERROR = 1.0E-6f;
    public static final float HALF_PI = 1.5707964f;
    public static final float PI = 3.1415927f;
    public static final float PI2 = 6.2831855f;
    private static final int SIN_BITS = 14;
    private static final int SIN_COUNT = 16384;
    private static final int SIN_MASK = 16383;
    private static final float degFull = 360.0f;
    public static final float degRad = 0.017453292f;
    private static final float degToIndex = 45.511112f;
    public static final float degreesToRadians = 0.017453292f;
    public static final float nanoToSec = 1.0E-9f;
    public static final float radDeg = 57.295776f;
    private static final float radFull = 6.2831855f;
    private static final float radToIndex = 2607.5945f;
    public static final float radiansToDegrees = 57.295776f;
    public static Random random = new RandomXS128();

    /* loaded from: classes.dex */
    private static class Sin {
        static final float[] table = new float[GL20.GL_COLOR_BUFFER_BIT];

        static {
            for (int i4 = 0; i4 < 16384; i4++) {
                table[i4] = (float) Math.sin(((i4 + 0.5f) / 16384.0f) * 6.2831855f);
            }
            float[] fArr = table;
            fArr[0] = 0.0f;
            fArr[4096] = 1.0f;
            fArr[8192] = 0.0f;
            fArr[12288] = -1.0f;
        }

        private Sin() {
        }
    }

    private MathUtils() {
    }

    public static float acos(float f4) {
        float f5 = f4 * f4;
        float f6 = f4 * f5;
        return f4 >= 0.0f ? ((float) Math.sqrt(1.0f - f4)) * (((1.5707288f - (f4 * 0.2121144f)) + (f5 * 0.074261f)) - (f6 * 0.0187293f)) : 3.1415927f - (((float) Math.sqrt(1.0f + f4)) * ((((f4 * 0.2121144f) + 1.5707288f) + (f5 * 0.074261f)) + (f6 * 0.0187293f)));
    }

    public static float acosDeg(float f4) {
        float f5 = f4 * f4;
        float f6 = f4 * f5;
        return f4 >= 0.0f ? ((float) Math.sqrt(1.0f - f4)) * (((89.99613f - (f4 * 12.153259f)) + (f5 * 4.254842f)) - (f6 * 1.0731097f)) : 180.0f - (((float) Math.sqrt(1.0f + f4)) * ((((f4 * 12.153259f) + 89.99613f) + (f5 * 4.254842f)) + (f6 * 1.0731097f)));
    }

    public static float asin(float f4) {
        float f5 = f4 * f4;
        return f4 >= 0.0f ? 1.5707964f - (((float) Math.sqrt(1.0f - f4)) * (((1.5707288f - (f4 * 0.2121144f)) + (f5 * 0.074261f)) - ((f4 * f5) * 0.0187293f))) : (((float) Math.sqrt(1.0f + f4)) * ((((f4 * 0.2121144f) + 1.5707288f) + (f5 * 0.074261f)) + (r1 * 0.0187293f))) - 1.5707964f;
    }

    public static float asinDeg(float f4) {
        float f5 = f4 * f4;
        float f6 = f4 * f5;
        return f4 >= 0.0f ? 90.0f - (((float) Math.sqrt(1.0f - f4)) * (((89.99613f - (f4 * 12.15326f)) + (f5 * 4.254842f)) - (f6 * 1.0731099f))) : (((float) Math.sqrt(1.0f + f4)) * ((((f4 * 12.15326f) + 89.99613f) + (f5 * 4.254842f)) + (f6 * 1.0731099f))) - 90.0f;
    }

    public static float atan(float f4) {
        double min = Math.min(Math.abs(f4), Double.MAX_VALUE);
        double d3 = (min - 1.0d) / (min + 1.0d);
        double d4 = d3 * d3;
        double d5 = d3 * d4;
        double d6 = d5 * d4;
        double d7 = d6 * d4;
        double d8 = d7 * d4;
        return Math.signum(f4) * ((float) (((((((d3 * 0.99997726d) - (d5 * 0.33262347d)) + (d6 * 0.19354346d)) - (d7 * 0.11643287d)) + (d8 * 0.05265332d)) - ((d4 * d8) * 0.0117212d)) + 0.7853981633974483d));
    }

    public static float atan2(float f4, float f5) {
        float f6 = f4 / f5;
        if (f6 != f6) {
            f6 = f4 == f5 ? 1.0f : -1.0f;
        } else {
            float f7 = f6 - f6;
            if (f7 != f7) {
                f5 = 0.0f;
            }
        }
        return f5 > 0.0f ? atanUnchecked(f6) : f5 < 0.0f ? f4 >= 0.0f ? atanUnchecked(f6) + 3.1415927f : atanUnchecked(f6) - 3.1415927f : f4 > 0.0f ? f5 + 1.5707964f : f4 < 0.0f ? f5 - 1.5707964f : f5 + f4;
    }

    public static float atan2Deg(float f4, float f5) {
        double atanUncheckedDeg;
        float f6 = f4 / f5;
        if (f6 != f6) {
            f6 = f4 == f5 ? 1.0f : -1.0f;
        } else {
            float f7 = f6 - f6;
            if (f7 != f7) {
                f5 = 0.0f;
            }
        }
        if (f5 > 0.0f) {
            atanUncheckedDeg = atanUncheckedDeg(f6);
        } else {
            if (f5 >= 0.0f) {
                return f4 > 0.0f ? f5 + 90.0f : f4 < 0.0f ? f5 - 90.0f : f5 + f4;
            }
            atanUncheckedDeg = f4 >= 0.0f ? atanUncheckedDeg(f6) + 180.0d : atanUncheckedDeg(f6) - 180.0d;
        }
        return (float) atanUncheckedDeg;
    }

    public static float atan2Deg360(float f4, float f5) {
        float f6;
        double atanUncheckedDeg;
        double d3;
        double d4;
        float f7 = f4 / f5;
        if (f7 != f7) {
            f7 = f4 == f5 ? 1.0f : -1.0f;
        } else {
            float f8 = f7 - f7;
            if (f8 != f8) {
                f5 = 0.0f;
            }
        }
        if (f5 > 0.0f) {
            if (f4 >= 0.0f) {
                d4 = atanUncheckedDeg(f7);
                return (float) d4;
            }
            atanUncheckedDeg = atanUncheckedDeg(f7);
            d3 = 360.0d;
        } else {
            if (f5 >= 0.0f) {
                if (f4 > 0.0f) {
                    f6 = 90.0f;
                } else {
                    if (f4 >= 0.0f) {
                        return f5 + f4;
                    }
                    f6 = 270.0f;
                }
                return f5 + f6;
            }
            atanUncheckedDeg = atanUncheckedDeg(f7);
            d3 = 180.0d;
        }
        d4 = atanUncheckedDeg + d3;
        return (float) d4;
    }

    public static float atanDeg(float f4) {
        double min = Math.min(Math.abs(f4), Double.MAX_VALUE);
        double d3 = (min - 1.0d) / (min + 1.0d);
        double d4 = d3 * d3;
        double d5 = d3 * d4;
        double d6 = d5 * d4;
        double d7 = d6 * d4;
        double d8 = d7 * d4;
        return (float) (Math.signum(f4) * (((((((d3 * 57.2944766070562d) - (d5 * 19.05792099799635d)) + (d6 * 11.089223410359068d)) - (d7 * 6.6711120475953765d)) + (d8 * 3.016813013351768d)) - ((d4 * d8) * 0.6715752908287405d)) + 45.0d));
    }

    public static float atanUnchecked(double d3) {
        double abs = Math.abs(d3);
        double d4 = (abs - 1.0d) / (abs + 1.0d);
        double d5 = d4 * d4;
        double d6 = d4 * d5;
        double d7 = d6 * d5;
        double d8 = d7 * d5;
        double d9 = d8 * d5;
        return (float) (Math.signum(d3) * (((((((d4 * 0.99997726d) - (d6 * 0.33262347d)) + (d7 * 0.19354346d)) - (d8 * 0.11643287d)) + (d9 * 0.05265332d)) - ((d5 * d9) * 0.0117212d)) + 0.7853981633974483d));
    }

    public static double atanUncheckedDeg(double d3) {
        double abs = Math.abs(d3);
        double d4 = (abs - 1.0d) / (abs + 1.0d);
        double d5 = d4 * d4;
        double d6 = d4 * d5;
        double d7 = d6 * d5;
        double d8 = d7 * d5;
        double d9 = d8 * d5;
        return Math.signum(d3) * (((((((d4 * 57.2944766070562d) - (d6 * 19.05792099799635d)) + (d7 * 11.089223410359068d)) - (d8 * 6.6711120475953765d)) + (d9 * 3.016813013351768d)) - ((d5 * d9) * 0.6715752908287405d)) + 45.0d);
    }

    public static int ceil(float f4) {
        return 16384 - ((int) (BIG_ENOUGH_FLOOR - f4));
    }

    public static int ceilPositive(float f4) {
        return (int) (f4 + CEIL);
    }

    public static double clamp(double d3, double d4, double d5) {
        return d3 < d4 ? d4 : d3 > d5 ? d5 : d3;
    }

    public static float clamp(float f4, float f5, float f6) {
        return f4 < f5 ? f5 : f4 > f6 ? f6 : f4;
    }

    public static int clamp(int i4, int i5, int i6) {
        return i4 < i5 ? i5 : i4 > i6 ? i6 : i4;
    }

    public static long clamp(long j2, long j4, long j5) {
        return j2 < j4 ? j4 : j2 > j5 ? j5 : j2;
    }

    public static short clamp(short s4, short s5, short s6) {
        return s4 < s5 ? s5 : s4 > s6 ? s6 : s4;
    }

    public static float cos(float f4) {
        return Sin.table[((int) ((f4 + 1.5707964f) * radToIndex)) & SIN_MASK];
    }

    public static float cosDeg(float f4) {
        return Sin.table[((int) ((f4 + 90.0f) * degToIndex)) & SIN_MASK];
    }

    public static int floor(float f4) {
        return ((int) (f4 + BIG_ENOUGH_FLOOR)) - 16384;
    }

    public static int floorPositive(float f4) {
        return (int) f4;
    }

    public static boolean isEqual(float f4, float f5) {
        return Math.abs(f4 - f5) <= 1.0E-6f;
    }

    public static boolean isEqual(float f4, float f5, float f6) {
        return Math.abs(f4 - f5) <= f6;
    }

    public static boolean isPowerOfTwo(int i4) {
        return i4 != 0 && (i4 & (i4 + (-1))) == 0;
    }

    public static boolean isZero(float f4) {
        return Math.abs(f4) <= 1.0E-6f;
    }

    public static boolean isZero(float f4, float f5) {
        return Math.abs(f4) <= f5;
    }

    public static float lerp(float f4, float f5, float f6) {
        return f4 + ((f5 - f4) * f6);
    }

    public static float lerpAngle(float f4, float f5, float f6) {
        return (((f4 + (((((((f5 - f4) % 6.2831855f) + 6.2831855f) + 3.1415927f) % 6.2831855f) - 3.1415927f) * f6)) % 6.2831855f) + 6.2831855f) % 6.2831855f;
    }

    public static float lerpAngleDeg(float f4, float f5, float f6) {
        return (((f4 + (((((((f5 - f4) % degFull) + degFull) + 180.0f) % degFull) - 180.0f) * f6)) % degFull) + degFull) % degFull;
    }

    public static float log(float f4, float f5) {
        return (float) (Math.log(f5) / Math.log(f4));
    }

    public static float log2(float f4) {
        return log(2.0f, f4);
    }

    public static float map(float f4, float f5, float f6, float f7, float f8) {
        return f6 + (((f8 - f4) * (f7 - f6)) / (f5 - f4));
    }

    public static int nextPowerOfTwo(int i4) {
        if (i4 == 0) {
            return 1;
        }
        int i5 = i4 - 1;
        int i6 = i5 | (i5 >> 1);
        int i7 = i6 | (i6 >> 2);
        int i8 = i7 | (i7 >> 4);
        int i9 = i8 | (i8 >> 8);
        return (i9 | (i9 >> 16)) + 1;
    }

    public static float norm(float f4, float f5, float f6) {
        return (f6 - f4) / (f5 - f4);
    }

    public static float random() {
        return random.nextFloat();
    }

    public static float random(float f4) {
        return random.nextFloat() * f4;
    }

    public static float random(float f4, float f5) {
        return f4 + (random.nextFloat() * (f5 - f4));
    }

    public static int random(int i4) {
        return random.nextInt(i4 + 1);
    }

    public static int random(int i4, int i5) {
        return i4 + random.nextInt((i5 - i4) + 1);
    }

    public static long random(long j2) {
        return random(0L, j2);
    }

    public static long random(long j2, long j4) {
        long nextLong = random.nextLong();
        if (j4 >= j2) {
            j2 = j4;
            j4 = j2;
        }
        long j5 = (j2 - j4) + 1;
        long j6 = nextLong & 4294967295L;
        long j7 = 4294967295L & j5;
        long j8 = nextLong >>> 32;
        long j9 = j5 >>> 32;
        return j4 + ((j7 * j8) >>> 32) + ((j6 * j9) >>> 32) + (j8 * j9);
    }

    public static boolean randomBoolean() {
        return random.nextBoolean();
    }

    public static boolean randomBoolean(float f4) {
        return random() < f4;
    }

    public static int randomSign() {
        return (random.nextInt() >> 31) | 1;
    }

    public static float randomTriangular() {
        return random.nextFloat() - random.nextFloat();
    }

    public static float randomTriangular(float f4) {
        return (random.nextFloat() - random.nextFloat()) * f4;
    }

    public static float randomTriangular(float f4, float f5) {
        return randomTriangular(f4, f5, (f4 + f5) * 0.5f);
    }

    public static float randomTriangular(float f4, float f5, float f6) {
        return random.nextFloat() <= (f6 - f4) / (f5 - f4) ? f4 + ((float) Math.sqrt(r0 * r1 * r2)) : f5 - ((float) Math.sqrt(((1.0f - r0) * r1) * (f5 - f6)));
    }

    public static int round(float f4) {
        return ((int) (f4 + BIG_ENOUGH_ROUND)) - 16384;
    }

    public static int roundPositive(float f4) {
        return (int) (f4 + 0.5f);
    }

    public static float sin(float f4) {
        return Sin.table[((int) (f4 * radToIndex)) & SIN_MASK];
    }

    public static float sinDeg(float f4) {
        return Sin.table[((int) (f4 * degToIndex)) & SIN_MASK];
    }

    public static float tan(float f4) {
        double d3 = (f4 / 3.1415927f) + 0.5f;
        float floor = (((float) (d3 - Math.floor(d3))) - 0.5f) * 3.1415927f;
        float f5 = floor * floor;
        float f6 = f5 * f5;
        return (floor * (((0.0010582011f * f6) - (0.11111111f * f5)) + 1.0f)) / (((f6 * 0.015873017f) - (f5 * 0.44444445f)) + 1.0f);
    }

    public static float tanDeg(float f4) {
        double d3 = (f4 * 0.0055555557f) + 0.5f;
        float floor = (((float) (d3 - Math.floor(d3))) - 0.5f) * 3.1415927f;
        float f5 = floor * floor;
        float f6 = f5 * f5;
        return (floor * (((0.0010582011f * f6) - (0.11111111f * f5)) + 1.0f)) / (((f6 * 0.015873017f) - (f5 * 0.44444445f)) + 1.0f);
    }
}
