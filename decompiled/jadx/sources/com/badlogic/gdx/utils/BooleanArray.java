package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class BooleanArray {
    public boolean[] items;
    public boolean ordered;
    public int size;

    public BooleanArray() {
        this(true, 16);
    }

    public BooleanArray(int i4) {
        this(true, i4);
    }

    public BooleanArray(BooleanArray booleanArray) {
        this.ordered = booleanArray.ordered;
        int i4 = booleanArray.size;
        this.size = i4;
        boolean[] zArr = new boolean[i4];
        this.items = zArr;
        System.arraycopy(booleanArray.items, 0, zArr, 0, i4);
    }

    public BooleanArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new boolean[i4];
    }

    public BooleanArray(boolean z4, boolean[] zArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(zArr, i4, this.items, 0, i5);
    }

    public BooleanArray(boolean[] zArr) {
        this(true, zArr, 0, zArr.length);
    }

    public static BooleanArray with(boolean... zArr) {
        return new BooleanArray(zArr);
    }

    public void add(boolean z4) {
        boolean[] zArr = this.items;
        int i4 = this.size;
        if (i4 == zArr.length) {
            zArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        zArr[i5] = z4;
    }

    public void add(boolean z4, boolean z5) {
        boolean[] zArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= zArr.length) {
            zArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        zArr[i5] = z4;
        zArr[i5 + 1] = z5;
        this.size = i5 + 2;
    }

    public void add(boolean z4, boolean z5, boolean z6) {
        boolean[] zArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= zArr.length) {
            zArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        zArr[i5] = z4;
        zArr[i5 + 1] = z5;
        zArr[i5 + 2] = z6;
        this.size = i5 + 3;
    }

    public void add(boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean[] zArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= zArr.length) {
            zArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        zArr[i5] = z4;
        zArr[i5 + 1] = z5;
        zArr[i5 + 2] = z6;
        zArr[i5 + 3] = z7;
        this.size = i5 + 4;
    }

    public void addAll(BooleanArray booleanArray) {
        addAll(booleanArray.items, 0, booleanArray.size);
    }

    public void addAll(BooleanArray booleanArray, int i4, int i5) {
        if (i4 + i5 <= booleanArray.size) {
            addAll(booleanArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ೋ") + i4 + Application.s("ೌ") + i5 + Application.s("್") + booleanArray.size);
    }

    public void addAll(boolean... zArr) {
        addAll(zArr, 0, zArr.length);
    }

    public void addAll(boolean[] zArr, int i4, int i5) {
        boolean[] zArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > zArr2.length) {
            zArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(zArr, i4, zArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("\u0cce") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof BooleanArray)) {
            return false;
        }
        BooleanArray booleanArray = (BooleanArray) obj;
        if (!booleanArray.ordered || (i4 = this.size) != booleanArray.size) {
            return false;
        }
        boolean[] zArr = this.items;
        boolean[] zArr2 = booleanArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (zArr[i5] != zArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public boolean first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("\u0ccf"));
    }

    public boolean get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("\u0cd0") + i4 + Application.s("\u0cd1") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        boolean[] zArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + (zArr[i6] ? 1231 : 1237);
        }
        return i5;
    }

    public void insert(int i4, boolean z4) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0cd2") + i4 + Application.s("\u0cd3") + this.size);
        }
        boolean[] zArr = this.items;
        if (i5 == zArr.length) {
            zArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(zArr, i4, zArr, i4 + 1, this.size - i4);
        } else {
            zArr[this.size] = zArr[i4];
        }
        this.size++;
        zArr[i4] = z4;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0cd2") + i4 + Application.s("\u0cd3") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        boolean[] zArr = this.items;
        System.arraycopy(zArr, i4, zArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public boolean peek() {
        return this.items[this.size - 1];
    }

    public boolean pop() {
        boolean[] zArr = this.items;
        int i4 = this.size - 1;
        this.size = i4;
        return zArr[i4];
    }

    public boolean random() {
        int i4 = this.size;
        if (i4 == 0) {
            return false;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(BooleanArray booleanArray) {
        int i4 = this.size;
        boolean[] zArr = this.items;
        int i5 = booleanArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            boolean z4 = booleanArray.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    break;
                }
                if (z4 == zArr[i8]) {
                    removeIndex(i8);
                    i6--;
                    break;
                }
                i8++;
            }
        }
        return i6 != i4;
    }

    public boolean removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0cd0") + i4 + Application.s("\u0cd1") + this.size);
        }
        boolean[] zArr = this.items;
        boolean z4 = zArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(zArr, i4 + 1, zArr, i4, i6 - i4);
        } else {
            zArr[i4] = zArr[i6];
        }
        return z4;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ೕ") + i5 + Application.s("\u0cd1") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0cd4") + i4 + Application.s("\u0cd3") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            boolean[] zArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(zArr, i9, zArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            boolean[] zArr2 = this.items;
            System.arraycopy(zArr2, max, zArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    protected boolean[] resize(int i4) {
        boolean[] zArr = new boolean[i4];
        System.arraycopy(this.items, 0, zArr, 0, Math.min(this.size, i4));
        this.items = zArr;
        return zArr;
    }

    public void reverse() {
        boolean[] zArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            boolean z4 = zArr[i7];
            zArr[i7] = zArr[i8];
            zArr[i8] = z4;
        }
    }

    public void set(int i4, boolean z4) {
        if (i4 < this.size) {
            this.items[i4] = z4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0cd0") + i4 + Application.s("\u0cd1") + this.size);
    }

    public boolean[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ೖ") + i4);
    }

    public boolean[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        boolean[] zArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            boolean z4 = zArr[i4];
            zArr[i4] = zArr[random];
            zArr[random] = z4;
        }
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("\u0cd1");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0cd8") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            boolean[] zArr = this.items;
            boolean z4 = zArr[i4];
            zArr[i4] = zArr[i5];
            zArr[i5] = z4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0cd7") + i5 + s4 + this.size);
    }

    public boolean[] toArray() {
        int i4 = this.size;
        boolean[] zArr = new boolean[i4];
        System.arraycopy(this.items, 0, zArr, 0, i4);
        return zArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("\u0cd9");
        }
        boolean[] zArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(zArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("\u0cda"));
            stringBuilder.append(zArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        boolean[] zArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append(zArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append(zArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
