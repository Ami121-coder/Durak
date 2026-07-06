package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ComparableTimSort {
    private static final boolean DEBUG = false;
    private static final int INITIAL_TMP_STORAGE_LENGTH = 256;
    private static final int MIN_GALLOP = 7;
    private static final int MIN_MERGE = 32;
    private Object[] a;
    private int minGallop;
    private final int[] runBase;
    private final int[] runLen;
    private int stackSize;
    private Object[] tmp;
    private int tmpCount;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComparableTimSort() {
        this.minGallop = 7;
        this.stackSize = 0;
        this.tmp = new Object[256];
        this.runBase = new int[40];
        this.runLen = new int[40];
    }

    private ComparableTimSort(Object[] objArr) {
        this.minGallop = 7;
        this.stackSize = 0;
        this.a = objArr;
        int length = objArr.length;
        this.tmp = new Object[length < 512 ? length >>> 1 : 256];
        int i4 = length < 120 ? 5 : length < 1542 ? 10 : length < 119151 ? 19 : 40;
        this.runBase = new int[i4];
        this.runLen = new int[i4];
    }

    private static void binarySort(Object[] objArr, int i4, int i5, int i6) {
        if (i6 == i4) {
            i6++;
        }
        while (i6 < i5) {
            Comparable comparable = (Comparable) objArr[i6];
            int i7 = i4;
            int i8 = i6;
            while (i7 < i8) {
                int i9 = (i7 + i8) >>> 1;
                if (comparable.compareTo(objArr[i9]) < 0) {
                    i8 = i9;
                } else {
                    i7 = i9 + 1;
                }
            }
            int i10 = i6 - i7;
            if (i10 != 1) {
                if (i10 != 2) {
                    System.arraycopy(objArr, i7, objArr, i7 + 1, i10);
                    objArr[i7] = comparable;
                    i6++;
                } else {
                    objArr[i7 + 2] = objArr[i7 + 1];
                }
            }
            objArr[i7 + 1] = objArr[i7];
            objArr[i7] = comparable;
            i6++;
        }
    }

    private static int countRunAndMakeAscending(Object[] objArr, int i4, int i5) {
        int i6 = i4 + 1;
        if (i6 == i5) {
            return 1;
        }
        int i7 = i4 + 2;
        if (((Comparable) objArr[i6]).compareTo(objArr[i4]) < 0) {
            while (i7 < i5 && ((Comparable) objArr[i7]).compareTo(objArr[i7 - 1]) < 0) {
                i7++;
            }
            reverseRange(objArr, i4, i7);
        } else {
            while (i7 < i5 && ((Comparable) objArr[i7]).compareTo(objArr[i7 - 1]) >= 0) {
                i7++;
            }
        }
        return i7 - i4;
    }

    private Object[] ensureCapacity(int i4) {
        this.tmpCount = Math.max(this.tmpCount, i4);
        if (this.tmp.length < i4) {
            int i5 = (i4 >> 1) | i4;
            int i6 = i5 | (i5 >> 2);
            int i7 = i6 | (i6 >> 4);
            int i8 = i7 | (i7 >> 8);
            int i9 = (i8 | (i8 >> 16)) + 1;
            if (i9 >= 0) {
                i4 = Math.min(i9, this.a.length >>> 1);
            }
            this.tmp = new Object[i4];
        }
        return this.tmp;
    }

    private static int gallopLeft(Comparable<Object> comparable, Object[] objArr, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9 = i4 + i6;
        if (comparable.compareTo(objArr[i9]) > 0) {
            int i10 = i5 - i6;
            int i11 = 0;
            int i12 = 1;
            while (i12 < i10 && comparable.compareTo(objArr[i9 + i12]) > 0) {
                int i13 = (i12 << 1) + 1;
                if (i13 <= 0) {
                    i11 = i12;
                    i12 = i10;
                } else {
                    int i14 = i12;
                    i12 = i13;
                    i11 = i14;
                }
            }
            if (i12 <= i10) {
                i10 = i12;
            }
            i7 = i11 + i6;
            i8 = i10 + i6;
        } else {
            int i15 = i6 + 1;
            int i16 = 0;
            int i17 = 1;
            while (i17 < i15 && comparable.compareTo(objArr[i9 - i17]) <= 0) {
                int i18 = (i17 << 1) + 1;
                if (i18 <= 0) {
                    i16 = i17;
                    i17 = i15;
                } else {
                    int i19 = i17;
                    i17 = i18;
                    i16 = i19;
                }
            }
            if (i17 <= i15) {
                i15 = i17;
            }
            int i20 = i6 - i15;
            int i21 = i6 - i16;
            i7 = i20;
            i8 = i21;
        }
        int i22 = i7 + 1;
        while (i22 < i8) {
            int i23 = ((i8 - i22) >>> 1) + i22;
            if (comparable.compareTo(objArr[i4 + i23]) > 0) {
                i22 = i23 + 1;
            } else {
                i8 = i23;
            }
        }
        return i8;
    }

    private static int gallopRight(Comparable<Object> comparable, Object[] objArr, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9 = i4 + i6;
        if (comparable.compareTo(objArr[i9]) < 0) {
            int i10 = i6 + 1;
            int i11 = 0;
            int i12 = 1;
            while (i12 < i10 && comparable.compareTo(objArr[i9 - i12]) < 0) {
                int i13 = (i12 << 1) + 1;
                if (i13 <= 0) {
                    i11 = i12;
                    i12 = i10;
                } else {
                    int i14 = i12;
                    i12 = i13;
                    i11 = i14;
                }
            }
            if (i12 <= i10) {
                i10 = i12;
            }
            i8 = i6 - i10;
            i7 = i6 - i11;
        } else {
            int i15 = i5 - i6;
            int i16 = 0;
            int i17 = 1;
            while (i17 < i15 && comparable.compareTo(objArr[i9 + i17]) >= 0) {
                int i18 = (i17 << 1) + 1;
                if (i18 <= 0) {
                    i16 = i17;
                    i17 = i15;
                } else {
                    int i19 = i17;
                    i17 = i18;
                    i16 = i19;
                }
            }
            if (i17 <= i15) {
                i15 = i17;
            }
            int i20 = i16 + i6;
            i7 = i6 + i15;
            i8 = i20;
        }
        int i21 = i8 + 1;
        while (i21 < i7) {
            int i22 = ((i7 - i21) >>> 1) + i21;
            if (comparable.compareTo(objArr[i4 + i22]) < 0) {
                i7 = i22;
            } else {
                i21 = i22 + 1;
            }
        }
        return i7;
    }

    private void mergeAt(int i4) {
        int[] iArr = this.runBase;
        int i5 = iArr[i4];
        int[] iArr2 = this.runLen;
        int i6 = iArr2[i4];
        int i7 = i4 + 1;
        int i8 = iArr[i7];
        int i9 = iArr2[i7];
        iArr2[i4] = i6 + i9;
        int i10 = this.stackSize;
        if (i4 == i10 - 3) {
            int i11 = i4 + 2;
            iArr[i7] = iArr[i11];
            iArr2[i7] = iArr2[i11];
        }
        this.stackSize = i10 - 1;
        Object[] objArr = this.a;
        int gallopRight = gallopRight((Comparable) objArr[i8], objArr, i5, i6, 0);
        int i12 = i5 + gallopRight;
        int i13 = i6 - gallopRight;
        if (i13 == 0) {
            return;
        }
        Object[] objArr2 = this.a;
        int gallopLeft = gallopLeft((Comparable) objArr2[(i12 + i13) - 1], objArr2, i8, i9, i9 - 1);
        if (gallopLeft == 0) {
            return;
        }
        if (i13 <= gallopLeft) {
            mergeLo(i12, i13, i8, gallopLeft);
        } else {
            mergeHi(i12, i13, i8, gallopLeft);
        }
    }

    private void mergeCollapse() {
        while (true) {
            int i4 = this.stackSize;
            if (i4 <= 1) {
                return;
            }
            int i5 = i4 - 2;
            if (i5 > 0) {
                int[] iArr = this.runLen;
                int i6 = iArr[i4 - 3];
                int i7 = iArr[i5];
                int i8 = iArr[i4 - 1];
                if (i6 <= i7 + i8) {
                    if (i6 < i8) {
                        i5 = i4 - 3;
                    }
                    mergeAt(i5);
                }
            }
            int[] iArr2 = this.runLen;
            if (iArr2[i5] > iArr2[i4 - 1]) {
                return;
            } else {
                mergeAt(i5);
            }
        }
    }

    private void mergeForceCollapse() {
        while (true) {
            int i4 = this.stackSize;
            if (i4 <= 1) {
                return;
            }
            int i5 = i4 - 2;
            if (i5 > 0) {
                int[] iArr = this.runLen;
                if (iArr[i4 - 3] < iArr[i4 - 1]) {
                    i5 = i4 - 3;
                }
            }
            mergeAt(i5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
    
        r12 = r8 - gallopRight((java.lang.Comparable) r5[r9], r4, r18, r8, r8 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        if (r12 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        r2 = r2 - r12;
        r7 = r7 - r12;
        r8 = r8 - r12;
        java.lang.System.arraycopy(r4, r7 + 1, r4, r2 + 1, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        if (r8 != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        r12 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        r13 = r2 - 1;
        r14 = r9 - 1;
        r4[r2] = r5[r9];
        r2 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (r2 != 1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a2, code lost:
    
        r3 = r2 - gallopLeft((java.lang.Comparable) r4[r7], r5, 0, r2, r3 - 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ae, code lost:
    
        if (r3 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        r9 = r13 - r3;
        r13 = r14 - r3;
        r2 = r2 - r3;
        java.lang.System.arraycopy(r5, r13 + 1, r4, r9 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        if (r2 > 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c2, code lost:
    
        r13 = r9;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c9, code lost:
    
        r14 = r13 - 1;
        r15 = r7 - 1;
        r4[r13] = r4[r7];
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d3, code lost:
    
        if (r8 != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0101, code lost:
    
        r11 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0104, code lost:
    
        if (r12 < 7) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0109, code lost:
    
        if (r3 < 7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010b, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010f, code lost:
    
        if ((r3 | r12) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011b, code lost:
    
        r3 = r2;
        r2 = r14;
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0111, code lost:
    
        if (r11 >= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0113, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0108, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d5, code lost:
    
        r3 = r2;
        r12 = r14;
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00be, code lost:
    
        r3 = r2;
        r12 = r9;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c8, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a0, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x006d, code lost:
    
        r12 = r13;
        r9 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void mergeHi(int r18, int r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.ComparableTimSort.mergeHi(int, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        r6 = gallopRight((java.lang.Comparable) r0[r4], r1, r5, r13, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r6 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        java.lang.System.arraycopy(r1, r5, r0, r3, r6);
        r3 = r3 + r6;
        r5 = r5 + r6;
        r13 = r13 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r13 > 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        r7 = r3 + 1;
        r8 = r4 + 1;
        r0[r3] = r0[r4];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        if (r15 != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0084, code lost:
    
        r3 = gallopLeft((java.lang.Comparable) r1[r5], r0, r8, r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (r3 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        java.lang.System.arraycopy(r0, r8, r0, r7, r3);
        r4 = r7 + r3;
        r7 = r8 + r3;
        r15 = r15 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
    
        if (r15 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
    
        r7 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        r8 = r7 + 1;
        r9 = r5 + 1;
        r0[r7] = r1[r5];
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        if (r13 != 1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d0, code lost:
    
        r14 = r14 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r6 < 7) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d5, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d8, code lost:
    
        if (r3 < 7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00da, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00de, code lost:
    
        if ((r3 | r6) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e9, code lost:
    
        r3 = r8;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e0, code lost:
    
        if (r14 >= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e2, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00dc, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d7, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ac, code lost:
    
        r6 = r8;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0098, code lost:
    
        r6 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009f, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0082, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0044, code lost:
    
        r4 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void mergeLo(int r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.ComparableTimSort.mergeLo(int, int, int, int):void");
    }

    private static int minRunLength(int i4) {
        int i5 = 0;
        while (i4 >= 32) {
            i5 |= i4 & 1;
            i4 >>= 1;
        }
        return i4 + i5;
    }

    private void pushRun(int i4, int i5) {
        int[] iArr = this.runBase;
        int i6 = this.stackSize;
        iArr[i6] = i4;
        this.runLen[i6] = i5;
        this.stackSize = i6 + 1;
    }

    private static void rangeCheck(int i4, int i5, int i6) {
        if (i5 <= i6) {
            if (i5 < 0) {
                throw new ArrayIndexOutOfBoundsException(i5);
            }
            if (i6 > i4) {
                throw new ArrayIndexOutOfBoundsException(i6);
            }
            return;
        }
        throw new IllegalArgumentException(Application.s("\u0cff") + i5 + Application.s("ഀ") + i6 + Application.s("ഁ"));
    }

    private static void reverseRange(Object[] objArr, int i4, int i5) {
        int i6 = i5 - 1;
        while (i4 < i6) {
            Object obj = objArr[i4];
            objArr[i4] = objArr[i6];
            objArr[i6] = obj;
            i6--;
            i4++;
        }
    }

    static void sort(Object[] objArr) {
        sort(objArr, 0, objArr.length);
    }

    static void sort(Object[] objArr, int i4, int i5) {
        rangeCheck(objArr.length, i4, i5);
        int i6 = i5 - i4;
        if (i6 < 2) {
            return;
        }
        if (i6 < 32) {
            binarySort(objArr, i4, i5, countRunAndMakeAscending(objArr, i4, i5) + i4);
            return;
        }
        ComparableTimSort comparableTimSort = new ComparableTimSort(objArr);
        int minRunLength = minRunLength(i6);
        do {
            int countRunAndMakeAscending = countRunAndMakeAscending(objArr, i4, i5);
            if (countRunAndMakeAscending < minRunLength) {
                int i7 = i6 <= minRunLength ? i6 : minRunLength;
                binarySort(objArr, i4, i4 + i7, countRunAndMakeAscending + i4);
                countRunAndMakeAscending = i7;
            }
            comparableTimSort.pushRun(i4, countRunAndMakeAscending);
            comparableTimSort.mergeCollapse();
            i4 += countRunAndMakeAscending;
            i6 -= countRunAndMakeAscending;
        } while (i6 != 0);
        comparableTimSort.mergeForceCollapse();
    }

    public void doSort(Object[] objArr, int i4, int i5) {
        this.stackSize = 0;
        rangeCheck(objArr.length, i4, i5);
        int i6 = i5 - i4;
        if (i6 < 2) {
            return;
        }
        if (i6 < 32) {
            binarySort(objArr, i4, i5, countRunAndMakeAscending(objArr, i4, i5) + i4);
            return;
        }
        this.a = objArr;
        this.tmpCount = 0;
        int minRunLength = minRunLength(i6);
        do {
            int countRunAndMakeAscending = countRunAndMakeAscending(objArr, i4, i5);
            if (countRunAndMakeAscending < minRunLength) {
                int i7 = i6 <= minRunLength ? i6 : minRunLength;
                binarySort(objArr, i4, i4 + i7, countRunAndMakeAscending + i4);
                countRunAndMakeAscending = i7;
            }
            pushRun(i4, countRunAndMakeAscending);
            mergeCollapse();
            i4 += countRunAndMakeAscending;
            i6 -= countRunAndMakeAscending;
        } while (i6 != 0);
        mergeForceCollapse();
        this.a = null;
        Object[] objArr2 = this.tmp;
        int i8 = this.tmpCount;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr2[i9] = null;
        }
    }
}
