package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class IntSet {
    boolean hasZeroValue;
    private transient IntSetIterator iterator1;
    private transient IntSetIterator iterator2;
    int[] keyTable;
    private final float loadFactor;
    protected int mask;
    protected int shift;
    public int size;
    private int threshold;

    /* loaded from: classes.dex */
    public static class IntSetIterator {
        private static final int INDEX_ILLEGAL = -2;
        private static final int INDEX_ZERO = -1;
        int currentIndex;
        public boolean hasNext;
        int nextIndex;
        final IntSet set;
        boolean valid = true;

        public IntSetIterator(IntSet intSet) {
            this.set = intSet;
            reset();
        }

        void findNextIndex() {
            int i4;
            int[] iArr = this.set.keyTable;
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

        public int next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("\u0d51"));
            }
            int i4 = this.nextIndex;
            int i5 = i4 == -1 ? 0 : this.set.keyTable[i4];
            this.currentIndex = i4;
            findNextIndex();
            return i5;
        }

        public void remove() {
            int i4 = this.currentIndex;
            if (i4 == -1) {
                IntSet intSet = this.set;
                if (intSet.hasZeroValue) {
                    intSet.hasZeroValue = false;
                    this.currentIndex = INDEX_ILLEGAL;
                    IntSet intSet2 = this.set;
                    intSet2.size--;
                }
            }
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("\u0d52"));
            }
            IntSet intSet3 = this.set;
            int[] iArr = intSet3.keyTable;
            int i5 = intSet3.mask;
            int i6 = i4 + 1;
            while (true) {
                int i7 = i6 & i5;
                int i8 = iArr[i7];
                if (i8 == 0) {
                    break;
                }
                int place = this.set.place(i8);
                if (((i7 - place) & i5) > ((i4 - place) & i5)) {
                    iArr[i4] = i8;
                    i4 = i7;
                }
                i6 = i7 + 1;
            }
            iArr[i4] = 0;
            if (i4 != this.currentIndex) {
                this.nextIndex--;
            }
            this.currentIndex = INDEX_ILLEGAL;
            IntSet intSet22 = this.set;
            intSet22.size--;
        }

        public void reset() {
            this.currentIndex = INDEX_ILLEGAL;
            this.nextIndex = -1;
            if (this.set.hasZeroValue) {
                this.hasNext = true;
            } else {
                findNextIndex();
            }
        }

        public IntArray toArray() {
            IntArray intArray = new IntArray(true, this.set.size);
            while (this.hasNext) {
                intArray.add(next());
            }
            return intArray;
        }
    }

    public IntSet() {
        this(51, 0.8f);
    }

    public IntSet(int i4) {
        this(i4, 0.8f);
    }

    public IntSet(int i4, float f4) {
        if (f4 <= 0.0f || f4 >= 1.0f) {
            throw new IllegalArgumentException(Application.s("\u0d53") + f4);
        }
        this.loadFactor = f4;
        int tableSize = ObjectSet.tableSize(i4, f4);
        this.threshold = (int) (tableSize * f4);
        int i5 = tableSize - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        this.keyTable = new int[tableSize];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IntSet(com.badlogic.gdx.utils.IntSet r5) {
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
            int r0 = r5.size
            r4.size = r0
            boolean r5 = r5.hasZeroValue
            r4.hasZeroValue = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.IntSet.<init>(com.badlogic.gdx.utils.IntSet):void");
    }

    private void addResize(int i4) {
        int[] iArr = this.keyTable;
        int place = place(i4);
        while (iArr[place] != 0) {
            place = (place + 1) & this.mask;
        }
        iArr[place] = i4;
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

    private void resize(int i4) {
        int length = this.keyTable.length;
        this.threshold = (int) (i4 * this.loadFactor);
        int i5 = i4 - 1;
        this.mask = i5;
        this.shift = Long.numberOfLeadingZeros(i5);
        int[] iArr = this.keyTable;
        this.keyTable = new int[i4];
        if (this.size > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = iArr[i6];
                if (i7 != 0) {
                    addResize(i7);
                }
            }
        }
    }

    public static IntSet with(int... iArr) {
        IntSet intSet = new IntSet();
        intSet.addAll(iArr);
        return intSet;
    }

    public boolean add(int i4) {
        if (i4 == 0) {
            if (this.hasZeroValue) {
                return false;
            }
            this.hasZeroValue = true;
            this.size++;
            return true;
        }
        int locateKey = locateKey(i4);
        if (locateKey >= 0) {
            return false;
        }
        int i5 = -(locateKey + 1);
        int[] iArr = this.keyTable;
        iArr[i5] = i4;
        int i6 = this.size + 1;
        this.size = i6;
        if (i6 >= this.threshold) {
            resize(iArr.length << 1);
        }
        return true;
    }

    public void addAll(IntArray intArray) {
        addAll(intArray.items, 0, intArray.size);
    }

    public void addAll(IntArray intArray, int i4, int i5) {
        if (i4 + i5 <= intArray.size) {
            addAll(intArray.items, i4, i5);
            return;
        }
        throw new IllegalArgumentException(Application.s("ൔ") + i4 + Application.s("ൕ") + i5 + Application.s("ൖ") + intArray.size);
    }

    public void addAll(IntSet intSet) {
        ensureCapacity(intSet.size);
        if (intSet.hasZeroValue) {
            add(0);
        }
        for (int i4 : intSet.keyTable) {
            if (i4 != 0) {
                add(i4);
            }
        }
    }

    public void addAll(int... iArr) {
        addAll(iArr, 0, iArr.length);
    }

    public void addAll(int[] iArr, int i4, int i5) {
        ensureCapacity(i5);
        int i6 = i5 + i4;
        while (i4 < i6) {
            add(iArr[i4]);
            i4++;
        }
    }

    public void clear() {
        if (this.size == 0) {
            return;
        }
        this.size = 0;
        Arrays.fill(this.keyTable, 0);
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

    public boolean contains(int i4) {
        return i4 == 0 ? this.hasZeroValue : locateKey(i4) >= 0;
    }

    public void ensureCapacity(int i4) {
        int tableSize = ObjectSet.tableSize(this.size + i4, this.loadFactor);
        if (this.keyTable.length < tableSize) {
            resize(tableSize);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IntSet)) {
            return false;
        }
        IntSet intSet = (IntSet) obj;
        if (intSet.size != this.size || intSet.hasZeroValue != this.hasZeroValue) {
            return false;
        }
        for (int i4 : this.keyTable) {
            if (i4 != 0 && !intSet.contains(i4)) {
                return false;
            }
        }
        return true;
    }

    public int first() {
        if (this.hasZeroValue) {
            return 0;
        }
        for (int i4 : this.keyTable) {
            if (i4 != 0) {
                return i4;
            }
        }
        throw new IllegalStateException(Application.s("ൗ"));
    }

    public int hashCode() {
        int i4 = this.size;
        for (int i5 : this.keyTable) {
            if (i5 != 0) {
                i4 += i5;
            }
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public IntSetIterator iterator() {
        if (Collections.allocateIterators) {
            return new IntSetIterator(this);
        }
        if (this.iterator1 == null) {
            this.iterator1 = new IntSetIterator(this);
            this.iterator2 = new IntSetIterator(this);
        }
        IntSetIterator intSetIterator = this.iterator1;
        if (intSetIterator.valid) {
            this.iterator2.reset();
            IntSetIterator intSetIterator2 = this.iterator2;
            intSetIterator2.valid = true;
            this.iterator1.valid = false;
            return intSetIterator2;
        }
        intSetIterator.reset();
        IntSetIterator intSetIterator3 = this.iterator1;
        intSetIterator3.valid = true;
        this.iterator2.valid = false;
        return intSetIterator3;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    protected int place(int i4) {
        return (int) ((i4 * (-7046029254386353131L)) >>> this.shift);
    }

    public boolean remove(int i4) {
        if (i4 == 0) {
            if (!this.hasZeroValue) {
                return false;
            }
            this.hasZeroValue = false;
            this.size--;
            return true;
        }
        int locateKey = locateKey(i4);
        if (locateKey < 0) {
            return false;
        }
        int[] iArr = this.keyTable;
        int i5 = this.mask;
        int i6 = locateKey + 1;
        while (true) {
            int i7 = i6 & i5;
            int i8 = iArr[i7];
            if (i8 == 0) {
                iArr[locateKey] = 0;
                this.size--;
                return true;
            }
            int place = place(i8);
            if (((i7 - place) & i5) > ((locateKey - place) & i5)) {
                iArr[locateKey] = i8;
                locateKey = i7;
            }
            i6 = i7 + 1;
        }
    }

    public void shrink(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(Application.s("൘") + i4);
        }
        int tableSize = ObjectSet.tableSize(i4, this.loadFactor);
        if (this.keyTable.length > tableSize) {
            resize(tableSize);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0035 -> B:9:0x0036). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r5 = this;
            int r0 = r5.size
            if (r0 != 0) goto Lb
            java.lang.String r0 = "൙"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)
            return r0
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 32
            r0.<init>(r1)
            r1 = 91
            r0.append(r1)
            int[] r1 = r5.keyTable
            int r2 = r1.length
            boolean r3 = r5.hasZeroValue
            if (r3 == 0) goto L28
            java.lang.String r3 = "൚"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r0.append(r3)
            goto L36
        L28:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L35
            r2 = r1[r3]
            if (r2 != 0) goto L32
            r2 = r3
            goto L28
        L32:
            r0.append(r2)
        L35:
            r2 = r3
        L36:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L4c
            r2 = r1[r3]
            if (r2 != 0) goto L3f
            goto L35
        L3f:
            java.lang.String r4 = "൛"
            java.lang.String r4 = com.google.android.play.core.common.Application.s(r4)
            r0.append(r4)
            r0.append(r2)
            goto L35
        L4c:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.IntSet.toString():java.lang.String");
    }
}
