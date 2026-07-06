package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class IntFloatMap implements Iterable<Entry> {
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
    float[] valueTable;
    private transient Values values1;
    private transient Values values2;
    float zeroValue;

    /* loaded from: classes.dex */
    public static class Entries extends MapIterator implements Iterable<Entry>, Iterator<Entry> {
        private final Entry entry;

        public Entries(IntFloatMap intFloatMap) {
            super(intFloatMap);
            this.entry = new Entry();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("ഴ"));
        }

        @Override // java.lang.Iterable
        public Iterator<Entry> iterator() {
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public Entry next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ഴ"));
            }
            IntFloatMap intFloatMap = this.map;
            int[] iArr = intFloatMap.keyTable;
            int i4 = this.nextIndex;
            if (i4 == -1) {
                Entry entry = this.entry;
                entry.key = 0;
                entry.value = intFloatMap.zeroValue;
            } else {
                Entry entry2 = this.entry;
                entry2.key = iArr[i4];
                entry2.value = intFloatMap.valueTable[i4];
            }
            this.currentIndex = i4;
            findNextIndex();
            return this.entry;
        }

        @Override // com.badlogic.gdx.utils.IntFloatMap.MapIterator, java.util.Iterator
        public void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.IntFloatMap.MapIterator
        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }
    }

    /* loaded from: classes.dex */
    public static class Entry {
        public int key;
        public float value;

        public String toString() {
            return this.key + Application.s("വ") + this.value;
        }
    }

    /* loaded from: classes.dex */
    public static class Keys extends MapIterator {
        public Keys(IntFloatMap intFloatMap) {
            super(intFloatMap);
        }

        public int next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ശ"));
            }
            int i4 = this.nextIndex;
            int i5 = i4 == -1 ? 0 : this.map.keyTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return i5;
        }

        @Override // com.badlogic.gdx.utils.IntFloatMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.IntFloatMap.MapIterator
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
    public static class MapIterator {
        private static final int INDEX_ILLEGAL = -2;
        static final int INDEX_ZERO = -1;
        int currentIndex;
        public boolean hasNext;
        final IntFloatMap map;
        int nextIndex;
        boolean valid = true;

        public MapIterator(IntFloatMap intFloatMap) {
            this.map = intFloatMap;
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
                IntFloatMap intFloatMap = this.map;
                if (intFloatMap.hasZeroValue) {
                    intFloatMap.hasZeroValue = false;
                    this.currentIndex = INDEX_ILLEGAL;
                    IntFloatMap intFloatMap2 = this.map;
                    intFloatMap2.size--;
                }
            }
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("ള"));
            }
            IntFloatMap intFloatMap3 = this.map;
            int[] iArr = intFloatMap3.keyTable;
            float[] fArr = intFloatMap3.valueTable;
            int i5 = intFloatMap3.mask;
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
                    fArr[i4] = fArr[i7];
                    i4 = i7;
                }
                i6 = i7 + 1;
            }
            iArr[i4] = 0;
            if (i4 != this.currentIndex) {
                this.nextIndex--;
            }
            this.currentIndex = INDEX_ILLEGAL;
            IntFloatMap intFloatMap22 = this.map;
            intFloatMap22.size--;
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
    public static class Values extends MapIterator {
        public Values(IntFloatMap intFloatMap) {
            super(intFloatMap);
        }

        public boolean hasNext() {
            if (this.valid) {
                return this.hasNext;
            }
            throw new GdxRuntimeException(Application.s("ഷ"));
        }

        public Values iterator() {
            return this;
        }

        public float next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ഷ"));
            }
            int i4 = this.nextIndex;
            float f4 = i4 == -1 ? this.map.zeroValue : this.map.valueTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return f4;
        }

        @Override // com.badlogic.gdx.utils.IntFloatMap.MapIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }

        @Override // com.badlogic.gdx.utils.IntFloatMap.MapIterator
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

    public IntFloatMap() {
        this(51, 0.8f);
    }

    public IntFloatMap(int i4) {
        this(i4, 0.8f);
    }

    public IntFloatMap(int i4, float f4) {
        if (f4 <= 0.0f || f4 >= 1.0f) {
            throw new IllegalArgumentException(Application.s("സ") + f4);
        }
        this.loadFactor = f4;
        int tableSize = ObjectSet.tableSize(i4, f4);
        this.threshold = (int) (tableSize * f4);
        int i5 = tableSize - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        this.keyTable = new int[tableSize];
        this.valueTable = new float[tableSize];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IntFloatMap(com.badlogic.gdx.utils.IntFloatMap r5) {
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
            float[] r0 = r5.valueTable
            float[] r1 = r4.valueTable
            int r2 = r0.length
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            int r0 = r5.size
            r4.size = r0
            float r0 = r5.zeroValue
            r4.zeroValue = r0
            boolean r5 = r5.hasZeroValue
            r4.hasZeroValue = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.IntFloatMap.<init>(com.badlogic.gdx.utils.IntFloatMap):void");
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

    private void putResize(int i4, float f4) {
        int[] iArr = this.keyTable;
        int place = place(i4);
        while (iArr[place] != 0) {
            place = (place + 1) & this.mask;
        }
        iArr[place] = i4;
        this.valueTable[place] = f4;
    }

    private void resize(int i4) {
        int length = this.keyTable.length;
        this.threshold = (int) (i4 * this.loadFactor);
        int i5 = i4 - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        this.keyTable = new int[i4];
        this.valueTable = new float[i4];
        if (this.size > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = iArr[i6];
                if (i7 != 0) {
                    putResize(i7, fArr[i6]);
                }
            }
        }
    }

    public void clear() {
        if (this.size == 0) {
            return;
        }
        Arrays.fill(this.keyTable, 0);
        this.size = 0;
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
        resize(tableSize);
    }

    public boolean containsKey(int i4) {
        return i4 == 0 ? this.hasZeroValue : locateKey(i4) >= 0;
    }

    public boolean containsValue(float f4) {
        if (this.hasZeroValue && this.zeroValue == f4) {
            return true;
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            if (iArr[length] != 0 && fArr[length] == f4) {
                return true;
            }
        }
        return false;
    }

    public boolean containsValue(float f4, float f5) {
        if (this.hasZeroValue && Math.abs(this.zeroValue - f4) <= f5) {
            return true;
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            if (iArr[length] != 0 && Math.abs(fArr[length] - f4) <= f5) {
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

    public Entries entries() {
        if (Collections.allocateIterators) {
            return new Entries(this);
        }
        if (this.entries1 == null) {
            this.entries1 = new Entries(this);
            this.entries2 = new Entries(this);
        }
        Entries entries = this.entries1;
        if (entries.valid) {
            this.entries2.reset();
            Entries entries2 = this.entries2;
            entries2.valid = true;
            this.entries1.valid = false;
            return entries2;
        }
        entries.reset();
        Entries entries3 = this.entries1;
        entries3.valid = true;
        this.entries2.valid = false;
        return entries3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntFloatMap)) {
            return false;
        }
        IntFloatMap intFloatMap = (IntFloatMap) obj;
        if (intFloatMap.size != this.size) {
            return false;
        }
        boolean z4 = intFloatMap.hasZeroValue;
        boolean z5 = this.hasZeroValue;
        if (z4 != z5) {
            return false;
        }
        if (z5 && intFloatMap.zeroValue != this.zeroValue) {
            return false;
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 != 0) {
                float f4 = intFloatMap.get(i5, 0.0f);
                if ((f4 == 0.0f && !intFloatMap.containsKey(i5)) || f4 != fArr[i4]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int findKey(float f4, float f5, int i4) {
        if (this.hasZeroValue && Math.abs(this.zeroValue - f4) <= f5) {
            return 0;
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            if (iArr[length] != 0 && Math.abs(fArr[length] - f4) <= f5) {
                return iArr[length];
            }
        }
        return i4;
    }

    public int findKey(float f4, int i4) {
        if (this.hasZeroValue && this.zeroValue == f4) {
            return 0;
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        for (int length = fArr.length - 1; length >= 0; length--) {
            int i5 = iArr[length];
            if (i5 != 0 && fArr[length] == f4) {
                return i5;
            }
        }
        return i4;
    }

    public float get(int i4, float f4) {
        if (i4 == 0) {
            return this.hasZeroValue ? this.zeroValue : f4;
        }
        int locateKey = locateKey(i4);
        return locateKey >= 0 ? this.valueTable[locateKey] : f4;
    }

    public float getAndIncrement(int i4, float f4, float f5) {
        if (i4 == 0) {
            if (this.hasZeroValue) {
                float f6 = this.zeroValue;
                this.zeroValue = f5 + f6;
                return f6;
            }
            this.hasZeroValue = true;
            this.zeroValue = f5 + f4;
            this.size++;
            return f4;
        }
        int locateKey = locateKey(i4);
        if (locateKey >= 0) {
            float[] fArr = this.valueTable;
            float f7 = fArr[locateKey];
            fArr[locateKey] = f5 + f7;
            return f7;
        }
        int i5 = -(locateKey + 1);
        int[] iArr = this.keyTable;
        iArr[i5] = i4;
        this.valueTable[i5] = f5 + f4;
        int i6 = this.size + 1;
        this.size = i6;
        if (i6 >= this.threshold) {
            resize(iArr.length << 1);
        }
        return f4;
    }

    public int hashCode() {
        int i4 = this.size;
        if (this.hasZeroValue) {
            i4 += NumberUtils.floatToRawIntBits(this.zeroValue);
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        int length = iArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            if (i6 != 0) {
                i4 += (i6 * 31) + NumberUtils.floatToRawIntBits(fArr[i5]);
            }
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Entry> iterator() {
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

    public float put(int i4, float f4, float f5) {
        if (i4 == 0) {
            float f6 = this.zeroValue;
            this.zeroValue = f4;
            if (this.hasZeroValue) {
                return f6;
            }
            this.hasZeroValue = true;
            this.size++;
            return f5;
        }
        int locateKey = locateKey(i4);
        if (locateKey >= 0) {
            float[] fArr = this.valueTable;
            float f7 = fArr[locateKey];
            fArr[locateKey] = f4;
            return f7;
        }
        int i5 = -(locateKey + 1);
        int[] iArr = this.keyTable;
        iArr[i5] = i4;
        this.valueTable[i5] = f4;
        int i6 = this.size + 1;
        this.size = i6;
        if (i6 >= this.threshold) {
            resize(iArr.length << 1);
        }
        return f5;
    }

    public void put(int i4, float f4) {
        if (i4 == 0) {
            this.zeroValue = f4;
            if (this.hasZeroValue) {
                return;
            }
            this.hasZeroValue = true;
            this.size++;
            return;
        }
        int locateKey = locateKey(i4);
        if (locateKey >= 0) {
            this.valueTable[locateKey] = f4;
            return;
        }
        int i5 = -(locateKey + 1);
        int[] iArr = this.keyTable;
        iArr[i5] = i4;
        this.valueTable[i5] = f4;
        int i6 = this.size + 1;
        this.size = i6;
        if (i6 >= this.threshold) {
            resize(iArr.length << 1);
        }
    }

    public void putAll(IntFloatMap intFloatMap) {
        ensureCapacity(intFloatMap.size);
        if (intFloatMap.hasZeroValue) {
            put(0, intFloatMap.zeroValue);
        }
        int[] iArr = intFloatMap.keyTable;
        float[] fArr = intFloatMap.valueTable;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 != 0) {
                put(i5, fArr[i4]);
            }
        }
    }

    public float remove(int i4, float f4) {
        if (i4 == 0) {
            if (!this.hasZeroValue) {
                return f4;
            }
            this.hasZeroValue = false;
            this.size--;
            return this.zeroValue;
        }
        int locateKey = locateKey(i4);
        if (locateKey < 0) {
            return f4;
        }
        int[] iArr = this.keyTable;
        float[] fArr = this.valueTable;
        float f5 = fArr[locateKey];
        int i5 = this.mask;
        int i6 = locateKey + 1;
        while (true) {
            int i7 = i6 & i5;
            int i8 = iArr[i7];
            if (i8 == 0) {
                iArr[locateKey] = 0;
                this.size--;
                return f5;
            }
            int place = place(i8);
            if (((i7 - place) & i5) > ((locateKey - place) & i5)) {
                iArr[locateKey] = i8;
                fArr[locateKey] = fArr[i7];
                locateKey = i7;
            }
            i6 = i7 + 1;
        }
    }

    public void shrink(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("ഹ") + i4);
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
            java.lang.String r0 = "ഺ"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)
            return r0
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            int[] r1 = r7.keyTable
            float[] r2 = r7.valueTable
            int r3 = r1.length
            boolean r4 = r7.hasZeroValue
            r5 = 61
            if (r4 == 0) goto L31
            java.lang.String r4 = "഻"
            java.lang.String r4 = com.google.android.play.core.common.Application.s(r4)
            r0.append(r4)
            float r4 = r7.zeroValue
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
            java.lang.String r6 = "഼"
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
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.IntFloatMap.toString():java.lang.String");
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
