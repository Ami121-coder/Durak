package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ByteArray {
    public byte[] items;
    public boolean ordered;
    public int size;

    public ByteArray() {
        this(true, 16);
    }

    public ByteArray(int i4) {
        this(true, i4);
    }

    public ByteArray(ByteArray byteArray) {
        this.ordered = byteArray.ordered;
        int i4 = byteArray.size;
        this.size = i4;
        byte[] bArr = new byte[i4];
        this.items = bArr;
        System.arraycopy(byteArray.items, 0, bArr, 0, i4);
    }

    public ByteArray(boolean z4, int i4) {
        this.ordered = z4;
        this.items = new byte[i4];
    }

    public ByteArray(boolean z4, byte[] bArr, int i4, int i5) {
        this(z4, i5);
        this.size = i5;
        System.arraycopy(bArr, i4, this.items, 0, i5);
    }

    public ByteArray(byte[] bArr) {
        this(true, bArr, 0, bArr.length);
    }

    public static ByteArray with(byte... bArr) {
        return new ByteArray(bArr);
    }

    public void add(byte b2) {
        byte[] bArr = this.items;
        int i4 = this.size;
        if (i4 == bArr.length) {
            bArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        bArr[i5] = b2;
    }

    public void add(byte b2, byte b5) {
        byte[] bArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= bArr.length) {
            bArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        bArr[i5] = b2;
        bArr[i5 + 1] = b5;
        this.size = i5 + 2;
    }

    public void add(byte b2, byte b5, byte b6) {
        byte[] bArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= bArr.length) {
            bArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        bArr[i5] = b2;
        bArr[i5 + 1] = b5;
        bArr[i5 + 2] = b6;
        this.size = i5 + 3;
    }

    public void add(byte b2, byte b5, byte b6, byte b7) {
        byte[] bArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= bArr.length) {
            bArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        bArr[i5] = b2;
        bArr[i5 + 1] = b5;
        bArr[i5 + 2] = b6;
        bArr[i5 + 3] = b7;
        this.size = i5 + 4;
    }

    public void addAll(ByteArray byteArray) {
        addAll(byteArray.items, 0, byteArray.size);
    }

    public void addAll(ByteArray byteArray, int i4, int i5) {
        if (i4 + i5 <= byteArray.size) {
            addAll(byteArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ೞ") + i4 + Application.s("\u0cdf") + i5 + Application.s("ೠ") + byteArray.size);
    }

    public void addAll(byte... bArr) {
        addAll(bArr, 0, bArr.length);
    }

    public void addAll(byte[] bArr, int i4, int i5) {
        byte[] bArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > bArr2.length) {
            bArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(bArr, i4, bArr2, this.size, i5);
        this.size += i5;
    }

    public void clear() {
        this.size = 0;
    }

    public boolean contains(byte b2) {
        int i4 = this.size - 1;
        byte[] bArr = this.items;
        while (i4 >= 0) {
            int i5 = i4 - 1;
            if (bArr[i4] == b2) {
                return true;
            }
            i4 = i5;
        }
        return false;
    }

    public byte[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ೡ") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof ByteArray)) {
            return false;
        }
        ByteArray byteArray = (ByteArray) obj;
        if (!byteArray.ordered || (i4 = this.size) != byteArray.size) {
            return false;
        }
        byte[] bArr = this.items;
        byte[] bArr2 = byteArray.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5] != bArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public byte first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("ೢ"));
    }

    public byte get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("ೣ") + i4 + Application.s("\u0ce4") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        byte[] bArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + bArr[i6];
        }
        return i5;
    }

    public void incr(byte b2) {
        byte[] bArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[i5] = (byte) (bArr[i5] + b2);
        }
    }

    public void incr(int i4, byte b2) {
        if (i4 < this.size) {
            byte[] bArr = this.items;
            bArr[i4] = (byte) (bArr[i4] + b2);
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ೣ") + i4 + Application.s("\u0ce4") + this.size);
    }

    public int indexOf(byte b2) {
        byte[] bArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5] == b2) {
                return i5;
            }
        }
        return -1;
    }

    public void insert(int i4, byte b2) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("\u0ce5") + i4 + Application.s("೦") + this.size);
        }
        byte[] bArr = this.items;
        if (i5 == bArr.length) {
            bArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(bArr, i4, bArr, i4 + 1, this.size - i4);
        } else {
            bArr[this.size] = bArr[i4];
        }
        this.size++;
        bArr[i4] = b2;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("\u0ce5") + i4 + Application.s("೦") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        byte[] bArr = this.items;
        System.arraycopy(bArr, i4, bArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int lastIndexOf(byte b2) {
        byte[] bArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            if (bArr[i4] == b2) {
                return i4;
            }
        }
        return -1;
    }

    public void mul(byte b2) {
        byte[] bArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[i5] = (byte) (bArr[i5] * b2);
        }
    }

    public void mul(int i4, byte b2) {
        if (i4 < this.size) {
            byte[] bArr = this.items;
            bArr[i4] = (byte) (bArr[i4] * b2);
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ೣ") + i4 + Application.s("\u0ce4") + this.size);
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public byte peek() {
        return this.items[this.size - 1];
    }

    public byte pop() {
        byte[] bArr = this.items;
        int i4 = this.size - 1;
        this.size = i4;
        return bArr[i4];
    }

    public byte random() {
        int i4 = this.size;
        if (i4 == 0) {
            return (byte) 0;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(ByteArray byteArray) {
        int i4 = this.size;
        byte[] bArr = this.items;
        int i5 = byteArray.size;
        int i6 = i4;
        for (int i7 = 0; i7 < i5; i7++) {
            byte b2 = byteArray.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    break;
                }
                if (b2 == bArr[i8]) {
                    removeIndex(i8);
                    i6--;
                    break;
                }
                i8++;
            }
        }
        return i6 != i4;
    }

    public int removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("ೣ") + i4 + Application.s("\u0ce4") + this.size);
        }
        byte[] bArr = this.items;
        byte b2 = bArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(bArr, i4 + 1, bArr, i4, i6 - i4);
        } else {
            bArr[i4] = bArr[i6];
        }
        return b2;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("೨") + i5 + Application.s("\u0ce4") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("೧") + i4 + Application.s("೦") + i5);
        }
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            byte[] bArr = this.items;
            int i9 = i7 + i4;
            System.arraycopy(bArr, i9, bArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            byte[] bArr2 = this.items;
            System.arraycopy(bArr2, max, bArr2, i4, i6 - max);
        }
        this.size = i8;
    }

    public boolean removeValue(byte b2) {
        byte[] bArr = this.items;
        int i4 = this.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5] == b2) {
                removeIndex(i5);
                return true;
            }
        }
        return false;
    }

    protected byte[] resize(int i4) {
        byte[] bArr = new byte[i4];
        System.arraycopy(this.items, 0, bArr, 0, Math.min(this.size, i4));
        this.items = bArr;
        return bArr;
    }

    public void reverse() {
        byte[] bArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            byte b2 = bArr[i7];
            bArr[i7] = bArr[i8];
            bArr[i8] = b2;
        }
    }

    public void set(int i4, byte b2) {
        if (i4 < this.size) {
            this.items[i4] = b2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ೣ") + i4 + Application.s("\u0ce4") + this.size);
    }

    public byte[] setSize(int i4) {
        if (i4 >= 0) {
            if (i4 > this.items.length) {
                resize(Math.max(8, i4));
            }
            this.size = i4;
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("೩") + i4);
    }

    public byte[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        byte[] bArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            byte b2 = bArr[i4];
            bArr[i4] = bArr[random];
            bArr[random] = b2;
        }
    }

    public void sort() {
        Arrays.sort(this.items, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("\u0ce4");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("೫") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            byte[] bArr = this.items;
            byte b2 = bArr[i4];
            bArr[i4] = bArr[i5];
            bArr[i5] = b2;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("೪") + i5 + s4 + this.size);
    }

    public byte[] toArray() {
        int i4 = this.size;
        byte[] bArr = new byte[i4];
        System.arraycopy(this.items, 0, bArr, 0, i4);
        return bArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("೬");
        }
        byte[] bArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append((int) bArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("೭"));
            stringBuilder.append((int) bArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        byte[] bArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append((int) bArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append((int) bArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size > i4) {
            this.size = i4;
        }
    }
}
