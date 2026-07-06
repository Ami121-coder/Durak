package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CharArray {
    public char[] items;
    public boolean ordered;
    public int size;

    public CharArray() {
        this(true, 16);
    }

    public CharArray(int i4) {
        this(true, i4);
    }

    public CharArray(CharArray charArray) {
        this.ordered = charArray.ordered;
        int i4 = charArray.size;
        this.size = i4;
        char[] cArr = new char[i4];
        this.items = cArr;
        System.arraycopy(charArray.items, 0, cArr, 0, i4);
    }

    public CharArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new char[i4];
    }

    public CharArray(boolean z4, char[] cArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(cArr, i4, this.items, 0, i5);
    }

    public CharArray(char[] cArr) {
        this(true, cArr, 0, cArr.length);
    }

    public static CharArray with(char... cArr) {
        return new CharArray(cArr);
    }

    public void add(char c2) {
        char[] cArr = this.items;
        int i4 = this.size;
        if (i4 == cArr.length) {
            cArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        cArr[i5] = c2;
    }

    public void add(char c2, char c4) {
        char[] cArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= cArr.length) {
            cArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        cArr[i5] = c2;
        cArr[i5 + 1] = c4;
        this.size = i5 + 2;
    }

    public void add(char c2, char c4, char c5) {
        char[] cArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= cArr.length) {
            cArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        cArr[i5] = c2;
        cArr[i5 + 1] = c4;
        cArr[i5 + 2] = c5;
        this.size = i5 + 3;
    }

    public void add(char c2, char c4, char c5, char c6) {
        char[] cArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= cArr.length) {
            cArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        cArr[i5] = c2;
        cArr[i5 + 1] = c4;
        cArr[i5 + 2] = c5;
        cArr[i5 + 3] = c6;
        this.size = i5 + 4;
    }

    public void addAll(CharArray charArray) {
        addAll(charArray.items, 0, charArray.size);
    }

    public void addAll(CharArray charArray, int i4, int i5) {
        if (i4 + i5 <= charArray.size) {
            addAll(charArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("೮") + i4 + Application.s("೯") + i5 + Application.s("\u0cf0") + charArray.size);
    }

    public void addAll(char... cArr) {
        addAll(cArr, 0, cArr.length);
    }

    public void addAll(char[] cArr, int i4, int i5) {
        char[] cArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > cArr2.length) {
            cArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(cArr, i4, cArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean contains(char c2) {
        int i4 = this.size - 1;
        char[] cArr = this.items;
        while (i4 >= 0) {
            int i5 = i4 - 1;
            if (cArr[i4] == c2) {
                return true;
            }
            i4 = i5;
        }
        return false;
    }

    public char[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ೱ") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof CharArray)) {
            return false;
        }
        CharArray charArray = (CharArray) obj;
        if (!charArray.ordered || (i4 = this.size) != charArray.size) {
            return false;
        }
        char[] cArr = this.items;
        char[] cArr2 = charArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (cArr[i5] != cArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public char first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("ೲ"));
    }

    public char get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("ೳ") + i4 + Application.s("\u0cf4") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        char[] cArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + cArr[i6];
        }
        return i5;
    }

    public void incr(char c2) {
        char[] cArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            cArr[i5] = (char) (cArr[i5] + c2);
        }
    }

    public void incr(int i4, char c2) {
        if (i4 < this.size) {
            char[] cArr = this.items;
            cArr[i4] = (char) (cArr[i4] + c2);
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ೳ") + i4 + Application.s("\u0cf4") + this.size);
    }

    public int indexOf(char c2) {
        char[] cArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (cArr[i5] == c2) {
                return i5;
            }
        }
        return -1;
    }

    public void insert(int i4, char c2) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0cf5") + i4 + Application.s("\u0cf6") + this.size);
        }
        char[] cArr = this.items;
        if (i5 == cArr.length) {
            cArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(cArr, i4, cArr, i4 + 1, this.size - i4);
        } else {
            cArr[this.size] = cArr[i4];
        }
        this.size++;
        cArr[i4] = c2;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0cf5") + i4 + Application.s("\u0cf6") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        char[] cArr = this.items;
        System.arraycopy(cArr, i4, cArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(char c2) {
        char[] cArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            if (cArr[i4] == c2) {
                return i4;
            }
        }
        return -1;
    }

    public void mul(char c2) {
        char[] cArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            cArr[i5] = (char) (cArr[i5] * c2);
        }
    }

    public void mul(int i4, char c2) {
        if (i4 < this.size) {
            char[] cArr = this.items;
            cArr[i4] = (char) (cArr[i4] * c2);
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ೳ") + i4 + Application.s("\u0cf4") + this.size);
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public char peek() {
        return this.items[this.size - 1];
    }

    public char pop() {
        char[] cArr = this.items;
        int i4 = this.size - 1;
        this.size = i4;
        return cArr[i4];
    }

    public char random() {
        int i4 = this.size;
        if (i4 == 0) {
            return (char) 0;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(CharArray charArray) {
        int i4 = this.size;
        char[] cArr = this.items;
        int i5 = charArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            char c2 = charArray.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    break;
                }
                if (c2 == cArr[i8]) {
                    removeIndex(i8);
                    i6--;
                    break;
                }
                i8++;
            }
        }
        return i6 != i4;
    }

    public char removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("ೳ") + i4 + Application.s("\u0cf4") + this.size);
        }
        char[] cArr = this.items;
        char c2 = cArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(cArr, i4 + 1, cArr, i4, i6 - i4);
        } else {
            cArr[i4] = cArr[i6];
        }
        return c2;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0cf8") + i5 + Application.s("\u0cf4") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0cf7") + i4 + Application.s("\u0cf6") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            char[] cArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(cArr, i9, cArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            char[] cArr2 = this.items;
            System.arraycopy(cArr2, max, cArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    public boolean removeValue(char c2) {
        char[] cArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (cArr[i5] == c2) {
                removeIndex(i5);
                return true;
            }
        }
        return false;
    }

    protected char[] resize(int i4) {
        char[] cArr = new char[i4];
        System.arraycopy(this.items, 0, cArr, 0, Math.min(this.size, i4));
        this.items = cArr;
        return cArr;
    }

    public void reverse() {
        char[] cArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            char c2 = cArr[i7];
            cArr[i7] = cArr[i8];
            cArr[i8] = c2;
        }
    }

    public void set(int i4, char c2) {
        if (i4 < this.size) {
            this.items[i4] = c2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ೳ") + i4 + Application.s("\u0cf4") + this.size);
    }

    public char[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("\u0cf9") + i4);
    }

    public char[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        char[] cArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            char c2 = cArr[i4];
            cArr[i4] = cArr[random];
            cArr[random] = c2;
        }
    }

    public void sort() {
        Arrays.sort(this.items, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("\u0cf4");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0cfb") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            char[] cArr = this.items;
            char c2 = cArr[i4];
            cArr[i4] = cArr[i5];
            cArr[i5] = c2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0cfa") + i5 + s4 + this.size);
    }

    public char[] toArray() {
        int i4 = this.size;
        char[] cArr = new char[i4];
        System.arraycopy(this.items, 0, cArr, 0, i4);
        return cArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("\u0cfc");
        }
        char[] cArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(cArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("\u0cfd"));
            stringBuilder.append(cArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        char[] cArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append(cArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append(cArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
