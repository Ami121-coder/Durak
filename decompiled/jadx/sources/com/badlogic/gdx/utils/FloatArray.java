package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class FloatArray {
    public float[] items;
    public boolean ordered;
    public int size;

    public FloatArray() {
        this(true, 16);
    }

    public FloatArray(int i4) {
        this(true, i4);
    }

    public FloatArray(FloatArray floatArray) {
        this.ordered = floatArray.ordered;
        int i4 = floatArray.size;
        this.size = i4;
        float[] fArr = new float[i4];
        this.items = fArr;
        System.arraycopy(floatArray.items, 0, fArr, 0, i4);
    }

    public FloatArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new float[i4];
    }

    public FloatArray(boolean z4, float[] fArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(fArr, i4, this.items, 0, i5);
    }

    public FloatArray(float[] fArr) {
        this(true, fArr, 0, fArr.length);
    }

    public static FloatArray with(float... fArr) {
        return new FloatArray(fArr);
    }

    public void add(float f4) {
        float[] fArr = this.items;
        int i4 = this.size;
        if (i4 == fArr.length) {
            fArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        fArr[i5] = f4;
    }

    public void add(float f4, float f5) {
        float[] fArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= fArr.length) {
            fArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        fArr[i5] = f4;
        fArr[i5 + 1] = f5;
        this.size = i5 + 2;
    }

    public void add(float f4, float f5, float f6) {
        float[] fArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= fArr.length) {
            fArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        fArr[i5] = f4;
        fArr[i5 + 1] = f5;
        fArr[i5 + 2] = f6;
        this.size = i5 + 3;
    }

    public void add(float f4, float f5, float f6, float f7) {
        float[] fArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= fArr.length) {
            fArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        fArr[i5] = f4;
        fArr[i5 + 1] = f5;
        fArr[i5 + 2] = f6;
        fArr[i5 + 3] = f7;
        this.size = i5 + 4;
    }

    public void addAll(FloatArray floatArray) {
        addAll(floatArray.items, 0, floatArray.size);
    }

    public void addAll(FloatArray floatArray, int i4, int i5) {
        if (i4 + i5 <= floatArray.size) {
            addAll(floatArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ഄ") + i4 + Application.s("അ") + i5 + Application.s("ആ") + floatArray.size);
    }

    public void addAll(float... fArr) {
        addAll(fArr, 0, fArr.length);
    }

    public void addAll(float[] fArr, int i4, int i5) {
        float[] fArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > fArr2.length) {
            fArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(fArr, i4, fArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean contains(float f4) {
        int i4 = this.size - 1;
        float[] fArr = this.items;
        while (i4 >= 0) {
            int i5 = i4 - 1;
            if (fArr[i4] == f4) {
                return true;
            }
            i4 = i5;
        }
        return false;
    }

    public float[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ഇ") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof FloatArray)) {
            return false;
        }
        FloatArray floatArray = (FloatArray) obj;
        if (!floatArray.ordered || (i4 = this.size) != floatArray.size) {
            return false;
        }
        float[] fArr = this.items;
        float[] fArr2 = floatArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (fArr[i5] != fArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj, float f4) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatArray)) {
            return false;
        }
        FloatArray floatArray = (FloatArray) obj;
        int i4 = this.size;
        if (i4 != floatArray.size || !this.ordered || !floatArray.ordered) {
            return false;
        }
        float[] fArr = this.items;
        float[] fArr2 = floatArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (Math.abs(fArr[i5] - fArr2[i5]) > f4) {
                return false;
            }
        }
        return true;
    }

    public float first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("ഈ"));
    }

    public float get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("ഉ") + i4 + Application.s("ഊ") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        float[] fArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + NumberUtils.floatToRawIntBits(fArr[i6]);
        }
        return i5;
    }

    public void incr(float f4) {
        float[] fArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = fArr[i5] + f4;
        }
    }

    public void incr(int i4, float f4) {
        if (i4 < this.size) {
            float[] fArr = this.items;
            fArr[i4] = fArr[i4] + f4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ഉ") + i4 + Application.s("ഊ") + this.size);
    }

    public int indexOf(float f4) {
        float[] fArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (fArr[i5] == f4) {
                return i5;
            }
        }
        return -1;
    }

    public void insert(int i4, float f4) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("ഋ") + i4 + Application.s("ഌ") + this.size);
        }
        float[] fArr = this.items;
        if (i5 == fArr.length) {
            fArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(fArr, i4, fArr, i4 + 1, this.size - i4);
        } else {
            fArr[this.size] = fArr[i4];
        }
        this.size++;
        fArr[i4] = f4;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("ഋ") + i4 + Application.s("ഌ") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        float[] fArr = this.items;
        System.arraycopy(fArr, i4, fArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(float f4) {
        float[] fArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            if (fArr[i4] == f4) {
                return i4;
            }
        }
        return -1;
    }

    public void mul(float f4) {
        float[] fArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = fArr[i5] * f4;
        }
    }

    public void mul(int i4, float f4) {
        if (i4 < this.size) {
            float[] fArr = this.items;
            fArr[i4] = fArr[i4] * f4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ഉ") + i4 + Application.s("ഊ") + this.size);
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public float peek() {
        return this.items[this.size - 1];
    }

    public float pop() {
        float[] fArr = this.items;
        int i4 = this.size - 1;
        this.size = i4;
        return fArr[i4];
    }

    public float random() {
        int i4 = this.size;
        if (i4 == 0) {
            return 0.0f;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(FloatArray floatArray) {
        int i4 = this.size;
        float[] fArr = this.items;
        int i5 = floatArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            float f4 = floatArray.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    break;
                }
                if (f4 == fArr[i8]) {
                    removeIndex(i8);
                    i6--;
                    break;
                }
                i8++;
            }
        }
        return i6 != i4;
    }

    public float removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("ഉ") + i4 + Application.s("ഊ") + this.size);
        }
        float[] fArr = this.items;
        float f4 = fArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(fArr, i4 + 1, fArr, i4, i6 - i4);
        } else {
            fArr[i4] = fArr[i6];
        }
        return f4;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("എ") + i5 + Application.s("ഊ") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0d0d") + i4 + Application.s("ഌ") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            float[] fArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(fArr, i9, fArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            float[] fArr2 = this.items;
            System.arraycopy(fArr2, max, fArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    public boolean removeValue(float f4) {
        float[] fArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (fArr[i5] == f4) {
                removeIndex(i5);
                return true;
            }
        }
        return false;
    }

    protected float[] resize(int i4) {
        float[] fArr = new float[i4];
        System.arraycopy(this.items, 0, fArr, 0, Math.min(this.size, i4));
        this.items = fArr;
        return fArr;
    }

    public void reverse() {
        float[] fArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            float f4 = fArr[i7];
            fArr[i7] = fArr[i8];
            fArr[i8] = f4;
        }
    }

    public void set(int i4, float f4) {
        if (i4 < this.size) {
            this.items[i4] = f4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ഉ") + i4 + Application.s("ഊ") + this.size);
    }

    public float[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ഏ") + i4);
    }

    public float[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        float[] fArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            float f4 = fArr[i4];
            fArr[i4] = fArr[random];
            fArr[random] = f4;
        }
    }

    public void sort() {
        Arrays.sort(this.items, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("ഊ");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0d11") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            float[] fArr = this.items;
            float f4 = fArr[i4];
            fArr[i4] = fArr[i5];
            fArr[i5] = f4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ഐ") + i5 + s4 + this.size);
    }

    public float[] toArray() {
        int i4 = this.size;
        float[] fArr = new float[i4];
        System.arraycopy(this.items, 0, fArr, 0, i4);
        return fArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("ഒ");
        }
        float[] fArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(fArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("ഓ"));
            stringBuilder.append(fArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        float[] fArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append(fArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append(fArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
