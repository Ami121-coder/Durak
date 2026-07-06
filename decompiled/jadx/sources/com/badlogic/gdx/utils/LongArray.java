package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class LongArray {
    public long[] items;
    public boolean ordered;
    public int size;

    public LongArray() {
        this(true, 16);
    }

    public LongArray(int i4) {
        this(true, i4);
    }

    public LongArray(LongArray longArray) {
        this.ordered = longArray.ordered;
        int i4 = longArray.size;
        this.size = i4;
        long[] jArr = new long[i4];
        this.items = jArr;
        System.arraycopy(longArray.items, 0, jArr, 0, i4);
    }

    public LongArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new long[i4];
    }

    public LongArray(boolean z4, long[] jArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(jArr, i4, this.items, 0, i5);
    }

    public LongArray(long[] jArr) {
        this(true, jArr, 0, jArr.length);
    }

    public static LongArray with(long... jArr) {
        return new LongArray(jArr);
    }

    public void add(long j2) {
        long[] jArr = this.items;
        int i4 = this.size;
        if (i4 == jArr.length) {
            jArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        jArr[i5] = j2;
    }

    public void add(long j2, long j4) {
        long[] jArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= jArr.length) {
            jArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        jArr[i5] = j2;
        jArr[i5 + 1] = j4;
        this.size = i5 + 2;
    }

    public void add(long j2, long j4, long j5) {
        long[] jArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= jArr.length) {
            jArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        jArr[i5] = j2;
        jArr[i5 + 1] = j4;
        jArr[i5 + 2] = j5;
        this.size = i5 + 3;
    }

    public void add(long j2, long j4, long j5, long j6) {
        long[] jArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= jArr.length) {
            jArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        jArr[i5] = j2;
        jArr[i5 + 1] = j4;
        jArr[i5 + 2] = j5;
        jArr[i5 + 3] = j6;
        this.size = i5 + 4;
    }

    public void addAll(LongArray longArray) {
        addAll(longArray.items, 0, longArray.size);
    }

    public void addAll(LongArray longArray, int i4, int i5) {
        if (i4 + i5 <= longArray.size) {
            addAll(longArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ඳ") + i4 + Application.s("ප") + i5 + Application.s("ඵ") + longArray.size);
    }

    public void addAll(long... jArr) {
        addAll(jArr, 0, jArr.length);
    }

    public void addAll(long[] jArr, int i4, int i5) {
        long[] jArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > jArr2.length) {
            jArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(jArr, i4, jArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean contains(long j2) {
        int i4 = this.size - 1;
        long[] jArr = this.items;
        while (i4 >= 0) {
            int i5 = i4 - 1;
            if (jArr[i4] == j2) {
                return true;
            }
            i4 = i5;
        }
        return false;
    }

    public long[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("බ") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof LongArray)) {
            return false;
        }
        LongArray longArray = (LongArray) obj;
        if (!longArray.ordered || (i4 = this.size) != longArray.size) {
            return false;
        }
        long[] jArr = this.items;
        long[] jArr2 = longArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (jArr[i5] != jArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public long first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("භ"));
    }

    public long get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("ම") + i4 + Application.s("ඹ") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        long[] jArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j2 = jArr[i6];
            i5 = (i5 * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }
        return i5;
    }

    public void incr(int i4, long j2) {
        if (i4 < this.size) {
            long[] jArr = this.items;
            jArr[i4] = jArr[i4] + j2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ම") + i4 + Application.s("ඹ") + this.size);
    }

    public void incr(long j2) {
        long[] jArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            jArr[i5] = jArr[i5] + j2;
        }
    }

    public int indexOf(long j2) {
        long[] jArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (jArr[i5] == j2) {
                return i5;
            }
        }
        return -1;
    }

    public void insert(int i4, long j2) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("ය") + i4 + Application.s("ර") + this.size);
        }
        long[] jArr = this.items;
        if (i5 == jArr.length) {
            jArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(jArr, i4, jArr, i4 + 1, this.size - i4);
        } else {
            jArr[this.size] = jArr[i4];
        }
        this.size++;
        jArr[i4] = j2;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("ය") + i4 + Application.s("ර") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        long[] jArr = this.items;
        System.arraycopy(jArr, i4, jArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(long j2) {
        long[] jArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            if (jArr[i4] == j2) {
                return i4;
            }
        }
        return -1;
    }

    public void mul(int i4, long j2) {
        if (i4 < this.size) {
            long[] jArr = this.items;
            jArr[i4] = jArr[i4] * j2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ම") + i4 + Application.s("ඹ") + this.size);
    }

    public void mul(long j2) {
        long[] jArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            jArr[i5] = jArr[i5] * j2;
        }
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public long peek() {
        int i4 = this.size;
        if (i4 > 0) {
            return this.items[i4 - 1];
        }
        throw new IllegalStateException(Application.s("භ"));
    }

    public long pop() {
        int i4 = this.size;
        if (i4 <= 0) {
            throw new IllegalStateException(Application.s("භ"));
        }
        long[] jArr = this.items;
        int i5 = i4 - 1;
        this.size = i5;
        return jArr[i5];
    }

    public long random() {
        int i4 = this.size;
        if (i4 == 0) {
            return 0L;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(LongArray longArray) {
        int i4 = this.size;
        long[] jArr = this.items;
        int i5 = longArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            long j2 = longArray.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    break;
                }
                if (j2 == jArr[i8]) {
                    removeIndex(i8);
                    i6--;
                    break;
                }
                i8++;
            }
        }
        return i6 != i4;
    }

    public long removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("ම") + i4 + Application.s("ඹ") + this.size);
        }
        long[] jArr = this.items;
        long j2 = jArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(jArr, i4 + 1, jArr, i4, i6 - i4);
        } else {
            jArr[i4] = jArr[i6];
        }
        return j2;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ල") + i5 + Application.s("ඹ") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0dbc") + i4 + Application.s("ර") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            long[] jArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(jArr, i9, jArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            long[] jArr2 = this.items;
            System.arraycopy(jArr2, max, jArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    public boolean removeValue(long j2) {
        long[] jArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (jArr[i5] == j2) {
                removeIndex(i5);
                return true;
            }
        }
        return false;
    }

    protected long[] resize(int i4) {
        long[] jArr = new long[i4];
        System.arraycopy(this.items, 0, jArr, 0, Math.min(this.size, i4));
        this.items = jArr;
        return jArr;
    }

    public void reverse() {
        long[] jArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            long j2 = jArr[i7];
            jArr[i7] = jArr[i8];
            jArr[i8] = j2;
        }
    }

    public void set(int i4, long j2) {
        if (i4 < this.size) {
            this.items[i4] = j2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ම") + i4 + Application.s("ඹ") + this.size);
    }

    public long[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("\u0dbe") + i4);
    }

    public long[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        long[] jArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            long j2 = jArr[i4];
            jArr[i4] = jArr[random];
            jArr[random] = j2;
        }
    }

    public void sort() {
        Arrays.sort(this.items, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("ඹ");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ව") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            long[] jArr = this.items;
            long j2 = jArr[i4];
            jArr[i4] = jArr[i5];
            jArr[i5] = j2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0dbf") + i5 + s4 + this.size);
    }

    public long[] toArray() {
        int i4 = this.size;
        long[] jArr = new long[i4];
        System.arraycopy(this.items, 0, jArr, 0, i4);
        return jArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("ශ");
        }
        long[] jArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(jArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("ෂ"));
            stringBuilder.append(jArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        long[] jArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append(jArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append(jArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
