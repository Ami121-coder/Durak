package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;
import java.util.Random;

/* loaded from: classes.dex */
public class RandomXS128 extends Random {
    private static final double NORM_DOUBLE = 1.1102230246251565E-16d;
    private static final double NORM_FLOAT = 5.960464477539063E-8d;
    private long seed0;
    private long seed1;

    public RandomXS128() {
        setSeed(new Random().nextLong());
    }

    public RandomXS128(long j2) {
        setSeed(j2);
    }

    public RandomXS128(long j2, long j4) {
        setState(j2, j4);
    }

    private static final long murmurHash3(long j2) {
        long j4 = (j2 ^ (j2 >>> 33)) * (-49064778989728563L);
        long j5 = (j4 ^ (j4 >>> 33)) * (-4265267296055464877L);
        return j5 ^ (j5 >>> 33);
    }

    public long getState(int i4) {
        return i4 == 0 ? this.seed0 : this.seed1;
    }

    @Override // java.util.Random
    protected final int next(int i4) {
        return (int) (nextLong() & ((1 << i4) - 1));
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return (nextLong() & 1) != 0;
    }

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        int length = bArr.length;
        while (length != 0) {
            int i4 = length < 8 ? length : 8;
            long nextLong = nextLong();
            while (true) {
                int i5 = i4 - 1;
                if (i4 != 0) {
                    length--;
                    bArr[length] = (byte) nextLong;
                    nextLong >>= 8;
                    i4 = i5;
                }
            }
        }
    }

    @Override // java.util.Random
    public double nextDouble() {
        return (nextLong() >>> 11) * NORM_DOUBLE;
    }

    @Override // java.util.Random
    public float nextFloat() {
        return (float) ((nextLong() >>> 40) * NORM_FLOAT);
    }

    @Override // java.util.Random
    public int nextInt() {
        return (int) nextLong();
    }

    @Override // java.util.Random
    public int nextInt(int i4) {
        return (int) nextLong(i4);
    }

    @Override // java.util.Random
    public long nextLong() {
        long j2 = this.seed0;
        long j4 = this.seed1;
        this.seed0 = j4;
        long j5 = j2 ^ (j2 << 23);
        long j6 = ((j5 >>> 17) ^ (j5 ^ j4)) ^ (j4 >>> 26);
        this.seed1 = j6;
        return j6 + j4;
    }

    public long nextLong(long j2) {
        long nextLong;
        long j4;
        if (j2 <= 0) {
            throw new IllegalArgumentException(Application.s("\u0b29"));
        }
        do {
            nextLong = nextLong() >>> 1;
            j4 = nextLong % j2;
        } while ((nextLong - j4) + (j2 - 1) < 0);
        return j4;
    }

    @Override // java.util.Random
    public void setSeed(long j2) {
        if (j2 == 0) {
            j2 = Long.MIN_VALUE;
        }
        long murmurHash3 = murmurHash3(j2);
        setState(murmurHash3, murmurHash3(murmurHash3));
    }

    public void setState(long j2, long j4) {
        this.seed0 = j2;
        this.seed1 = j4;
    }
}
