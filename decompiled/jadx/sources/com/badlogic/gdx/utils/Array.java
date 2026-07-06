package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Predicate;
import com.badlogic.gdx.utils.reflect.ArrayReflection;
import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class Array<T> implements Iterable<T> {
    public T[] items;
    private transient ArrayIterable<T> iterable;
    public boolean ordered;
    private transient Predicate.PredicateIterable<T> predicateIterable;
    public int size;

    /* loaded from: classes.dex */
    public static class ArrayIterable<T> implements Iterable<T> {
        private final boolean allowRemove;
        private final Array<T> array;
        private transient ArrayIterator<T> iterator1;
        private transient ArrayIterator<T> iterator2;

        public ArrayIterable(Array<T> array) {
            this(array, true);
        }

        public ArrayIterable(Array<T> array, boolean z4) {
            this.array = array;
            this.allowRemove = z4;
        }

        @Override // java.lang.Iterable
        public ArrayIterator<T> iterator() {
            if (Collections.allocateIterators) {
                return new ArrayIterator<>(this.array, this.allowRemove);
            }
            if (this.iterator1 == null) {
                this.iterator1 = new ArrayIterator<>(this.array, this.allowRemove);
                this.iterator2 = new ArrayIterator<>(this.array, this.allowRemove);
            }
            ArrayIterator<T> arrayIterator = this.iterator1;
            if (!arrayIterator.valid) {
                arrayIterator.index = 0;
                arrayIterator.valid = true;
                this.iterator2.valid = false;
                return arrayIterator;
            }
            ArrayIterator<T> arrayIterator2 = this.iterator2;
            arrayIterator2.index = 0;
            arrayIterator2.valid = true;
            arrayIterator.valid = false;
            return arrayIterator2;
        }
    }

    /* loaded from: classes.dex */
    public static class ArrayIterator<T> implements Iterator<T>, Iterable<T> {
        private final boolean allowRemove;
        private final Array<T> array;
        int index;
        boolean valid;

        public ArrayIterator(Array<T> array) {
            this(array, true);
        }

        public ArrayIterator(Array<T> array, boolean z4) {
            this.valid = true;
            this.array = array;
            this.allowRemove = z4;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.index < this.array.size;
            }
            throw new GdxRuntimeException(Application.s("ದ"));
        }

        @Override // java.lang.Iterable
        public ArrayIterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i4 = this.index;
            Array<T> array = this.array;
            if (i4 >= array.size) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ದ"));
            }
            T[] tArr = array.items;
            this.index = i4 + 1;
            return tArr[i4];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.allowRemove) {
                throw new GdxRuntimeException(Application.s("ಧ"));
            }
            int i4 = this.index - 1;
            this.index = i4;
            this.array.removeIndex(i4);
        }

        public void reset() {
            this.index = 0;
        }
    }

    public Array() {
        this(true, 16);
    }

    public Array(int i4) {
        this(true, i4);
    }

    public Array(Array<? extends T> array) {
        this(array.ordered, array.size, array.items.getClass().getComponentType());
        int i4 = array.size;
        this.size = i4;
        System.arraycopy(array.items, 0, this.items, 0, i4);
    }

    public Array(Class cls) {
        this(true, 16, cls);
    }

    public Array(boolean z4, int i4) {
        this.ordered = z4;
        this.items = (T[]) new Object[i4];
    }

    public Array(boolean z4, int i4, Class cls) {
        this.ordered = z4;
        this.items = (T[]) ((Object[]) ArrayReflection.newInstance(cls, i4));
    }

    public Array(boolean z4, T[] tArr, int i4, int i5) {
        this(z4, i5, tArr.getClass().getComponentType());
        this.size = i5;
        System.arraycopy(tArr, i4, this.items, 0, i5);
    }

    public Array(T[] tArr) {
        this(true, tArr, 0, tArr.length);
    }

    public static <T> Array<T> of(Class<T> cls) {
        return new Array<>(cls);
    }

    public static <T> Array<T> of(boolean z4, int i4, Class<T> cls) {
        return new Array<>(z4, i4, cls);
    }

    public static <T> Array<T> with(T... tArr) {
        return new Array<>(tArr);
    }

    public void add(T t4) {
        T[] tArr = this.items;
        int i4 = this.size;
        if (i4 == tArr.length) {
            tArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        this.size = i5 + 1;
        tArr[i5] = t4;
    }

    public void add(T t4, T t5) {
        T[] tArr = this.items;
        int i4 = this.size;
        if (i4 + 1 >= tArr.length) {
            tArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        tArr[i5] = t4;
        tArr[i5 + 1] = t5;
        this.size = i5 + 2;
    }

    public void add(T t4, T t5, T t7) {
        T[] tArr = this.items;
        int i4 = this.size;
        if (i4 + 2 >= tArr.length) {
            tArr = resize(Math.max(8, (int) (i4 * 1.75f)));
        }
        int i5 = this.size;
        tArr[i5] = t4;
        tArr[i5 + 1] = t5;
        tArr[i5 + 2] = t7;
        this.size = i5 + 3;
    }

    public void add(T t4, T t5, T t7, T t8) {
        T[] tArr = this.items;
        int i4 = this.size;
        if (i4 + 3 >= tArr.length) {
            tArr = resize(Math.max(8, (int) (i4 * 1.8f)));
        }
        int i5 = this.size;
        tArr[i5] = t4;
        tArr[i5 + 1] = t5;
        tArr[i5 + 2] = t7;
        tArr[i5 + 3] = t8;
        this.size = i5 + 4;
    }

    public void addAll(Array<? extends T> array) {
        addAll(array.items, 0, array.size);
    }

    public void addAll(Array<? extends T> array, int i4, int i5) {
        if (i4 + i5 <= array.size) {
            addAll(array.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ನ") + i4 + Application.s("\u0ca9") + i5 + Application.s("ಪ") + array.size);
    }

    public void addAll(T... tArr) {
        addAll(tArr, 0, tArr.length);
    }

    public void addAll(T[] tArr, int i4, int i5) {
        T[] tArr2 = this.items;
        int i6 = this.size + i5;
        if (i6 > tArr2.length) {
            tArr2 = resize(Math.max(Math.max(8, i6), (int) (this.size * 1.75f)));
        }
        System.arraycopy(tArr, i4, tArr2, this.size, i5);
        this.size = i6;
    }

    public void clear() {
        Arrays.fill(this.items, 0, this.size, (Object) null);
        this.size = 0;
    }

    public boolean contains(@Null T t4, boolean z4) {
        T[] tArr = this.items;
        int i4 = this.size - 1;
        if (z4 || t4 == null) {
            while (i4 >= 0) {
                int i5 = i4 - 1;
                if (tArr[i4] == t4) {
                    return true;
                }
                i4 = i5;
            }
            return false;
        }
        while (i4 >= 0) {
            int i6 = i4 - 1;
            if (t4.equals(tArr[i4])) {
                return true;
            }
            i4 = i6;
        }
        return false;
    }

    public boolean containsAll(Array<? extends T> array, boolean z4) {
        T[] tArr = array.items;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (!contains(tArr[i5], z4)) {
                return false;
            }
        }
        return true;
    }

    public boolean containsAny(Array<? extends T> array, boolean z4) {
        T[] tArr = array.items;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (contains(tArr[i5], z4)) {
                return true;
            }
        }
        return false;
    }

    public T[] ensureCapacity(int i4) {
        if (i4 >= 0) {
            int i5 = this.size + i4;
            if (i5 > this.items.length) {
                resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
            }
            return this.items;
        }
        throw new IllegalArgumentException(Application.s("ಫ") + i4);
    }

    public boolean equals(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof Array)) {
            return false;
        }
        Array array = (Array) obj;
        if (!array.ordered || (i4 = this.size) != array.size) {
            return false;
        }
        T[] tArr = this.items;
        T[] tArr2 = array.items;
        for (int i5 = 0; i5 < i4; i5++) {
            T t4 = tArr[i5];
            T t5 = tArr2[i5];
            if (t4 == null) {
                if (t5 != null) {
                    return false;
                }
            } else {
                if (!t4.equals(t5)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean equalsIdentity(Object obj) {
        int i4;
        if (obj == this) {
            return true;
        }
        if (!this.ordered || !(obj instanceof Array)) {
            return false;
        }
        Array array = (Array) obj;
        if (!array.ordered || (i4 = this.size) != array.size) {
            return false;
        }
        T[] tArr = this.items;
        T[] tArr2 = array.items;
        for (int i5 = 0; i5 < i4; i5++) {
            if (tArr[i5] != tArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public T first() {
        if (this.size != 0) {
            return this.items[0];
        }
        throw new IllegalStateException(Application.s("ಬ"));
    }

    public T get(int i4) {
        if (i4 < this.size) {
            return this.items[i4];
        }
        throw new IndexOutOfBoundsException(Application.s("ಭ") + i4 + Application.s("ಮ") + this.size);
    }

    public int hashCode() {
        if (!this.ordered) {
            return super.hashCode();
        }
        T[] tArr = this.items;
        int i4 = this.size;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 *= 31;
            T t4 = tArr[i6];
            if (t4 != null) {
                i5 += t4.hashCode();
            }
        }
        return i5;
    }

    public int indexOf(@Null T t4, boolean z4) {
        T[] tArr = this.items;
        int i4 = 0;
        if (z4 || t4 == null) {
            int i5 = this.size;
            while (i4 < i5) {
                if (tArr[i4] == t4) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int i6 = this.size;
        while (i4 < i6) {
            if (t4.equals(tArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public void insert(int i4, T t4) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("ಯ") + i4 + Application.s("ರ") + this.size);
        }
        T[] tArr = this.items;
        if (i5 == tArr.length) {
            tArr = resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            System.arraycopy(tArr, i4, tArr, i4 + 1, this.size - i4);
        } else {
            tArr[this.size] = tArr[i4];
        }
        this.size++;
        tArr[i4] = t4;
    }

    public void insertRange(int i4, int i5) {
        int i6 = this.size;
        if (i4 > i6) {
            throw new IndexOutOfBoundsException(Application.s("ಯ") + i4 + Application.s("ರ") + this.size);
        }
        int i7 = i6 + i5;
        if (i7 > this.items.length) {
            this.items = resize(Math.max(Math.max(8, i7), (int) (this.size * 1.75f)));
        }
        T[] tArr = this.items;
        System.arraycopy(tArr, i4, tArr, i5 + i4, this.size - i4);
        this.size = i7;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public ArrayIterator<T> iterator() {
        if (Collections.allocateIterators) {
            return new ArrayIterator<>(this, true);
        }
        if (this.iterable == null) {
            this.iterable = new ArrayIterable<>(this);
        }
        return this.iterable.iterator();
    }

    public int lastIndexOf(@Null T t4, boolean z4) {
        T[] tArr = this.items;
        if (z4 || t4 == null) {
            for (int i4 = this.size - 1; i4 >= 0; i4--) {
                if (tArr[i4] == t4) {
                    return i4;
                }
            }
            return -1;
        }
        for (int i5 = this.size - 1; i5 >= 0; i5--) {
            if (t4.equals(tArr[i5])) {
                return i5;
            }
        }
        return -1;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public T peek() {
        int i4 = this.size;
        if (i4 != 0) {
            return this.items[i4 - 1];
        }
        throw new IllegalStateException(Application.s("ಬ"));
    }

    public T pop() {
        int i4 = this.size;
        if (i4 == 0) {
            throw new IllegalStateException(Application.s("ಬ"));
        }
        int i5 = i4 - 1;
        this.size = i5;
        T[] tArr = this.items;
        T t4 = tArr[i5];
        tArr[i5] = null;
        return t4;
    }

    @Null
    public T random() {
        int i4 = this.size;
        if (i4 == 0) {
            return null;
        }
        return this.items[MathUtils.random(0, i4 - 1)];
    }

    public boolean removeAll(Array<? extends T> array, boolean z4) {
        int i4;
        int i5 = this.size;
        T[] tArr = this.items;
        if (z4) {
            int i6 = array.size;
            i4 = i5;
            for (int i7 = 0; i7 < i6; i7++) {
                T t4 = array.get(i7);
                int i8 = 0;
                while (true) {
                    if (i8 >= i4) {
                        break;
                    }
                    if (t4 == tArr[i8]) {
                        removeIndex(i8);
                        i4--;
                        break;
                    }
                    i8++;
                }
            }
        } else {
            int i9 = array.size;
            i4 = i5;
            for (int i10 = 0; i10 < i9; i10++) {
                T t5 = array.get(i10);
                int i11 = 0;
                while (true) {
                    if (i11 >= i4) {
                        break;
                    }
                    if (t5.equals(tArr[i11])) {
                        removeIndex(i11);
                        i4--;
                        break;
                    }
                    i11++;
                }
            }
        }
        return i4 != i5;
    }

    public T removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(Application.s("ಭ") + i4 + Application.s("ಮ") + this.size);
        }
        T[] tArr = this.items;
        T t4 = tArr[i4];
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            System.arraycopy(tArr, i4 + 1, tArr, i4, i6 - i4);
        } else {
            tArr[i4] = tArr[i6];
        }
        tArr[this.size] = null;
        return t4;
    }

    public void removeRange(int i4, int i5) {
        int i6 = this.size;
        if (i5 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ಲ") + i5 + Application.s("ಮ") + this.size);
        }
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(Application.s("ಱ") + i4 + Application.s("ರ") + i5);
        }
        T[] tArr = this.items;
        int i7 = (i5 - i4) + 1;
        int i8 = i6 - i7;
        if (this.ordered) {
            int i9 = i7 + i4;
            System.arraycopy(tArr, i9, tArr, i4, i6 - i9);
        } else {
            int max = Math.max(i8, i5 + 1);
            System.arraycopy(tArr, max, tArr, i4, i6 - max);
        }
        for (int i10 = i8; i10 < i6; i10++) {
            tArr[i10] = null;
        }
        this.size = i8;
    }

    public boolean removeValue(@Null T t4, boolean z4) {
        T[] tArr = this.items;
        if (z4 || t4 == null) {
            int i4 = this.size;
            for (int i5 = 0; i5 < i4; i5++) {
                if (tArr[i5] == t4) {
                    removeIndex(i5);
                    return true;
                }
            }
        } else {
            int i6 = this.size;
            for (int i7 = 0; i7 < i6; i7++) {
                if (t4.equals(tArr[i7])) {
                    removeIndex(i7);
                    return true;
                }
            }
        }
        return false;
    }

    public int replaceAll(@Null T t4, boolean z4, @Null T t5) {
        int i4;
        T[] tArr = this.items;
        int i5 = 0;
        if (z4 || t4 == null) {
            int i6 = this.size;
            i4 = 0;
            while (i5 < i6) {
                if (tArr[i5] == t4) {
                    tArr[i5] = t5;
                    i4++;
                }
                i5++;
            }
        } else {
            int i7 = this.size;
            i4 = 0;
            while (i5 < i7) {
                if (t4.equals(tArr[i5])) {
                    tArr[i5] = t5;
                    i4++;
                }
                i5++;
            }
        }
        return i4;
    }

    public boolean replaceFirst(@Null T t4, boolean z4, T t5) {
        T[] tArr = this.items;
        if (z4 || t4 == null) {
            int i4 = this.size;
            for (int i5 = 0; i5 < i4; i5++) {
                if (tArr[i5] == t4) {
                    tArr[i5] = t5;
                    return true;
                }
            }
        } else {
            int i6 = this.size;
            for (int i7 = 0; i7 < i6; i7++) {
                if (t4.equals(tArr[i7])) {
                    tArr[i7] = t5;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T[] resize(int i4) {
        T[] tArr = this.items;
        T[] tArr2 = (T[]) ((Object[]) ArrayReflection.newInstance(tArr.getClass().getComponentType(), i4));
        System.arraycopy(tArr, 0, tArr2, 0, Math.min(this.size, tArr2.length));
        this.items = tArr2;
        return tArr2;
    }

    public void reverse() {
        T[] tArr = this.items;
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            T t4 = tArr[i7];
            tArr[i7] = tArr[i8];
            tArr[i8] = t4;
        }
    }

    public Iterable<T> select(Predicate<T> predicate) {
        if (Collections.allocateIterators) {
            return new Predicate.PredicateIterable(this, predicate);
        }
        Predicate.PredicateIterable<T> predicateIterable = this.predicateIterable;
        if (predicateIterable == null) {
            this.predicateIterable = new Predicate.PredicateIterable<>(this, predicate);
        } else {
            predicateIterable.set(this, predicate);
        }
        return this.predicateIterable;
    }

    public T selectRanked(Comparator<T> comparator, int i4) {
        if (i4 >= 1) {
            return (T) Select.instance().select(this.items, comparator, i4, this.size);
        }
        throw new GdxRuntimeException(Application.s("ಳ"));
    }

    public int selectRankedIndex(Comparator<T> comparator, int i4) {
        if (i4 >= 1) {
            return Select.instance().selectIndex(this.items, comparator, i4, this.size);
        }
        throw new GdxRuntimeException(Application.s("ಳ"));
    }

    public void set(int i4, T t4) {
        if (i4 < this.size) {
            this.items[i4] = t4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("ಭ") + i4 + Application.s("ಮ") + this.size);
    }

    public T[] setSize(int i4) {
        truncate(i4);
        if (i4 > this.items.length) {
            resize(Math.max(8, i4));
        }
        this.size = i4;
        return this.items;
    }

    public T[] shrink() {
        int length = this.items.length;
        int i4 = this.size;
        if (length != i4) {
            resize(i4);
        }
        return this.items;
    }

    public void shuffle() {
        T[] tArr = this.items;
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            T t4 = tArr[i4];
            tArr[i4] = tArr[random];
            tArr[random] = t4;
        }
    }

    public void sort() {
        Sort.instance().sort(this.items, 0, this.size);
    }

    public void sort(Comparator<? super T> comparator) {
        Sort.instance().sort(this.items, comparator, 0, this.size);
    }

    public void swap(int i4, int i5) {
        int i6 = this.size;
        String s4 = Application.s("ಮ");
        if (i4 >= i6) {
            throw new IndexOutOfBoundsException(Application.s("ವ") + i4 + s4 + this.size);
        }
        if (i5 < i6) {
            T[] tArr = this.items;
            T t4 = tArr[i4];
            tArr[i4] = tArr[i5];
            tArr[i5] = t4;
            return;
        }
        throw new IndexOutOfBoundsException(Application.s("\u0cb4") + i5 + s4 + this.size);
    }

    public T[] toArray() {
        return (T[]) toArray(this.items.getClass().getComponentType());
    }

    public <V> V[] toArray(Class<V> cls) {
        V[] vArr = (V[]) ((Object[]) ArrayReflection.newInstance(cls, this.size));
        System.arraycopy(this.items, 0, vArr, 0, this.size);
        return vArr;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("ಶ");
        }
        T[] tArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('[');
        stringBuilder.append(tArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("ಷ"));
            stringBuilder.append(tArr[i4]);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        T[] tArr = this.items;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append(tArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(str);
            stringBuilder.append(tArr[i4]);
        }
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("ಸ") + i4);
        }
        if (this.size <= i4) {
            return;
        }
        for (int i5 = i4; i5 < this.size; i5++) {
            this.items[i5] = null;
        }
        this.size = i4;
    }
}
