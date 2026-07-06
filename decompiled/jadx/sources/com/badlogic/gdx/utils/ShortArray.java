package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ShortArray {
    public short[] items;
    public boolean ordered;
    public int size;

    public ShortArray() {
        this(true, 16);
    }

    public ShortArray(int i4) {
        this(true, i4);
    }

    public ShortArray(ShortArray shortArray) {
        this.ordered = shortArray.ordered;
        int i4 = shortArray.size;
        this.size = i4;
        short[] sArr = new short[i4];
        this.items = sArr;
        System.arraycopy(shortArray.items, 0, sArr, 0, i4);
    }

    public ShortArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new short[i4];
    }

    public ShortArray(boolean z4, short[] sArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(sArr, i4, this.items, 0, i5);
    }

    public ShortArray(short[] sArr) {
        this(true, sArr, 0, sArr.length);
    }

    public static ShortArray with(short... sArr) {
        return new ShortArray(sArr);
    }

    public void add(int i4) {
        short[] sArr = this.items;
        int i5 = this.size;
        if (i5 == sArr.length) {
            sArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        int i6 = this.size;
        this.size = i6 + 1;
        sArr[i6] = (short) i4;
    }

    public void add(short s4) {
        short[] sArr = this.items;
        int i4 = this.size;
        if (i4 == sArr.length) {
            sArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        sArr[i5] = s4;
    }

    public void add(short s4, short s5) {
        short[] sArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= sArr.length) {
            sArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        sArr[i5] = s4;
        sArr[i5 + 1] = s5;
        this.size = i5 + 2;
    }

    public void add(short s4, short s5, short s6) {
        short[] sArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= sArr.length) {
            sArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        sArr[i5] = s4;
        sArr[i5 + 1] = s5;
        sArr[i5 + 2] = s6;
        this.size = i5 + 3;
    }

    public void add(short s4, short s5, short s6, short s7) {
        short[] sArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= sArr.length) {
            sArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        sArr[i5] = s4;
        sArr[i5 + 1] = s5;
        sArr[i5 + 2] = s6;
        sArr[i5 + 3] = s7;
        this.size = i5 + 4;
    }

    public void addAll(ShortArray shortArray) {
        addAll(shortArray.items, 0, shortArray.size);
    }

    public void addAll(ShortArray shortArray, int i4, int i5) {
        if (i4 + i5 <= shortArray.size) {
            addAll(shortArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("\u0e69") + i4 + Application.s("\u0e6a") + i5 + Application.s("\u0e6b") + shortArray.size);
    }

    public void addAll(short... sArr) {
        addAll(sArr, 0, sArr.length);
    }

    public void addAll(short[] sArr, int i4, int i5) {
        short[] sArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > sArr2.length) {
            sArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(sArr, i4, sArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean contains(short s4) {
        int i4 = this.size - 1;
        short[] sArr = this.items;
        while (i4 >= 0) {
            int i5 = i4 - 1;
            if (sArr[i4] == s4) {
                return true;
            }
            i4 = i5;
        }
        return false;
    }

    public short[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("\u0e6c") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof ShortArray)) {
            return false;
        }
        ShortArray shortArray = (ShortArray) obj;
        if (!shortArray.ordered || (i4 = this.size) != shortArray.size) {
            return false;
        }
        short[] sArr = this.items;
        short[] sArr2 = shortArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (sArr[i5] != sArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public short first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("\u0e6d"));
    }

    public short get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("\u0e6e") + i4 + Application.s("\u0e6f") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        short[] sArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + sArr[i6];
        }
        return i5;
    }

    public void incr(int i4, short s4) {
        if (i4 < this.size) {
            short[] sArr = this.items;
            sArr[i4] = (short) (sArr[i4] + s4);
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0e6e") + i4 + Application.s("\u0e6f") + this.size);
    }

    public void incr(short s4) {
        short[] sArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            sArr[i5] = (short) (sArr[i5] + s4);
        }
    }

    public int indexOf(short s4) {
        short[] sArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (sArr[i5] == s4) {
                return i5;
            }
        }
        return -1;
    }

    public void insert(int i4, short s4) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0e70") + i4 + Application.s("\u0e71") + this.size);
        }
        short[] sArr = this.items;
        if (i5 == sArr.length) {
            sArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(sArr, i4, sArr, i4 + 1, this.size - i4);
        } else {
            sArr[this.size] = sArr[i4];
        }
        this.size++;
        sArr[i4] = s4;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0e70") + i4 + Application.s("\u0e71") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        short[] sArr = this.items;
        System.arraycopy(sArr, i4, sArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(short s4) {
        short[] sArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            if (sArr[i4] == s4) {
                return i4;
            }
        }
        return -1;
    }

    public void mul(int i4, short s4) {
        if (i4 < this.size) {
            short[] sArr = this.items;
            sArr[i4] = (short) (sArr[i4] * s4);
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0e6e") + i4 + Application.s("\u0e6f") + this.size);
    }

    public void mul(short s4) {
        short[] sArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            sArr[i5] = (short) (sArr[i5] * s4);
        }
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public short peek() {
        return this.items[this.size - 1];
    }

    public short pop() {
        short[] sArr = this.items;
        int i4 = this.size - 1;
        this.size = i4;
        return sArr[i4];
    }

    public short random() {
        int i4 = this.size;
        if (i4 == 0) {
            return (short) 0;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(ShortArray shortArray) {
        int i4 = this.size;
        short[] sArr = this.items;
        int i5 = shortArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            short s4 = shortArray.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    break;
                }
                if (s4 == sArr[i8]) {
                    removeIndex(i8);
                    i6--;
                    break;
                }
                i8++;
            }
        }
        return i6 != i4;
    }

    public short removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0e6e") + i4 + Application.s("\u0e6f") + this.size);
        }
        short[] sArr = this.items;
        short s4 = sArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(sArr, i4 + 1, sArr, i4, i6 - i4);
        } else {
            sArr[i4] = sArr[i6];
        }
        return s4;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0e73") + i5 + Application.s("\u0e6f") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0e72") + i4 + Application.s("\u0e71") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            short[] sArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(sArr, i9, sArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            short[] sArr2 = this.items;
            System.arraycopy(sArr2, max, sArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    public boolean removeValue(short s4) {
        short[] sArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (sArr[i5] == s4) {
                removeIndex(i5);
                return true;
            }
        }
        return false;
    }

    protected short[] resize(int i4) {
        short[] sArr = new short[i4];
        System.arraycopy(this.items, 0, sArr, 0, Math.min(this.size, i4));
        this.items = sArr;
        return sArr;
    }

    public void reverse() {
        short[] sArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            short s4 = sArr[i7];
            sArr[i7] = sArr[i8];
            sArr[i8] = s4;
        }
    }

    public void set(int i4, short s4) {
        if (i4 < this.size) {
            this.items[i4] = s4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0e6e") + i4 + Application.s("\u0e6f") + this.size);
    }

    public short[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("\u0e74") + i4);
    }

    public short[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        short[] sArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            short s4 = sArr[i4];
            sArr[i4] = sArr[random];
            sArr[random] = s4;
        }
    }

    public void sort() {
        Arrays.sort(this.items, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("\u0e6f");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0e76") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            short[] sArr = this.items;
            short s5 = sArr[i4];
            sArr[i4] = sArr[i5];
            sArr[i5] = s5;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0e75") + i5 + s4 + this.size);
    }

    public short[] toArray() {
        int i4 = this.size;
        short[] sArr = new short[i4];
        System.arraycopy(this.items, 0, sArr, 0, i4);
        return sArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("\u0e77");
        }
        short[] sArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append((int) sArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("\u0e78"));
            stringBuilder.append((int) sArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        short[] sArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append((int) sArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append((int) sArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
