package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class LongMap<V> implements Iterable<Entry<V>> {
    private transient Entries entries1;
    private transient Entries entries2;
    boolean hasZeroValue;
    long[] keyTable;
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

        public Entries(LongMap longMap) {
            super(longMap);
            this.entry = new Entry<>();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("හ"));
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
                throw new GdxRuntimeException(Application.s("හ"));
            }
            LongMap<V> longMap = this.map;
            long[] jArr = longMap.keyTable;
            int i4 = this.nextIndex;
            if (i4 == -1) {
                Entry<V> entry = this.entry;
                entry.key = 0L;
                entry.value = longMap.zeroValue;
            } else {
                Entry<V> entry2 = this.entry;
                entry2.key = jArr[i4];
                entry2.value = longMap.valueTable[i4];
            }
            this.currentIndex = i4;
            findNextIndex();
            return this.entry;
        }

        @Override // com.badlogic.gdx.utils.LongMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.LongMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }
    }

    /* loaded from: classes.dex */
    public static class Entry<V> {
        public long key;

        @Null
        public V value;

        public String toString() {
            return this.key + Application.s("ළ") + this.value;
        }
    }

    /* loaded from: classes.dex */
    public static class Keys extends MapIterator {
        public Keys(LongMap longMap) {
            super(longMap);
        }

        public long next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ෆ"));
            }
            int i4 = this.nextIndex;
            long j2 = i4 == -1 ? 0L : this.map.keyTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return j2;
        }

        @Override // com.badlogic.gdx.utils.LongMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.LongMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public LongArray toArray() {
            LongArray longArray = new LongArray(true, this.map.size);
            while (this.hasNext) {
                longArray.add(next());
            }
            return longArray;
        }

        public LongArray toArray(LongArray longArray) {
            while (this.hasNext) {
                longArray.add(next());
            }
            return longArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MapIterator<V> {
        private static final int INDEX_ILLEGAL = -2;
        static final int INDEX_ZERO = -1;
        int currentIndex;
        public boolean hasNext;
        final LongMap<V> map;
        int nextIndex;
        boolean valid = true;

        public MapIterator(LongMap<V> longMap) {
            this.map = longMap;
            reset();
        }

        void findNextIndex() {
            int i4;
            long[] jArr = this.map.keyTable;
            int length = jArr.length;
            do {
                i4 = this.nextIndex + 1;
                this.nextIndex = i4;
                if (i4 >= length) {
                    this.hasNext = false;
                    return;
                }
            } while (jArr[i4] == 0);
            this.hasNext = true;
        }

        public void remove() {
            int i4 = this.currentIndex;
            if (i4 == -1) {
                LongMap<V> longMap = this.map;
                if (longMap.hasZeroValue) {
                    longMap.hasZeroValue = false;
                    longMap.zeroValue = null;
                    this.currentIndex = INDEX_ILLEGAL;
                    LongMap<V> longMap2 = this.map;
                    longMap2.size--;
                }
            }
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("ස"));
            }
            LongMap<V> longMap3 = this.map;
            long[] jArr = longMap3.keyTable;
            V[] vArr = longMap3.valueTable;
            int i5 = longMap3.mask;
            int i6 = i4 + 1;
            while (true) {
                int i7 = i6 & i5;
                long j2 = jArr[i7];
                if (j2 == 0) {
                    break;
                }
                int place = this.map.place(j2);
                if (((i7 - place) & i5) > ((i4 - place) & i5)) {
                    jArr[i4] = j2;
                    vArr[i4] = vArr[i7];
                    i4 = i7;
                }
                i6 = i7 + 1;
            }
            jArr[i4] = 0;
            vArr[i4] = null;
            if (i4 != this.currentIndex) {
                this.nextIndex--;
            }
            this.currentIndex = INDEX_ILLEGAL;
            LongMap<V> longMap22 = this.map;
            longMap22.size--;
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
        public Values(LongMap<V> longMap) {
            super(longMap);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("\u0dc7"));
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
                throw new GdxRuntimeException(Application.s("\u0dc7"));
            }
            int i4 = this.nextIndex;
            V v4 = i4 == -1 ? this.map.zeroValue : this.map.valueTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return v4;
        }

        @Override // com.badlogic.gdx.utils.LongMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.LongMap.MapIterator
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

    public LongMap() {
        this(51, 0.8f);
    }

    public LongMap(int i4) {
        this(i4, 0.8f);
    }

    public LongMap(int i4, float f4) {
        if (f4 <= 0.0f || f4 >= 1.0f) {
            throw new IllegalArgumentException(Application.s("\u0dc8") + f4);
        }
        this.loadFactor = f4;
        int tableSize = ObjectSet.tableSize(i4, f4);
        this.threshold = (int) (tableSize * f4);
        int i5 = tableSize - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        this.keyTable = new long[tableSize];
        this.valueTable = (V[]) new Object[tableSize];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LongMap(com.badlogic.gdx.utils.LongMap<? extends V> r5) {
        /*
            r4 = this;
            long[] r0 = r5.keyTable
            int r0 = r0.length
            float r0 = (float) r0
            float r1 = r5.loadFactor
            float r0 = r0 * r1
            int r0 = (int) r0
            r4.<init>(r0, r1)
            long[] r0 = r5.keyTable
            long[] r1 = r4.keyTable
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
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.LongMap.<init>(com.badlogic.gdx.utils.LongMap):void");
    }

    private int locateKey(long j2) {
        long[] jArr = this.keyTable;
        int place = place(j2);
        while (true) {
            long j4 = jArr[place];
            if (j4 == 0) {
                return -(place + 1);
            }
            if (j4 == j2) {
                return place;
            }
            place = (place + 1) & this.mask;
        }
    }

    private void putResize(long j2, @Null V v4) {
        long[] jArr = this.keyTable;
        int place = place(j2);
        while (jArr[place] != 0) {
            place = (place + 1) & this.mask;
        }
        jArr[place] = j2;
        this.valueTable[place] = v4;
    }

    private void resize(int i4) {
        int length = this.keyTable.length;
        this.threshold = (int) (i4 * this.loadFactor);
        int i5 = i4 - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        long[] jArr = this.keyTable;
        V[] vArr = this.valueTable;
        this.keyTable = new long[i4];
        this.valueTable = (V[]) new Object[i4];
        if (this.size > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                long j2 = jArr[i6];
                if (j2 != 0) {
                    putResize(j2, vArr[i6]);
                }
            }
        }
    }

    public void clear() {
        if (this.size == 0) {
            return;
        }
        this.size = 0;
        Arrays.fill(this.keyTable, 0L);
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

    public boolean containsKey(long j2) {
        return j2 == 0 ? this.hasZeroValue : locateKey(j2) >= 0;
    }

    public boolean containsValue(@Null Object obj, boolean z4) {
        V[] vArr = this.valueTable;
        if (obj == null) {
            if (this.hasZeroValue && this.zeroValue == null) {
                return true;
            }
            long[] jArr = this.keyTable;
            for (int length = vArr.length - 1; length >= 0; length--) {
                if (jArr[length] != 0 && vArr[length] == null) {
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
        if (!(obj instanceof LongMap)) {
            return false;
        }
        LongMap longMap = (LongMap) obj;
        if (longMap.size != this.size) {
            return false;
        }
        boolean z4 = longMap.hasZeroValue;
        boolean z5 = this.hasZeroValue;
        if (z4 != z5) {
            return false;
        }
        if (z5) {
            V v4 = longMap.zeroValue;
            if (v4 == null) {
                if (this.zeroValue != null) {
                    return false;
                }
            } else if (!v4.equals(this.zeroValue)) {
                return false;
            }
        }
        long[] jArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = jArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            long j2 = jArr[i4];
            if (j2 != 0) {
                V v5 = vArr[i4];
                if (v5 == null) {
                    if (longMap.get(j2, ObjectMap.dummy) != null) {
                        return false;
                    }
                } else if (!v5.equals(longMap.get(j2))) {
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
        if (!(obj instanceof LongMap)) {
            return false;
        }
        LongMap longMap = (LongMap) obj;
        if (longMap.size != this.size) {
            return false;
        }
        boolean z4 = longMap.hasZeroValue;
        boolean z5 = this.hasZeroValue;
        if (z4 != z5) {
            return false;
        }
        if (z5 && this.zeroValue != longMap.zeroValue) {
            return false;
        }
        long[] jArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = jArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            long j2 = jArr[i4];
            if (j2 != 0 && vArr[i4] != longMap.get(j2, ObjectMap.dummy)) {
                return false;
            }
        }
        return true;
    }

    public long findKey(@Null Object obj, boolean z4, long j2) {
        V[] vArr = this.valueTable;
        if (obj == null) {
            if (this.hasZeroValue && this.zeroValue == null) {
                return 0L;
            }
            long[] jArr = this.keyTable;
            for (int length = vArr.length - 1; length >= 0; length--) {
                long j4 = jArr[length];
                if (j4 != 0 && vArr[length] == null) {
                    return j4;
                }
            }
        } else if (z4) {
            if (obj == this.zeroValue) {
                return 0L;
            }
            for (int length2 = vArr.length - 1; length2 >= 0; length2--) {
                if (vArr[length2] == obj) {
                    return this.keyTable[length2];
                }
            }
        } else {
            if (this.hasZeroValue && obj.equals(this.zeroValue)) {
                return 0L;
            }
            for (int length3 = vArr.length - 1; length3 >= 0; length3--) {
                if (obj.equals(vArr[length3])) {
                    return this.keyTable[length3];
                }
            }
        }
        return j2;
    }

    @Null
    public V get(long j2) {
        if (j2 == 0) {
            if (this.hasZeroValue) {
                return this.zeroValue;
            }
            return null;
        }
        int locateKey = locateKey(j2);
        if (locateKey >= 0) {
            return this.valueTable[locateKey];
        }
        return null;
    }

    public V get(long j2, @Null V v4) {
        if (j2 == 0) {
            return this.hasZeroValue ? this.zeroValue : v4;
        }
        int locateKey = locateKey(j2);
        return locateKey >= 0 ? this.valueTable[locateKey] : v4;
    }

    public int hashCode() {
        V v4;
        int i4 = this.size;
        if (this.hasZeroValue && (v4 = this.zeroValue) != null) {
            i4 += v4.hashCode();
        }
        long[] jArr = this.keyTable;
        V[] vArr = this.valueTable;
        int length = jArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            long j2 = jArr[i5];
            if (j2 != 0) {
                i4 = (int) (i4 + (j2 * 31));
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

    protected int place(long j2) {
        return (int) (((j2 ^ (j2 >>> 32)) * (-7046029254386353131L)) >>> this.shift);
    }

    @Null
    public V put(long j2, @Null V v4) {
        if (j2 == 0) {
            V v5 = this.zeroValue;
            this.zeroValue = v4;
            if (!this.hasZeroValue) {
                this.hasZeroValue = true;
                this.size++;
            }
            return v5;
        }
        int locateKey = locateKey(j2);
        if (locateKey >= 0) {
            V[] vArr = this.valueTable;
            V v6 = vArr[locateKey];
            vArr[locateKey] = v4;
            return v6;
        }
        int i4 = -(locateKey + 1);
        long[] jArr = this.keyTable;
        jArr[i4] = j2;
        this.valueTable[i4] = v4;
        int i5 = this.size + 1;
        this.size = i5;
        if (i5 < this.threshold) {
            return null;
        }
        resize(jArr.length << 1);
        return null;
    }

    public void putAll(LongMap<? extends V> longMap) {
        ensureCapacity(longMap.size);
        if (longMap.hasZeroValue) {
            put(0L, longMap.zeroValue);
        }
        long[] jArr = longMap.keyTable;
        V[] vArr = longMap.valueTable;
        int length = jArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            long j2 = jArr[i4];
            if (j2 != 0) {
                put(j2, vArr[i4]);
            }
        }
    }

    @Null
    public V remove(long j2) {
        if (j2 == 0) {
            if (!this.hasZeroValue) {
                return null;
            }
            this.hasZeroValue = false;
            V v4 = this.zeroValue;
            this.zeroValue = null;
            this.size--;
            return v4;
        }
        int locateKey = locateKey(j2);
        if (locateKey < 0) {
            return null;
        }
        long[] jArr = this.keyTable;
        V[] vArr = this.valueTable;
        V v5 = vArr[locateKey];
        int i4 = this.mask;
        int i5 = locateKey + 1;
        while (true) {
            int i6 = i5 & i4;
            long j4 = jArr[i6];
            if (j4 == 0) {
                jArr[locateKey] = 0;
                vArr[locateKey] = null;
                this.size--;
                return v5;
            }
            int place = place(j4);
            if (((i6 - place) & i4) > ((locateKey - place) & i4)) {
                jArr[locateKey] = j4;
                vArr[locateKey] = vArr[i6];
                locateKey = i6;
            }
            i5 = i6 + 1;
        }
    }

    public void shrink(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("\u0dc9") + i4);
        }
        int tableSize = ObjectSet.tableSize(i4, this.loadFactor);
        if (this.keyTable.length > tableSize) {
            resize(tableSize);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004a -> B:9:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            int r0 = r10.size
            if (r0 != 0) goto Lb
            java.lang.String r0 = "්"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)
            return r0
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            long[] r1 = r10.keyTable
            V[] r2 = r10.valueTable
            int r3 = r1.length
            boolean r4 = r10.hasZeroValue
            r5 = 61
            r6 = 0
            if (r4 == 0) goto L33
            java.lang.String r4 = "\u0dcb"
            java.lang.String r4 = com.google.android.play.core.common.Application.s(r4)
            r0.append(r4)
            V r4 = r10.zeroValue
            r0.append(r4)
            goto L4b
        L33:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L4a
            r8 = r1[r4]
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 != 0) goto L3f
            r3 = r4
            goto L33
        L3f:
            r0.append(r8)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
        L4a:
            r3 = r4
        L4b:
            int r4 = r3 + (-1)
            if (r3 <= 0) goto L6b
            r8 = r1[r4]
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 != 0) goto L56
            goto L4a
        L56:
            java.lang.String r3 = "\u0dcc"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r0.append(r3)
            r0.append(r8)
            r0.append(r5)
            r3 = r2[r4]
            r0.append(r3)
            goto L4a
        L6b:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.LongMap.toString():java.lang.String");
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
