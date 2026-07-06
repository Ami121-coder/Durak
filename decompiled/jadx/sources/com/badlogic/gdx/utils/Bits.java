package com.badlogic.gdx.utils;

import java.util.Arrays;

/* loaded from: classes.dex */
public class Bits {
    long[] bits;

    public Bits() {
        this.bits = new long[]{0};
    }

    public Bits(int i4) {
        this.bits = new long[]{0};
        checkCapacity(i4 >>> 6);
    }

    public Bits(Bits bits) {
        this.bits = new long[]{0};
        long[] jArr = new long[bits.bits.length];
        this.bits = jArr;
        long[] jArr2 = bits.bits;
        System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
    }

    private void checkCapacity(int i4) {
        long[] jArr = this.bits;
        if (i4 >= jArr.length) {
            long[] jArr2 = new long[i4 + 1];
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            this.bits = jArr2;
        }
    }

    public void and(Bits bits) {
        int min = Math.min(this.bits.length, bits.bits.length);
        for (int i4 = 0; min > i4; i4++) {
            long[] jArr = this.bits;
            jArr[i4] = jArr[i4] & bits.bits[i4];
        }
        long[] jArr2 = this.bits;
        if (jArr2.length > min) {
            int length = jArr2.length;
            while (length > min) {
                this.bits[min] = 0;
                min++;
            }
        }
    }

    public void andNot(Bits bits) {
        int length = this.bits.length;
        int length2 = bits.bits.length;
        for (int i4 = 0; i4 < length && i4 < length2; i4++) {
            long[] jArr = this.bits;
            jArr[i4] = jArr[i4] & (~bits.bits[i4]);
        }
    }

    public void clear() {
        Arrays.fill(this.bits, 0L);
    }

    public void clear(int i4) {
        int i5 = i4 >>> 6;
        long[] jArr = this.bits;
        if (i5 >= jArr.length) {
            return;
        }
        jArr[i5] = jArr[i5] & (~(1 << (i4 & 63)));
    }

    public boolean containsAll(Bits bits) {
        long[] jArr = this.bits;
        long[] jArr2 = bits.bits;
        int length = jArr2.length;
        int length2 = jArr.length;
        for (int i4 = length2; i4 < length; i4++) {
            if (jArr2[i4] != 0) {
                return false;
            }
        }
        for (int min = Math.min(length2, length) - 1; min >= 0; min--) {
            long j2 = jArr[min];
            long j4 = jArr2[min];
            if ((j2 & j4) != j4) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Bits bits = (Bits) obj;
        long[] jArr = bits.bits;
        int min = Math.min(this.bits.length, jArr.length);
        for (int i4 = 0; min > i4; i4++) {
            if (this.bits[i4] != jArr[i4]) {
                return false;
            }
        }
        return this.bits.length == jArr.length || length() == bits.length();
    }

    public void flip(int i4) {
        int i5 = i4 >>> 6;
        checkCapacity(i5);
        long[] jArr = this.bits;
        jArr[i5] = jArr[i5] ^ (1 << (i4 & 63));
    }

    public boolean get(int i4) {
        int i5 = i4 >>> 6;
        long[] jArr = this.bits;
        return i5 < jArr.length && (jArr[i5] & (1 << (i4 & 63))) != 0;
    }

    public boolean getAndClear(int i4) {
        int i5 = i4 >>> 6;
        long[] jArr = this.bits;
        if (i5 >= jArr.length) {
            return false;
        }
        long j2 = jArr[i5];
        long j4 = (~(1 << (i4 & 63))) & j2;
        jArr[i5] = j4;
        return j4 != j2;
    }

    public boolean getAndSet(int i4) {
        int i5 = i4 >>> 6;
        checkCapacity(i5);
        long[] jArr = this.bits;
        long j2 = jArr[i5];
        long j4 = (1 << (i4 & 63)) | j2;
        jArr[i5] = j4;
        return j4 == j2;
    }

    public int hashCode() {
        int length = length() >>> 6;
        int i4 = 0;
        for (int i5 = 0; length >= i5; i5++) {
            long j2 = this.bits[i5];
            i4 = (i4 * 127) + ((int) (j2 ^ (j2 >>> 32)));
        }
        return i4;
    }

    public boolean intersects(Bits bits) {
        long[] jArr = this.bits;
        long[] jArr2 = bits.bits;
        for (int min = Math.min(jArr.length, jArr2.length) - 1; min >= 0; min--) {
            if ((jArr[min] & jArr2[min]) != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        for (long j2 : this.bits) {
            if (j2 != 0) {
                return false;
            }
        }
        return true;
    }

    public int length() {
        long[] jArr = this.bits;
        for (int length = jArr.length - 1; length >= 0; length--) {
            long j2 = jArr[length];
            if (j2 != 0) {
                for (int i4 = 63; i4 >= 0; i4--) {
                    if (((1 << (i4 & 63)) & j2) != 0) {
                        return (length << 6) + i4 + 1;
                    }
                }
            }
        }
        return 0;
    }

    public int nextClearBit(int i4) {
        int length;
        long[] jArr = this.bits;
        int i5 = i4 >>> 6;
        int length2 = jArr.length;
        if (i5 < length2) {
            long j2 = jArr[i5];
            int i6 = i4 & 63;
            while (true) {
                if (i6 >= 64) {
                    loop1: while (true) {
                        i5++;
                        if (i5 >= length2) {
                            length = jArr.length;
                            break;
                        }
                        if (i5 == 0) {
                            return i5 << 6;
                        }
                        long j4 = jArr[i5];
                        i6 = 0;
                        while (i6 < 64) {
                            if (((1 << (i6 & 63)) & j4) == 0) {
                                break loop1;
                            }
                            i6++;
                        }
                    }
                } else {
                    if (((1 << (i6 & 63)) & j2) == 0) {
                        break;
                    }
                    i6++;
                }
            }
            return (i5 << 6) + i6;
        }
        length = jArr.length;
        return length << 6;
    }

    public int nextSetBit(int i4) {
        int i5;
        long[] jArr = this.bits;
        int i6 = i4 >>> 6;
        int length = jArr.length;
        if (i6 >= length) {
            return -1;
        }
        long j2 = jArr[i6];
        if (j2 != 0) {
            i5 = i4 & 63;
            while (i5 < 64) {
                if (((1 << (i5 & 63)) & j2) != 0) {
                    break;
                }
                i5++;
            }
        }
        loop1: while (true) {
            i6++;
            if (i6 >= length) {
                return -1;
            }
            if (i6 != 0) {
                long j4 = jArr[i6];
                if (j4 != 0) {
                    i5 = 0;
                    while (i5 < 64) {
                        if (((1 << (i5 & 63)) & j4) != 0) {
                            break loop1;
                        }
                        i5++;
                    }
                } else {
                    continue;
                }
            }
        }
        return (i6 << 6) + i5;
    }

    public boolean notEmpty() {
        return !isEmpty();
    }

    public int numBits() {
        return this.bits.length << 6;
    }

    public void or(Bits bits) {
        int min = Math.min(this.bits.length, bits.bits.length);
        for (int i4 = 0; min > i4; i4++) {
            long[] jArr = this.bits;
            jArr[i4] = jArr[i4] | bits.bits[i4];
        }
        long[] jArr2 = bits.bits;
        if (min < jArr2.length) {
            checkCapacity(jArr2.length);
            int length = bits.bits.length;
            while (length > min) {
                this.bits[min] = bits.bits[min];
                min++;
            }
        }
    }

    public void set(int i4) {
        int i5 = i4 >>> 6;
        checkCapacity(i5);
        long[] jArr = this.bits;
        jArr[i5] = jArr[i5] | (1 << (i4 & 63));
    }

    public void xor(Bits bits) {
        int min = Math.min(this.bits.length, bits.bits.length);
        for (int i4 = 0; min > i4; i4++) {
            long[] jArr = this.bits;
            jArr[i4] = jArr[i4] ^ bits.bits[i4];
        }
        long[] jArr2 = bits.bits;
        if (min < jArr2.length) {
            checkCapacity(jArr2.length);
            int length = bits.bits.length;
            while (length > min) {
                this.bits[min] = bits.bits[min];
                min++;
            }
        }
    }
}
