package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.reflect.ArrayReflection;
import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class ArrayMap<K, V> implements Iterable<ObjectMap.Entry<K, V>> {
    private transient Entries entries1;
    private transient Entries entries2;
    public K[] keys;
    private transient Keys keys1;
    private transient Keys keys2;
    public boolean ordered;
    public int size;
    public V[] values;
    private transient Values values1;
    private transient Values values2;

    /* loaded from: classes.dex */
    public static class Entries<K, V> implements Iterable<ObjectMap.Entry<K, V>>, Iterator<ObjectMap.Entry<K, V>> {
        int index;
        private final ArrayMap<K, V> map;
        ObjectMap.Entry<K, V> entry = new ObjectMap.Entry<>();
        boolean valid = true;

        public Entries(ArrayMap<K, V> arrayMap) {
            this.map = arrayMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.index < this.map.size;
            }
            throw new GdxRuntimeException(Application.s("ಹ"));
        }

        @Override // java.lang.Iterable
        public Iterator<ObjectMap.Entry<K, V>> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public ObjectMap.Entry<K, V> next() {
            int i4 = this.index;
            ArrayMap<K, V> arrayMap = this.map;
            if (i4 >= arrayMap.size) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ಹ"));
            }
            ObjectMap.Entry<K, V> entry = this.entry;
            entry.key = arrayMap.keys[i4];
            V[] vArr = arrayMap.values;
            this.index = i4 + 1;
            entry.value = vArr[i4];
            return entry;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i4 = this.index - 1;
            this.index = i4;
            this.map.removeIndex(i4);
        }

        public void reset() {
            this.index = 0;
        }
    }

    /* loaded from: classes.dex */
    public static class Keys<K> implements Iterable<K>, Iterator<K> {
        int index;
        private final ArrayMap<K, Object> map;
        boolean valid = true;

        public Keys(ArrayMap<K, Object> arrayMap) {
            this.map = arrayMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.index < this.map.size;
            }
            throw new GdxRuntimeException(Application.s("\u0cba"));
        }

        @Override // java.lang.Iterable
        public Iterator<K> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public K next() {
            int i4 = this.index;
            ArrayMap<K, Object> arrayMap = this.map;
            if (i4 >= arrayMap.size) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("\u0cba"));
            }
            K[] kArr = arrayMap.keys;
            this.index = i4 + 1;
            return kArr[i4];
        }

        @Override // java.util.Iterator
        public void remove() {
            int i4 = this.index - 1;
            this.index = i4;
            this.map.removeIndex(i4);
        }

        public void reset() {
            this.index = 0;
        }

        public Array<K> toArray() {
            ArrayMap<K, Object> arrayMap = this.map;
            K[] kArr = arrayMap.keys;
            int i4 = this.index;
            return new Array<>(true, kArr, i4, arrayMap.size - i4);
        }

        public Array<K> toArray(Array array) {
            ArrayMap<K, Object> arrayMap = this.map;
            K[] kArr = arrayMap.keys;
            int i4 = this.index;
            array.addAll(kArr, i4, arrayMap.size - i4);
            return array;
        }
    }

    /* loaded from: classes.dex */
    public static class Values<V> implements Iterable<V>, Iterator<V> {
        int index;
        private final ArrayMap<Object, V> map;
        boolean valid = true;

        public Values(ArrayMap<Object, V> arrayMap) {
            this.map = arrayMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.index < this.map.size;
            }
            throw new GdxRuntimeException(Application.s("\u0cbb"));
        }

        @Override // java.lang.Iterable
        public Iterator<V> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public V next() {
            int i4 = this.index;
            ArrayMap<Object, V> arrayMap = this.map;
            if (i4 >= arrayMap.size) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("\u0cbb"));
            }
            V[] vArr = arrayMap.values;
            this.index = i4 + 1;
            return vArr[i4];
        }

        @Override // java.util.Iterator
        public void remove() {
            int i4 = this.index - 1;
            this.index = i4;
            this.map.removeIndex(i4);
        }

        public void reset() {
            this.index = 0;
        }

        public Array<V> toArray() {
            ArrayMap<Object, V> arrayMap = this.map;
            V[] vArr = arrayMap.values;
            int i4 = this.index;
            return new Array<>(true, vArr, i4, arrayMap.size - i4);
        }

        public Array<V> toArray(Array array) {
            ArrayMap<Object, V> arrayMap = this.map;
            V[] vArr = arrayMap.values;
            int i4 = this.index;
            array.addAll(vArr, i4, arrayMap.size - i4);
            return array;
        }
    }

    public ArrayMap() {
        this(true, 16);
    }

    public ArrayMap(int i4) {
        this(true, i4);
    }

    public ArrayMap(ArrayMap arrayMap) {
        this(arrayMap.ordered, arrayMap.size, arrayMap.keys.getClass().getComponentType(), arrayMap.values.getClass().getComponentType());
        int i4 = arrayMap.size;
        this.size = i4;
        System.arraycopy(arrayMap.keys, 0, this.keys, 0, i4);
        System.arraycopy(arrayMap.values, 0, this.values, 0, this.size);
    }

    public ArrayMap(Class cls, Class cls2) {
        this(false, 16, cls, cls2);
    }

    public ArrayMap(boolean z4, int i4) {
        this.ordered = z4;
        this.keys = (K[]) new Object[i4];
        this.values = (V[]) new Object[i4];
    }

    public ArrayMap(boolean z4, int i4, Class cls, Class cls2) {
        this.ordered = z4;
        this.keys = (K[]) ((Object[]) ArrayReflection.newInstance(cls, i4));
        this.values = (V[]) ((Object[]) ArrayReflection.newInstance(cls2, i4));
    }

    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        this.size = 0;
    }

    public void clear(int i4) {
        if (this.keys.length <= i4) {
            clear();
        } else {
            this.size = 0;
            resize(i4);
        }
    }

    public boolean containsKey(K k4) {
        K[] kArr = this.keys;
        int i4 = this.size - 1;
        if (k4 == null) {
            while (i4 >= 0) {
                int i5 = i4 - 1;
                if (kArr[i4] == k4) {
                    return true;
                }
                i4 = i5;
            }
            return false;
        }
        while (i4 >= 0) {
            int i6 = i4 - 1;
            if (k4.equals(kArr[i4])) {
                return true;
            }
            i4 = i6;
        }
        return false;
    }

    public boolean containsValue(V v4, boolean z4) {
        V[] vArr = this.values;
        int i4 = this.size - 1;
        if (z4 || v4 == null) {
            while (i4 >= 0) {
                int i5 = i4 - 1;
                if (vArr[i4] == v4) {
                    return true;
                }
                i4 = i5;
            }
            return false;
        }
        while (i4 >= 0) {
            int i6 = i4 - 1;
            if (v4.equals(vArr[i4])) {
                return true;
            }
            i4 = i6;
        }
        return false;
    }

    public void ensureCapacity(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("಼") + i4);
        }
        int i5 = this.size + i4;
        if (i5 > this.keys.length) {
            resize(Math.max(Math.max(8, i5), (int) (this.size * 1.75f)));
        }
    }

    public Entries<K, V> entries() {
        if (Collections.allocateIterators) {
            return new Entries<>(this);
        }
        if (this.entries1 == null) {
            this.entries1 = new Entries(this);
            this.entries2 = new Entries(this);
        }
        Entries<K, V> entries = this.entries1;
        if (!entries.valid) {
            entries.index = 0;
            entries.valid = true;
            this.entries2.valid = false;
            return entries;
        }
        Entries<K, V> entries2 = this.entries2;
        entries2.index = 0;
        entries2.valid = true;
        entries.valid = false;
        return entries2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ArrayMap)) {
            return false;
        }
        ArrayMap arrayMap = (ArrayMap) obj;
        int i4 = arrayMap.size;
        int i5 = this.size;
        if (i4 != i5) {
            return false;
        }
        K[] kArr = this.keys;
        V[] vArr = this.values;
        for (int i6 = 0; i6 < i5; i6++) {
            K k4 = kArr[i6];
            V v4 = vArr[i6];
            if (v4 == null) {
                if (arrayMap.get(k4, ObjectMap.dummy) != null) {
                    return false;
                }
            } else if (!v4.equals(arrayMap.get(k4))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equalsIdentity(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ArrayMap)) {
            return false;
        }
        ArrayMap arrayMap = (ArrayMap) obj;
        int i4 = arrayMap.size;
        int i5 = this.size;
        if (i4 != i5) {
            return false;
        }
        K[] kArr = this.keys;
        V[] vArr = this.values;
        for (int i6 = 0; i6 < i5; i6++) {
            if (vArr[i6] != arrayMap.get(kArr[i6], ObjectMap.dummy)) {
                return false;
            }
        }
        return true;
    }

    public K firstKey() {
        if (this.size != 0) {
            return this.keys[0];
        }
        throw new IllegalStateException(Application.s("ಽ"));
    }

    public V firstValue() {
        if (this.size != 0) {
            return this.values[0];
        }
        throw new IllegalStateException(Application.s("ಽ"));
    }

    @Null
    public V get(K k4) {
        return get(k4, null);
    }

    @Null
    public V get(K k4, @Null V v4) {
        K[] kArr = this.keys;
        int i4 = this.size - 1;
        if (k4 == null) {
            while (i4 >= 0) {
                if (kArr[i4] == k4) {
                    return this.values[i4];
                }
                i4--;
            }
        } else {
            while (i4 >= 0) {
                if (k4.equals(kArr[i4])) {
                    return this.values[i4];
                }
                i4--;
            }
        }
        return v4;
    }

    @Null
    public K getKey(V v4, boolean z4) {
        V[] vArr = this.values;
        int i4 = this.size - 1;
        if (z4 || v4 == null) {
            while (i4 >= 0) {
                if (vArr[i4] == v4) {
                    return this.keys[i4];
                }
                i4--;
            }
            return null;
        }
        while (i4 >= 0) {
            if (v4.equals(vArr[i4])) {
                return this.keys[i4];
            }
            i4--;
        }
        return null;
    }

    public K getKeyAt(int i4) {
        if (i4 < this.size) {
            return this.keys[i4];
        }
        throw new IndexOutOfBoundsException(String.valueOf(i4));
    }

    public V getValueAt(int i4) {
        if (i4 < this.size) {
            return this.values[i4];
        }
        throw new IndexOutOfBoundsException(String.valueOf(i4));
    }

    public int hashCode() {
        K[] kArr = this.keys;
        V[] vArr = this.values;
        int i4 = this.size;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            K k4 = kArr[i6];
            V v4 = vArr[i6];
            if (k4 != null) {
                i5 += k4.hashCode() * 31;
            }
            if (v4 != null) {
                i5 += v4.hashCode();
            }
        }
        return i5;
    }

    public int indexOfKey(K k4) {
        K[] kArr = this.keys;
        int i4 = 0;
        if (k4 == null) {
            int i5 = this.size;
            while (i4 < i5) {
                if (kArr[i4] == k4) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int i6 = this.size;
        while (i4 < i6) {
            if (k4.equals(kArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public int indexOfValue(V v4, boolean z4) {
        V[] vArr = this.values;
        int i4 = 0;
        if (z4 || v4 == null) {
            int i5 = this.size;
            while (i4 < i5) {
                if (vArr[i4] == v4) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int i6 = this.size;
        while (i4 < i6) {
            if (v4.equals(vArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public void insert(int i4, K k4, V v4) {
        int i5 = this.size;
        if (i4 > i5) {
            throw new IndexOutOfBoundsException(String.valueOf(i4));
        }
        if (i5 == this.keys.length) {
            resize(Math.max(8, (int) (i5 * 1.75f)));
        }
        if (this.ordered) {
            K[] kArr = this.keys;
            int i6 = i4 + 1;
            System.arraycopy(kArr, i4, kArr, i6, this.size - i4);
            V[] vArr = this.values;
            System.arraycopy(vArr, i4, vArr, i6, this.size - i4);
        } else {
            K[] kArr2 = this.keys;
            int i7 = this.size;
            kArr2[i7] = kArr2[i4];
            V[] vArr2 = this.values;
            vArr2[i7] = vArr2[i4];
        }
        this.size++;
        this.keys[i4] = k4;
        this.values[i4] = v4;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<ObjectMap.Entry<K, V>> iterator() {
        return entries();
    }

    public Keys<K> keys() {
        if (Collections.allocateIterators) {
            return new Keys<>(this);
        }
        if (this.keys1 == null) {
            this.keys1 = new Keys(this);
            this.keys2 = new Keys(this);
        }
        Keys<K> keys = this.keys1;
        if (!keys.valid) {
            keys.index = 0;
            keys.valid = true;
            this.keys2.valid = false;
            return keys;
        }
        Keys<K> keys2 = this.keys2;
        keys2.index = 0;
        keys2.valid = true;
        keys.valid = false;
        return keys2;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public K peekKey() {
        return this.keys[this.size - 1];
    }

    public V peekValue() {
        return this.values[this.size - 1];
    }

    public int put(K k4, V v4) {
        int indexOfKey = indexOfKey(k4);
        if (indexOfKey == -1) {
            int i4 = this.size;
            if (i4 == this.keys.length) {
                resize(Math.max(8, (int) (i4 * 1.75f)));
            }
            indexOfKey = this.size;
            this.size = indexOfKey + 1;
        }
        this.keys[indexOfKey] = k4;
        this.values[indexOfKey] = v4;
        return indexOfKey;
    }

    public int put(K k4, V v4, int i4) {
        int indexOfKey = indexOfKey(k4);
        if (indexOfKey != -1) {
            removeIndex(indexOfKey);
        } else {
            int i5 = this.size;
            if (i5 == this.keys.length) {
                resize(Math.max(8, (int) (i5 * 1.75f)));
            }
        }
        K[] kArr = this.keys;
        int i6 = i4 + 1;
        System.arraycopy(kArr, i4, kArr, i6, this.size - i4);
        V[] vArr = this.values;
        System.arraycopy(vArr, i4, vArr, i6, this.size - i4);
        this.keys[i4] = k4;
        this.values[i4] = v4;
        this.size++;
        return i4;
    }

    public void putAll(ArrayMap<? extends K, ? extends V> arrayMap) {
        putAll(arrayMap, 0, arrayMap.size);
    }

    public void putAll(ArrayMap<? extends K, ? extends V> arrayMap, int i4, int i5) {
        if (i4 + i5 <= arrayMap.size) {
            int i6 = (this.size + i5) - i4;
            if (i6 >= this.keys.length) {
                resize(Math.max(8, (int) (i6 * 1.75f)));
            }
            System.arraycopy(arrayMap.keys, i4, this.keys, this.size, i5);
            System.arraycopy(arrayMap.values, i4, this.values, this.size, i5);
            this.size += i5;
            return;
        }
        throw new IllegalArgumentException(Application.s("ಾ") + i4 + Application.s("ಿ") + i5 + Application.s("ೀ") + arrayMap.size);
    }

    public void removeIndex(int i4) {
        int i5 = this.size;
        if (i4 >= i5) {
            throw new IndexOutOfBoundsException(String.valueOf(i4));
        }
        K[] kArr = this.keys;
        int i6 = i5 - 1;
        this.size = i6;
        if (this.ordered) {
            int i7 = i4 + 1;
            System.arraycopy(kArr, i7, kArr, i4, i6 - i4);
            V[] vArr = this.values;
            System.arraycopy(vArr, i7, vArr, i4, this.size - i4);
        } else {
            kArr[i4] = kArr[i6];
            V[] vArr2 = this.values;
            vArr2[i4] = vArr2[i6];
        }
        int i8 = this.size;
        kArr[i8] = null;
        this.values[i8] = null;
    }

    @Null
    public V removeKey(K k4) {
        K[] kArr = this.keys;
        int i4 = 0;
        if (k4 == null) {
            int i5 = this.size;
            while (i4 < i5) {
                if (kArr[i4] == k4) {
                    V v4 = this.values[i4];
                    removeIndex(i4);
                    return v4;
                }
                i4++;
            }
            return null;
        }
        int i6 = this.size;
        while (i4 < i6) {
            if (k4.equals(kArr[i4])) {
                V v5 = this.values[i4];
                removeIndex(i4);
                return v5;
            }
            i4++;
        }
        return null;
    }

    public boolean removeValue(V v4, boolean z4) {
        V[] vArr = this.values;
        if (z4 || v4 == null) {
            int i4 = this.size;
            for (int i5 = 0; i5 < i4; i5++) {
                if (vArr[i5] == v4) {
                    removeIndex(i5);
                    return true;
                }
            }
        } else {
            int i6 = this.size;
            for (int i7 = 0; i7 < i6; i7++) {
                if (v4.equals(vArr[i7])) {
                    removeIndex(i7);
                    return true;
                }
            }
        }
        return false;
    }

    protected void resize(int i4) {
        K[] kArr = (K[]) ((Object[]) ArrayReflection.newInstance(this.keys.getClass().getComponentType(), i4));
        System.arraycopy(this.keys, 0, kArr, 0, Math.min(this.size, kArr.length));
        this.keys = kArr;
        V[] vArr = (V[]) ((Object[]) ArrayReflection.newInstance(this.values.getClass().getComponentType(), i4));
        System.arraycopy(this.values, 0, vArr, 0, Math.min(this.size, vArr.length));
        this.values = vArr;
    }

    public void reverse() {
        int i4 = this.size;
        int i5 = i4 - 1;
        int i6 = i4 / 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i5 - i7;
            K[] kArr = this.keys;
            K k4 = kArr[i7];
            kArr[i7] = kArr[i8];
            kArr[i8] = k4;
            V[] vArr = this.values;
            V v4 = vArr[i7];
            vArr[i7] = vArr[i8];
            vArr[i8] = v4;
        }
    }

    public void setKey(int i4, K k4) {
        if (i4 >= this.size) {
            throw new IndexOutOfBoundsException(String.valueOf(i4));
        }
        this.keys[i4] = k4;
    }

    public void setValue(int i4, V v4) {
        if (i4 >= this.size) {
            throw new IndexOutOfBoundsException(String.valueOf(i4));
        }
        this.values[i4] = v4;
    }

    public void shrink() {
        int length = this.keys.length;
        int i4 = this.size;
        if (length == i4) {
            return;
        }
        resize(i4);
    }

    public void shuffle() {
        for (int i4 = this.size - 1; i4 >= 0; i4--) {
            int random = MathUtils.random(i4);
            K[] kArr = this.keys;
            K k4 = kArr[i4];
            kArr[i4] = kArr[random];
            kArr[random] = k4;
            V[] vArr = this.values;
            V v4 = vArr[i4];
            vArr[i4] = vArr[random];
            vArr[random] = v4;
        }
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("ು");
        }
        K[] kArr = this.keys;
        V[] vArr = this.values;
        StringBuilder stringBuilder = new StringBuilder(32);
        stringBuilder.append('{');
        stringBuilder.append(kArr[0]);
        stringBuilder.append('=');
        stringBuilder.append(vArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            stringBuilder.append(Application.s("ೂ"));
            stringBuilder.append(kArr[i4]);
            stringBuilder.append('=');
            stringBuilder.append(vArr[i4]);
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void truncate(int i4) {
        if (this.size <= i4) {
            return;
        }
        for (int i5 = i4; i5 < this.size; i5++) {
            this.keys[i5] = null;
            this.values[i5] = null;
        }
        this.size = i4;
    }

    public Values<V> values() {
        if (Collections.allocateIterators) {
            return new Values<>(this);
        }
        if (this.values1 == null) {
            this.values1 = new Values(this);
            this.values2 = new Values(this);
        }
        Values<V> values = this.values1;
        if (!values.valid) {
            values.index = 0;
            values.valid = true;
            this.values2.valid = false;
            return values;
        }
        Values<V> values2 = this.values2;
        values2.index = 0;
        values2.valid = true;
        values.valid = false;
        return values2;
    }
}
