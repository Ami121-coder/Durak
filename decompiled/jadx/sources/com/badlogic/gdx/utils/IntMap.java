package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class IntMap<V> implements Iterable<Entry<V>> {
    private transient Entries entries1;
    private transient Entries entries2;
    boolean hasZeroValue;
    int[] keyTable;
    private transient Keys keys1;
    private transient Keys keys2;
    private final float loadFactor;
    protected int mask;
    protected int shift;
    public int size;
    private int threshold;
    V[] valueTable;
    private transient Values values1;
    private transient Values values2;
    V zeroValue;

    /* loaded from: classes.dex */
    public static class Entries<V> extends MapIterator<V> implements Iterable<Entry<V>>, Iterator<Entry<V>> {
        private final Entry<V> entry;

        public Entries(IntMap intMap) {
            super(intMap);
            this.entry = new Entry<>();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("ൈ"));
        }

        @Override // java.lang.Iterable
        public Iterator<Entry<V>> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public Entry<V> next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ൈ"));
            }
            IntMap<V> intMap = this.map;
            int[] iArr = intMap.keyTable;
            int i4 = this.nextIndex;
            if (i4 == -1) {
                Entry<V> entry = this.entry;
                entry.key = 0;
                entry.value = intMap.zeroValue;
            } else {
                Entry<V> entry2 = this.entry;
                entry2.key = iArr[i4];
                entry2.value = intMap.valueTable[i4];
            }
            this.currentIndex = i4;
            findNextIndex();
            return this.entry;
        }

        @Override // com.badlogic.gdx.utils.IntMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.IntMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }
    }

    /* loaded from: classes.dex */
    public static class Entry<V> {
        public int key;

        @Null
        public V value;

        public String toString() {
            return this.key + Application.s("\u0d49") + this.value;
        }
    }

    /* loaded from: classes.dex */
    public static class Keys extends MapIterator {
        public Keys(IntMap intMap) {
            super(intMap);
        }

        public int next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ൊ"));
            }
            int i4 = this.nextIndex;
            int i5 = i4 == -1 ? 0 : this.map.keyTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return i5;
        }

        @Override // com.badlogic.gdx.utils.IntMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.IntMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public IntArray toArray() {
            IntArray intArray = new IntArray(true, this.map.size);
            while (this.hasNext) {
                intArray.add(next());
            }
            return intArray;
        }

        public IntArray toArray(IntArray intArray) {
            while (this.hasNext) {
                intArray.add(next());
            }
            return intArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MapIterator<V> {
        private static final int INDEX_ILLEGAL = -2;
        static final int INDEX_ZERO = -1;
        int currentIndex;
        public boolean hasNext;
        final IntMap<V> map;
        int nextIndex;
        boolean valid = true;

        public MapIterator(IntMap<V> intMap) {
            this.map = intMap;
            reset();
        }

        void findNextIndex() {
            int i4;
            int[] iArr = this.map.keyTable;
            int length = iArr.length;
            do {
                i4 = this.nextIndex + 1;
                this.nextIndex = i4;
                if (i4 >= length) {
                    this.hasNext = false;
                    return;
                }
            } while (iArr[i4] == 0);
            this.hasNext = true;
        }

        public void remove() {
            int i4 = this.currentIndex;
            if (i4 == -1) {
                IntMap<V> intMap = this.map;
                if (intMap.hasZeroValue) {
                    intMap.hasZeroValue = false;
                    intMap.zeroValue = null;
                    this.currentIndex = INDEX_ILLEGAL;
                    IntMap<V> intMap2 = this.map;
                    intMap2.size--;
                }
            }
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("േ"));
            }
            IntMap<V> intMap3 = this.map;
            int[] iArr = intMap3.keyTable;
            V[] vArr = intMap3.valueTable;
            int i5 = intMap3.mask;
            int i6 = i4 + 1;
            while (true) {
                int i7 = i6 & i5;
                int i8 = iArr[i7];
                if (i8 == 0) {
                    break;
                }
                int place = this.map.place(i8);
                if (((i7 - place) & i5) > ((i4 - place) & i5)) {
                    iArr[i4] = i8;
                    vArr[i4] = vArr[i7];
                    i4 = i7;
                }
                i6 = i7 + 1;
            }
            iArr[i4] = 0;
            vArr[i4] = null;
            if (i4 != this.currentIndex) {
                this.nextIndex--;
            }
            this.currentIndex = INDEX_ILLEGAL;
            IntMap<V> intMap22 = this.map;
            intMap22.size--;
        }

        public void reset() {
            this.currentIndex = INDEX_ILLEGAL;
            this.nextIndex = -1;
            if (this.map.hasZeroValue) {
                this.hasNext = true;
            } else {
                findNextIndex();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Values<V> extends MapIterator<V> implements Iterable<V>, Iterator<V> {
        public Values(IntMap<V> intMap) {
            super(intMap);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("ോ"));
        }

        @Override // java.lang.Iterable
        public Iterator<V> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        @Null
        public V next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ോ"));
            }
            int i4 = this.nextIndex;
            V v4 = i4 == -1 ? this.map.zeroValue : this.map.valueTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return v4;
        }

        @Override // com.badlogic.gdx.utils.IntMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.IntMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public Array<V> toArray() {
            Array<V> array = new Array<>(true, this.map.size);
            while (this.hasNext) {
                array.add(next());
            }
            return array;
        }
    }

    public IntMap() {
        this(51, 0.8f);
    }

    public IntMap(int i4) {
        this(i4, 0.8f);
    }

    public IntMap(int i4, float f4) {
        if (f4 <= 0.0f || f4 >= 1.0f) {
            throw new IllegalArgumentException(Application.s("ൌ") + f4);
        }
        this.loadFactor = f4;
        int tableSize = ObjectSet.tableSize(i4, f4);
        this.threshold = (int) (tableSize * f4);
        int i5 = tableSize - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        this.keyTable = new int[tableSize];
        this.valueTable = (V[]) new Object[tableSize];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IntMap(com.badlogic.gdx.utils.IntMap<? extends V> r5) {
        /*
            r4 = this;
            int[] r0 = r5.keyTable
            int r0 = r0.length
            float r0 = (float) r0
            float r1 = r5.loadFactor
            float r0 = r0 * r1
            int r0 = (int) r0
            r4.<init>(r0, r1)
            int[] r0 = r5.keyTable
            int[] r1 = r4.keyTable
            int r2 = r0.length
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            V[] r0 = r5.valueTable
            V[] r1 = r4.valueTable
            int r2 = r0.length
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            int r0 = r5.size
            r4.size = r0
            V r0 = r5.zeroValue
            r4.zeroValue = r0
            boolean r5 = r5.hasZeroValue
            r4.hasZeroValue = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.IntMap.<init>(com.badlogic.gdx.utils.IntMap):void");
    }

    private int locateKey(int i4) {
        int[] iArr = this.keyTable;
        int place = place(i4);
        while (true) {
            int i5 = iArr[place];
            if (i5 == 0) {
                return -(place + 1);
            }
            if (i5 == i4) {
                return place;
            }
            place = (place + 1) & this.mask;
        }
    }

    private void putResize(int i4, @Null V v4) {
        int[] iArr = this.keyTable;
        int place = place(i4);
        while (iArr[place] != 0) {
            place = (place + 1) & this.mask;
        }
        iArr[place] = i4;
        this.valueTable[place] = v4;
    }

    private void resize(int i4) {
        int length = this.keyTable.length;
        this.threshold = (int) (i4 * this.loadFactor);
        int i5 = i4 - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        int[] iArr = this.keyTable;
        V[] vArr = this.valueTable;
        this.keyTable = new int[i4];
        this.valueTable = (V[]) new Object[i4];
        if (this.size > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = iArr[i6];
                if (i7 != 0) {
                    putResize(i7, vArr[i6]);
                }
            }
        }
    }

    public void clear() {
        if (this.size == 0) {
            return;
        }
        this.size = 0;
        Arrays.fill(this.keyTable, 0);
        Arrays.fill(this.valueTable, (Object) null);
        this.zeroValue = null;
        this.hasZeroValue = false;
    }

    public void clear(int i4) {
        int tableSize = ObjectSet.tableSize(i4, this.loadFactor);
        if (this.keyTable.length <= tableSize) {
            clear();
            return;
        }
        this.size = 0;
        this.hasZeroValue = false;
        this.zeroValue = null;
        resize(tableSize);
    }

    public boolean containsKey(int i4) {
        return i4 == 0 ? this.hasZeroValue : locateKey(i4) >= 0;
    }

    public boolean containsValue(@Null Object obj, boolean z4) {
        V[] vArr = this.valueTable;
        if (obj == null) {
            if (this.hasZeroValue && this.zeroValue == null) {
                return true;
            }
            int[] iArr = this.keyTable;
            for (int length = vArr.length - 1; length >= 0; length--) {
                if (iArr[length] != 0 && vArr[length] == null) {
                    return true;
                }
            }
            return false;
        }
        if (z4) {
            if (obj == this.zeroValue) {
                return true;
            }
            for (int length2 = vArr.length - 1; length2 >= 0; length2--) {
                if (vArr[length2] == obj) {
                    return true;
                }
            }
            return false;
        }
        if (this.hasZeroValue && obj.equals(this.zeroValue)) {
            return true;
        }
        for (int length3 = vArr.length - 1; length3 >= 0; length3--) {
            if (obj.equals(vArr[length3])) {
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

    public Entries<V> entries() {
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
            Entries<V> entries2 = this.entries2;
            entries2.valid = true;
            this.entries1.valid = false;
            return entries2;
        }
        entries.reset();
        Entries<V> entries3 = this.entries1;
        entries3.valid = true;
        this.entries2.valid = false;
        return entries3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntMap)) {
            return false;
        }
        IntMap intMap = (IntMap) obj;
        if (intMap.size != this.size) {
            return false;
        }
        boolean z4 = intMap.hasZeroValue;
        boolean z5 = this.hasZeroValue;
        if (z4 != z5) {
            return false;
        }
        if (z5) {
            V v4 = intMap.zeroValue;
            if (v4 == null) {
                if (this.zeroValue != null) {
                    return false;
                }
            } else if (!v4.equals(this.zeroValue)) {
                return false;
            }
        }
        int[] iArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 != 0) {
                V v5 = vArr[i4];
                if (v5 == null) {
                    if (intMap.get(i5, ObjectMap.dummy) != null) {
                        return false;
                    }
                } else if (!v5.equals(intMap.get(i5))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equalsIdentity(@Null Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntMap)) {
            return false;
        }
        IntMap intMap = (IntMap) obj;
        if (intMap.size != this.size) {
            return false;
        }
        boolean z4 = intMap.hasZeroValue;
        boolean z5 = this.hasZeroValue;
        if (z4 != z5) {
            return false;
        }
        if (z5 && this.zeroValue != intMap.zeroValue) {
            return false;
        }
        int[] iArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 != 0 && vArr[i4] != intMap.get(i5, ObjectMap.dummy)) {
                return false;
            }
        }
        return true;
    }

    public int findKey(@Null Object obj, boolean z4, int i4) {
        V[] vArr = this.valueTable;
        if (obj == null) {
            if (this.hasZeroValue && this.zeroValue == null) {
                return 0;
            }
            int[] iArr = this.keyTable;
            for (int length = vArr.length - 1; length >= 0; length--) {
                int i5 = iArr[length];
                if (i5 != 0 && vArr[length] == null) {
                    return i5;
                }
            }
        } else if (z4) {
            if (obj == this.zeroValue) {
                return 0;
            }
            for (int length2 = vArr.length - 1; length2 >= 0; length2--) {
                if (vArr[length2] == obj) {
                    return this.keyTable[length2];
                }
            }
        } else {
            if (this.hasZeroValue && obj.equals(this.zeroValue)) {
                return 0;
            }
            for (int length3 = vArr.length - 1; length3 >= 0; length3--) {
                if (obj.equals(vArr[length3])) {
                    return this.keyTable[length3];
                }
            }
        }
        return i4;
    }

    public V get(int i4) {
        if (i4 == 0) {
            if (this.hasZeroValue) {
                return this.zeroValue;
            }
            return null;
        }
        int locateKey = locateKey(i4);
        if (locateKey >= 0) {
            return this.valueTable[locateKey];
        }
        return null;
    }

    public V get(int i4, @Null V v4) {
        if (i4 == 0) {
            return this.hasZeroValue ? this.zeroValue : v4;
        }
        int locateKey = locateKey(i4);
        return locateKey >= 0 ? this.valueTable[locateKey] : v4;
    }

    public int hashCode() {
        V v4;
        int i4 = this.size;
        if (this.hasZeroValue && (v4 = this.zeroValue) != null) {
            i4 += v4.hashCode();
        }
        int[] iArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = iArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            if (i6 != 0) {
                i4 += i6 * 31;
                V v5 = vArr[i5];
                if (v5 != null) {
                    i4 += v5.hashCode();
                }
            }
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Entry<V>> iterator() {
        return entries();
    }

    public Keys keys() {
        if (Collections.allocateIterators) {
            return new Keys(this);
        }
        if (this.keys1 == null) {
            this.keys1 = new Keys(this);
            this.keys2 = new Keys(this);
        }
        Keys keys = this.keys1;
        if (keys.valid) {
            this.keys2.reset();
            Keys keys2 = this.keys2;
            keys2.valid = true;
            this.keys1.valid = false;
            return keys2;
        }
        keys.reset();
        Keys keys3 = this.keys1;
        keys3.valid = true;
        this.keys2.valid = false;
        return keys3;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    protected int place(int i4) {
        return (int) ((i4 * (-7046029254386353131L)) >>> this.shift);
    }

    @Null
    public V put(int i4, @Null V v4) {
        if (i4 == 0) {
            V v5 = this.zeroValue;
            this.zeroValue = v4;
            if (!this.hasZeroValue) {
                this.hasZeroValue = true;
                this.size++;
            }
            return v5;
        }
        int locateKey = locateKey(i4);
        if (locateKey >= 0) {
            V[] vArr = this.valueTable;
            V v6 = vArr[locateKey];
            vArr[locateKey] = v4;
            return v6;
        }
        int i5 = -(locateKey + 1);
        int[] iArr = this.keyTable;
        iArr[i5] = i4;
        this.valueTable[i5] = v4;
        int i6 = this.size + 1;
        this.size = i6;
        if (i6 < this.threshold) {
            return null;
        }
        resize(iArr.length << 1);
        return null;
    }

    public void putAll(IntMap<? extends V> intMap) {
        ensureCapacity(intMap.size);
        if (intMap.hasZeroValue) {
            put(0, intMap.zeroValue);
        }
        int[] iArr = intMap.keyTable;
        V[] vArr = intMap.valueTable;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 != 0) {
                put(i5, vArr[i4]);
            }
        }
    }

    @Null
    public V remove(int i4) {
        if (i4 == 0) {
            if (!this.hasZeroValue) {
                return null;
            }
            this.hasZeroValue = false;
            V v4 = this.zeroValue;
            this.zeroValue = null;
            this.size--;
            return v4;
        }
        int locateKey = locateKey(i4);
        if (locateKey < 0) {
            return null;
        }
        int[] iArr = this.keyTable;
        V[] vArr = this.valueTable;
        V v5 = vArr[locateKey];
        int i5 = this.mask;
        int i6 = locateKey + 1;
        while (true) {
            int i7 = i6 & i5;
            int i8 = iArr[i7];
            if (i8 == 0) {
                iArr[locateKey] = 0;
                vArr[locateKey] = null;
                this.size--;
                return v5;
            }
            int place = place(i8);
            if (((i7 - place) & i5) > ((locateKey - place) & i5)) {
                iArr[locateKey] = i8;
                vArr[locateKey] = vArr[i7];
                locateKey = i7;
            }
            i6 = i7 + 1;
        }
    }

    public void shrink(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("്") + i4);
        }
        int tableSize = ObjectSet.tableSize(i4, this.loadFactor);
        if (this.keyTable.length > tableSize) {
            resize(tableSize);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0046 -> B:9:0x0047). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r7 = this;
            int r0 = r7.size
            if (r0 != 0) goto Lb
            java.lang.String r0 = "ൎ"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)
            return r0
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            int[] r1 = r7.keyTable
            V[] r2 = r7.valueTable
            int r3 = r1.length
            boolean r4 = r7.hasZeroValue
            r5 = 61
            if (r4 == 0) goto L31
            java.lang.String r4 = "൏"
            java.lang.String r4 = com.google.android.play.core.common.Application.s(r4)
            r0.append(r4)
            V r4 = r7.zeroValue
            r0.append(r4)
            goto L47
        L31:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L46
            r3 = r1[r4]
            if (r3 != 0) goto L3b
            r3 = r4
            goto L31
        L3b:
            r0.append(r3)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
        L46:
            r3 = r4
        L47:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L65
            r3 = r1[r4]
            if (r3 != 0) goto L50
            goto L46
        L50:
            java.lang.String r6 = "\u0d50"
            java.lang.String r6 = com.google.android.play.core.common.Application.s(r6)
            r0.append(r6)
            r0.append(r3)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
            goto L46
        L65:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.IntMap.toString():java.lang.String");
    }

    public Values<V> values() {
        if (Collections.allocateIterators) {
            return new Values<>(this);
        }
        if (this.values1 == null) {
            this.values1 = new Values(this);
            this.values2 = new Values(this);
        }
        Values values = this.values1;
        if (values.valid) {
            this.values2.reset();
            Values<V> values2 = this.values2;
            values2.valid = true;
            this.values1.valid = false;
            return values2;
        }
        values.reset();
        Values<V> values3 = this.values1;
        values3.valid = true;
        this.values2.valid = false;
        return values3;
    }
}
