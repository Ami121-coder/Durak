package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class ObjectFloatMap<K> implements Iterable<Entry<K>> {
    transient Entries entries1;
    transient Entries entries2;
    K[] keyTable;
    transient Keys keys1;
    transient Keys keys2;
    float loadFactor;
    protected int mask;
    protected int shift;
    public int size;
    int threshold;
    float[] valueTable;
    transient Values values1;
    transient Values values2;

    /* loaded from: classes.dex */
    public static class Entries<K> extends MapIterator<K> implements Iterable<Entry<K>>, Iterator<Entry<K>> {
        Entry<K> entry;

        public Entries(ObjectFloatMap<K> objectFloatMap) {
            super(objectFloatMap);
            this.entry = new Entry<>();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("ු"));
        }

        @Override // java.lang.Iterable
        public Entries<K> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public Entry<K> next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ු"));
            }
            ObjectFloatMap<K> objectFloatMap = this.map;
            K[] kArr = objectFloatMap.keyTable;
            Entry<K> entry = this.entry;
            int i4 = this.nextIndex;
            entry.key = kArr[i4];
            entry.value = objectFloatMap.valueTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return this.entry;
        }

        @Override // com.badlogic.gdx.utils.ObjectFloatMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.ObjectFloatMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }
    }

    /* loaded from: classes.dex */
    public static class Entry<K> {
        public K key;
        public float value;

        public String toString() {
            return this.key + Application.s("\u0dd5") + this.value;
        }
    }

    /* loaded from: classes.dex */
    public static class Keys<K> extends MapIterator<K> implements Iterable<K>, Iterator<K> {
        public Keys(ObjectFloatMap<K> objectFloatMap) {
            super(objectFloatMap);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("ූ"));
        }

        @Override // java.lang.Iterable
        public Keys<K> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public K next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ූ"));
            }
            K[] kArr = this.map.keyTable;
            int i4 = this.nextIndex;
            K k4 = kArr[i4];
            this.currentIndex = i4;
            findNextIndex();
            return k4;
        }

        @Override // com.badlogic.gdx.utils.ObjectFloatMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.ObjectFloatMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public Array<K> toArray() {
            return toArray(new Array<>(true, this.map.size));
        }

        public Array<K> toArray(Array<K> array) {
            while (this.hasNext) {
                array.add(next());
            }
            return array;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MapIterator<K> {
        int currentIndex;
        public boolean hasNext;
        final ObjectFloatMap<K> map;
        int nextIndex;
        boolean valid = true;

        public MapIterator(ObjectFloatMap<K> objectFloatMap) {
            this.map = objectFloatMap;
            reset();
        }

        void findNextIndex() {
            int i4;
            K[] kArr = this.map.keyTable;
            int length = kArr.length;
            do {
                i4 = this.nextIndex + 1;
                this.nextIndex = i4;
                if (i4 >= length) {
                    this.hasNext = false;
                    return;
                }
            } while (kArr[i4] == null);
            this.hasNext = true;
        }

        public void remove() {
            int i4 = this.currentIndex;
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("ී"));
            }
            ObjectFloatMap<K> objectFloatMap = this.map;
            K[] kArr = objectFloatMap.keyTable;
            float[] fArr = objectFloatMap.valueTable;
            int i5 = objectFloatMap.mask;
            int i6 = i4 + 1;
            while (true) {
                int i7 = i6 & i5;
                K k4 = kArr[i7];
                if (k4 == null) {
                    break;
                }
                int place = this.map.place(k4);
                if (((i7 - place) & i5) > ((i4 - place) & i5)) {
                    kArr[i4] = k4;
                    fArr[i4] = fArr[i7];
                    i4 = i7;
                }
                i6 = i7 + 1;
            }
            kArr[i4] = null;
            ObjectFloatMap<K> objectFloatMap2 = this.map;
            objectFloatMap2.size--;
            if (i4 != this.currentIndex) {
                this.nextIndex--;
            }
            this.currentIndex = -1;
        }

        public void reset() {
            this.currentIndex = -1;
            this.nextIndex = -1;
            findNextIndex();
        }
    }

    /* loaded from: classes.dex */
    public static class Values extends MapIterator<Object> {
        public Values(ObjectFloatMap<?> objectFloatMap) {
            super(objectFloatMap);
        }

        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("\u0dd7"));
        }

        public Values iterator() {
            return this;
        }

        public float next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("\u0dd7"));
            }
            float[] fArr = this.map.valueTable;
            int i4 = this.nextIndex;
            float f4 = fArr[i4];
            this.currentIndex = i4;
            findNextIndex();
            return f4;
        }

        @Override // com.badlogic.gdx.utils.ObjectFloatMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.ObjectFloatMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public FloatArray toArray() {
            FloatArray floatArray = new FloatArray(true, this.map.size);
            while (this.hasNext) {
                floatArray.add(next());
            }
            return floatArray;
        }

        public FloatArray toArray(FloatArray floatArray) {
            while (this.hasNext) {
                floatArray.add(next());
            }
            return floatArray;
        }
    }

    public ObjectFloatMap() {
        this(51, 0.8f);
    }

    public ObjectFloatMap(int i4) {
        this(i4, 0.8f);
    }

    public ObjectFloatMap(int i4, float f4) {
        if (f4 <= 0.0f || f4 >= 1.0f) {
            throw new IllegalArgumentException(Application.s("ෘ") + f4);
        }
        this.loadFactor = f4;
        int tableSize = ObjectSet.tableSize(i4, f4);
        this.threshold = (int) (tableSize * f4);
        int i5 = tableSize - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        this.keyTable = (K[]) new Object[tableSize];
        this.valueTable = new float[tableSize];
    }

    public ObjectFloatMap(ObjectFloatMap<? extends K> objectFloatMap) {
        this((int) Math.floor(objectFloatMap.keyTable.length * objectFloatMap.loadFactor), objectFloatMap.loadFactor);
        Object[] objArr = objectFloatMap.keyTable;
        System.arraycopy(objArr, 0, this.keyTable, 0, objArr.length);
        float[] fArr = objectFloatMap.valueTable;
        System.arraycopy(fArr, 0, this.valueTable, 0, fArr.length);
        this.size = objectFloatMap.size;
    }

    private void putResize(K k4, float f4) {
        K[] kArr = this.keyTable;
        int place = place(k4);
        while (kArr[place] != null) {
            place = (place + 1) & this.mask;
        }
        kArr[place] = k4;
        this.valueTable[place] = f4;
    }

    private String toString(String str, boolean z4) {
        int i4;
        if (this.size == 0) {
            return z4 ? Application.s("ෙ") : "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(32);
        if (z4) {
            sb.append('{');
        }
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        int length = kArr.length;
        while (true) {
            i4 = length - 1;
            if (length > 0) {
                K k4 = kArr[i4];
                if (k4 != null) {
                    sb.append(k4);
                    sb.append('=');
                    sb.append(fArr[i4]);
                    break;
                }
                length = i4;
            } else {
                break;
            }
        }
        while (true) {
            int i5 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            K k5 = kArr[i5];
            if (k5 != null) {
                sb.append(str);
                sb.append(k5);
                sb.append('=');
                sb.append(fArr[i5]);
            }
            i4 = i5;
        }
        if (z4) {
            sb.append('}');
        }
        return sb.toString();
    }

    public void clear() {
        if (this.size == 0) {
            return;
        }
        this.size = 0;
        Arrays.fill(this.keyTable, (Object) null);
    }

    public void clear(int i4) {
        int tableSize = ObjectSet.tableSize(i4, this.loadFactor);
        if (this.keyTable.length <= tableSize) {
            clear();
        } else {
            this.size = 0;
            resize(tableSize);
        }
    }

    public boolean containsKey(K k4) {
        return locateKey(k4) >= 0;
    }

    public boolean containsValue(float f4) {
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            if (kArr[length] != null && fArr[length] == f4) {
                return true;
            }
        }
        return false;
    }

    public boolean containsValue(float f4, float f5) {
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            if (kArr[length] != null && Math.abs(fArr[length] - f4) <= f5) {
                return true;
            }
        }
        return false;
    }

    public void ensureCapacity(int i4) {
        int tableSize = ObjectSet.tableSize(this.size + i4, this.loadFactor);
        if (this.keyTable.length < tableSize) {
            resize(tableSize);
        }
    }

    public Entries<K> entries() {
        if (Collections.allocateIterators) {
            return new Entries<>(this);
        }
        if (this.entries1 == null) {
            this.entries1 = new Entries(this);
            this.entries2 = new Entries(this);
        }
        Entries entries = this.entries1;
        if (entries.valid) {
            this.entries2.reset();
            Entries<K> entries2 = this.entries2;
            entries2.valid = true;
            this.entries1.valid = false;
            return entries2;
        }
        entries.reset();
        Entries<K> entries3 = this.entries1;
        entries3.valid = true;
        this.entries2.valid = false;
        return entries3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ObjectFloatMap)) {
            return false;
        }
        ObjectFloatMap objectFloatMap = (ObjectFloatMap) obj;
        if (objectFloatMap.size != this.size) {
            return false;
        }
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        int length = kArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            K k4 = kArr[i4];
            if (k4 != null) {
                float f4 = objectFloatMap.get(k4, 0.0f);
                if ((f4 == 0.0f && !objectFloatMap.containsKey(k4)) || f4 != fArr[i4]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Null
    public K findKey(float f4) {
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            K k4 = kArr[length];
            if (k4 != null && fArr[length] == f4) {
                return k4;
            }
        }
        return null;
    }

    @Null
    public K findKey(float f4, float f5) {
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            K k4 = kArr[length];
            if (k4 != null && Math.abs(fArr[length] - f4) <= f5) {
                return k4;
            }
        }
        return null;
    }

    public float get(K k4, float f4) {
        int locateKey = locateKey(k4);
        return locateKey < 0 ? f4 : this.valueTable[locateKey];
    }

    public float getAndIncrement(K k4, float f4, float f5) {
        int locateKey = locateKey(k4);
        if (locateKey >= 0) {
            float[] fArr = this.valueTable;
            float f6 = fArr[locateKey];
            fArr[locateKey] = f5 + f6;
            return f6;
        }
        int i4 = -(locateKey + 1);
        K[] kArr = this.keyTable;
        kArr[i4] = k4;
        this.valueTable[i4] = f5 + f4;
        int i5 = this.size + 1;
        this.size = i5;
        if (i5 >= this.threshold) {
            resize(kArr.length << 1);
        }
        return f4;
    }

    public int hashCode() {
        int i4 = this.size;
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        int length = kArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            K k4 = kArr[i5];
            if (k4 != null) {
                i4 += k4.hashCode() + NumberUtils.floatToRawIntBits(fArr[i5]);
            }
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public Entries<K> iterator() {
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
        Keys keys = this.keys1;
        if (keys.valid) {
            this.keys2.reset();
            Keys<K> keys2 = this.keys2;
            keys2.valid = true;
            this.keys1.valid = false;
            return keys2;
        }
        keys.reset();
        Keys<K> keys3 = this.keys1;
        keys3.valid = true;
        this.keys2.valid = false;
        return keys3;
    }

    int locateKey(K k4) {
        if (k4 == null) {
            throw new IllegalArgumentException(Application.s("ේ"));
        }
        K[] kArr = this.keyTable;
        int place = place(k4);
        while (true) {
            K k5 = kArr[place];
            if (k5 == null) {
                return -(place + 1);
            }
            if (k5.equals(k4)) {
                return place;
            }
            place = (place + 1) & this.mask;
        }
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    protected int place(K k4) {
        return (int) ((k4.hashCode() * (-7046029254386353131L)) >>> this.shift);
    }

    public float put(K k4, float f4, float f5) {
        int locateKey = locateKey(k4);
        if (locateKey >= 0) {
            float[] fArr = this.valueTable;
            float f6 = fArr[locateKey];
            fArr[locateKey] = f4;
            return f6;
        }
        int i4 = -(locateKey + 1);
        K[] kArr = this.keyTable;
        kArr[i4] = k4;
        this.valueTable[i4] = f4;
        int i5 = this.size + 1;
        this.size = i5;
        if (i5 >= this.threshold) {
            resize(kArr.length << 1);
        }
        return f5;
    }

    public void put(K k4, float f4) {
        int locateKey = locateKey(k4);
        if (locateKey >= 0) {
            this.valueTable[locateKey] = f4;
            return;
        }
        int i4 = -(locateKey + 1);
        K[] kArr = this.keyTable;
        kArr[i4] = k4;
        this.valueTable[i4] = f4;
        int i5 = this.size + 1;
        this.size = i5;
        if (i5 >= this.threshold) {
            resize(kArr.length << 1);
        }
    }

    public void putAll(ObjectFloatMap<? extends K> objectFloatMap) {
        ensureCapacity(objectFloatMap.size);
        K[] kArr = objectFloatMap.keyTable;
        float[] fArr = objectFloatMap.valueTable;
        int length = kArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            K k4 = kArr[i4];
            if (k4 != null) {
                put(k4, fArr[i4]);
            }
        }
    }

    public float remove(K k4, float f4) {
        int locateKey = locateKey(k4);
        if (locateKey < 0) {
            return f4;
        }
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        float f5 = fArr[locateKey];
        int i4 = this.mask;
        int i5 = locateKey + 1;
        while (true) {
            int i6 = i5 & i4;
            K k5 = kArr[i6];
            if (k5 == null) {
                kArr[locateKey] = null;
                this.size--;
                return f5;
            }
            int place = place(k5);
            if (((i6 - place) & i4) > ((locateKey - place) & i4)) {
                kArr[locateKey] = k5;
                fArr[locateKey] = fArr[i6];
                locateKey = i6;
            }
            i5 = i6 + 1;
        }
    }

    final void resize(int i4) {
        int length = this.keyTable.length;
        this.threshold = (int) (i4 * this.loadFactor);
        int i5 = i4 - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        K[] kArr = this.keyTable;
        float[] fArr = this.valueTable;
        this.keyTable = (K[]) new Object[i4];
        this.valueTable = new float[i4];
        if (this.size > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                K k4 = kArr[i6];
                if (k4 != null) {
                    putResize(k4, fArr[i6]);
                }
            }
        }
    }

    public void shrink(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("ෛ") + i4);
        }
        int tableSize = ObjectSet.tableSize(i4, this.loadFactor);
        if (this.keyTable.length > tableSize) {
            resize(tableSize);
        }
    }

    public String toString() {
        return toString(Application.s("ො"), true);
    }

    public String toString(String str) {
        return toString(str, false);
    }

    public Values values() {
        if (Collections.allocateIterators) {
            return new Values(this);
        }
        if (this.values1 == null) {
            this.values1 = new Values(this);
            this.values2 = new Values(this);
        }
        Values values = this.values1;
        if (values.valid) {
            this.values2.reset();
            Values values2 = this.values2;
            values2.valid = true;
            this.values1.valid = false;
            return values2;
        }
        values.reset();
        Values values3 = this.values1;
        values3.valid = true;
        this.values2.valid = false;
        return values3;
    }
}
