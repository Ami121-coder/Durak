package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class IntArray {
    public int[] items;
    public boolean ordered;
    public int size;

    public IntArray() {
        this(true, 16);
    }

    public IntArray(int i4) {
        this(true, i4);
    }

    public IntArray(IntArray intArray) {
        this.ordered = intArray.ordered;
        int i4 = intArray.size;
        this.size = i4;
        int[] iArr = new int[i4];
        this.items = iArr;
        System.arraycopy(intArray.items, 0, iArr, 0, i4);
    }

    public IntArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new int[i4];
    }

    public IntArray(boolean z4, int[] iArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(iArr, i4, this.items, 0, i5);
    }

    public IntArray(int[] iArr) {
        this(true, iArr, 0, iArr.length);
    }

    public static IntArray with(int... iArr) {
        return new IntArray(iArr);
    }

    public void add(int i4) {
        int[] iArr = this.items;
        int i5 = this.size;
        if (i5 == iArr.length) {
            iArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        int i6 = this.size;
        this.size = i6 + 1;
        iArr[i6] = i4;
    }

    public void add(int i4, int i5) {
        int[] iArr = this.items;
        int i6 = this.size;
        if (i6 + 1 >= iArr.length) {
            iArr = resize(Math.max(8, (int) (i6 * 1.75f)));
        }
        int i7 = this.size;
        iArr[i7] = i4;
        iArr[i7 + 1] = i5;
        this.size = i7 + 2;
    }

    public void add(int i4, int i5, int i6) {
        int[] iArr = this.items;
        int i7 = this.size;
        if (i7 + 2 >= iArr.length) {
            iArr = resize(Math.max(8, (int) (i7 * 1.75f)));
        }
        int i8 = this.size;
        iArr[i8] = i4;
        iArr[i8 + 1] = i5;
        iArr[i8 + 2] = i6;
        this.size = i8 + 3;
    }

    public void add(int i4, int i5, int i6, int i7) {
        int[] iArr = this.items;
        int i8 = this.size;
        if (i8 + 3 >= iArr.length) {
            iArr = resize(Math.max(8, (int) (i8 * 1.8f)));
        }
        int i9 = this.size;
        iArr[i9] = i4;
        iArr[i9 + 1] = i5;
        iArr[i9 + 2] = i6;
        iArr[i9 + 3] = i7;
        this.size = i9 + 4;
    }

    public void addAll(IntArray intArray) {
        addAll(intArray.items, 0, intArray.size);
    }

    public void addAll(IntArray intArray, int i4, int i5) {
        if (i4 + i5 <= intArray.size) {
            addAll(intArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ണ") + i4 + Application.s("ത") + i5 + Application.s("ഥ") + intArray.size);
    }

    public void addAll(int... iArr) {
        addAll(iArr, 0, iArr.length);
    }

    public void addAll(int[] iArr, int i4, int i5) {
        int[] iArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > iArr2.length) {
            iArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(iArr, i4, iArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean contains(int i4) {
        int i5 = this.size - 1;
        int[] iArr = this.items;
        while (i5 >= 0) {
            int i6 = i5 - 1;
            if (iArr[i5] == i4) {
                return true;
            }
            i5 = i6;
        }
        return false;
    }

    public int[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ദ") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof IntArray)) {
            return false;
        }
        IntArray intArray = (IntArray) obj;
        if (!intArray.ordered || (i4 = this.size) != intArray.size) {
            return false;
        }
        int[] iArr = this.items;
        int[] iArr2 = intArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (iArr[i5] != iArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public int first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("ധ"));
    }

    public int get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("ന") + i4 + Application.s("ഩ") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        int[] iArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        return i5;
    }

    public void incr(int i4) {
        int[] iArr = this.items;
        int i5 = this.size;
        for (int i6 = 0; i6 < i5; i6++) {
            iArr[i6] = iArr[i6] + i4;
        }
    }

    public void incr(int i4, int i5) {
        if (i4 < this.size) {
            int[] iArr = this.items;
            iArr[i4] = iArr[i4] + i5;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ന") + i4 + Application.s("ഩ") + this.size);
    }

    public int indexOf(int i4) {
        int[] iArr = this.items;
        int i5 = this.size;
        for (int i6 = 0; i6 < i5; i6++) {
            if (iArr[i6] == i4) {
                return i6;
            }
        }
        return -1;
    }

    public void insert(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("പ") + i4 + Application.s("ഫ") + this.size);
        }
        int[] iArr = this.items;
        if (i6 == iArr.length) {
            iArr = resize(Math.max(8, (int) (i6 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(iArr, i4, iArr, i4 + 1, this.size - i4);
        } else {
            iArr[this.size] = iArr[i4];
        }
        this.size++;
        iArr[i4] = i5;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("പ") + i4 + Application.s("ഫ") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        int[] iArr = this.items;
        System.arraycopy(iArr, i4, iArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(int i4) {
        int[] iArr = this.items;
        for (int i5 = this.size - 1; i5 >= 0; i5--) {
            if (iArr[i5] == i4) {
                return i5;
            }
        }
        return -1;
    }

    public void mul(int i4) {
        int[] iArr = this.items;
        int i5 = this.size;
        for (int i6 = 0; i6 < i5; i6++) {
            iArr[i6] = iArr[i6] * i4;
        }
    }

    public void mul(int i4, int i5) {
        if (i4 < this.size) {
            int[] iArr = this.items;
            iArr[i4] = iArr[i4] * i5;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ന") + i4 + Application.s("ഩ") + this.size);
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public int peek() {
        return this.items[this.size - 1];
    }

    public int pop() {
        int[] iArr = this.items;
        int i4 = this.size - 1;
        this.size = i4;
        return iArr[i4];
    }

    public int random() {
        int i4 = this.size;
        if (i4 == 0) {
            return 0;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(IntArray intArray) {
        int i4 = this.size;
        int[] iArr = this.items;
        int i5 = intArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = intArray.get(i7);
            int i9 = 0;
            while (true) {
                if (i9 >= i6) {
                    break;
                }
                if (i8 == iArr[i9]) {
                    removeIndex(i9);
                    i6--;
                    break;
                }
                i9++;
            }
        }
        return i6 != i4;
    }

    public int removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("ന") + i4 + Application.s("ഩ") + this.size);
        }
        int[] iArr = this.items;
        int i6 = iArr[i4];
        int i7 = i5 - 1;
        this.size = i7;
        if (this.ordered) {
            System.arraycopy(iArr, i4 + 1, iArr, i4, i7 - i4);
        } else {
            iArr[i4] = iArr[i7];
        }
        return i6;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ഭ") + i5 + Application.s("ഩ") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("ബ") + i4 + Application.s("ഫ") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            int[] iArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(iArr, i9, iArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            int[] iArr2 = this.items;
            System.arraycopy(iArr2, max, iArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    public boolean removeValue(int i4) {
        int[] iArr = this.items;
        int i5 = this.size;
        for (int i6 = 0; i6 < i5; i6++) {
            if (iArr[i6] == i4) {
                removeIndex(i6);
                return true;
            }
        }
        return false;
    }

    protected int[] resize(int i4) {
        int[] iArr = new int[i4];
        System.arraycopy(this.items, 0, iArr, 0, Math.min(this.size, i4));
        this.items = iArr;
        return iArr;
    }

    public void reverse() {
        int[] iArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            int i9 = iArr[i7];
            iArr[i7] = iArr[i8];
            iArr[i8] = i9;
        }
    }

    public void set(int i4, int i5) {
        if (i4 < this.size) {
            this.items[i4] = i5;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ന") + i4 + Application.s("ഩ") + this.size);
    }

    public int[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("മ") + i4);
    }

    public int[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        int[] iArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            int i5 = iArr[i4];
            iArr[i4] = iArr[random];
            iArr[random] = i5;
        }
    }

    public void sort() {
        Arrays.sort(this.items, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("ഩ");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ര") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            int[] iArr = this.items;
            int i7 = iArr[i4];
            iArr[i4] = iArr[i5];
            iArr[i5] = i7;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("യ") + i5 + s4 + this.size);
    }

    public int[] toArray() {
        int i4 = this.size;
        int[] iArr = new int[i4];
        System.arraycopy(this.items, 0, iArr, 0, i4);
        return iArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("റ");
        }
        int[] iArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(iArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("ല"));
            stringBuilder.append(iArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        int[] iArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append(iArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append(iArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
