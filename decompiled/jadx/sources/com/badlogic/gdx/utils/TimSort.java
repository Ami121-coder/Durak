package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class TimSort<T> {
    private static final boolean DEBUG = false;
    private static final int INITIAL_TMP_STORAGE_LENGTH = 256;
    private static final int MIN_GALLOP = 7;
    private static final int MIN_MERGE = 32;
    private T[] a;

    /* renamed from: c, reason: collision with root package name */
    private Comparator<? super T> f8854c;
    private int minGallop;
    private final int[] runBase;
    private final int[] runLen;
    private int stackSize;
    private T[] tmp;
    private int tmpCount;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TimSort() {
        this.minGallop = 7;
        this.stackSize = 0;
        this.tmp = (T[]) new Object[256];
        this.runBase = new int[40];
        this.runLen = new int[40];
    }

    private TimSort(T[] tArr, Comparator<? super T> comparator) {
        this.minGallop = 7;
        this.stackSize = 0;
        this.a = tArr;
        this.f8854c = comparator;
        int length = tArr.length;
        this.tmp = (T[]) new Object[length < 512 ? length >>> 1 : 256];
        int i4 = length < 120 ? 5 : length < 1542 ? 10 : length < 119151 ? 19 : 40;
        this.runBase = new int[i4];
        this.runLen = new int[i4];
    }

    private static <T> void binarySort(T[] tArr, int i4, int i5, int i6, Comparator<? super T> comparator) {
        if (i6 == i4) {
            i6++;
        }
        while (i6 < i5) {
            T t4 = tArr[i6];
            int i7 = i4;
            int i8 = i6;
            while (i7 < i8) {
                int i9 = (i7 + i8) >>> 1;
                if (comparator.compare(t4, tArr[i9]) < 0) {
                    i8 = i9;
                } else {
                    i7 = i9 + 1;
                }
            }
            int i10 = i6 - i7;
            if (i10 != 1) {
                if (i10 != 2) {
                    System.arraycopy(tArr, i7, tArr, i7 + 1, i10);
                    tArr[i7] = t4;
                    i6++;
                } else {
                    tArr[i7 + 2] = tArr[i7 + 1];
                }
            }
            tArr[i7 + 1] = tArr[i7];
            tArr[i7] = t4;
            i6++;
        }
    }

    private static <T> int countRunAndMakeAscending(T[] tArr, int i4, int i5, Comparator<? super T> comparator) {
        int i6 = i4 + 1;
        if (i6 == i5) {
            return 1;
        }
        int i7 = i4 + 2;
        if (comparator.compare(tArr[i6], tArr[i4]) < 0) {
            while (i7 < i5 && comparator.compare(tArr[i7], tArr[i7 - 1]) < 0) {
                i7++;
            }
            reverseRange(tArr, i4, i7);
        } else {
            while (i7 < i5 && comparator.compare(tArr[i7], tArr[i7 - 1]) >= 0) {
                i7++;
            }
        }
        return i7 - i4;
    }

    private T[] ensureCapacity(int i4) {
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
            this.tmp = (T[]) new Object[i4];
        }
        return this.tmp;
    }

    private static <T> int gallopLeft(T t4, T[] tArr, int i4, int i5, int i6, Comparator<? super T> comparator) {
        int i7;
        int i8;
        int i9 = i4 + i6;
        if (comparator.compare(t4, tArr[i9]) > 0) {
            int i10 = i5 - i6;
            int i11 = 0;
            int i12 = 1;
            while (i12 < i10 && comparator.compare(t4, tArr[i9 + i12]) > 0) {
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
            while (i17 < i15 && comparator.compare(t4, tArr[i9 - i17]) <= 0) {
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
            if (comparator.compare(t4, tArr[i4 + i23]) > 0) {
                i22 = i23 + 1;
            } else {
                i8 = i23;
            }
        }
        return i8;
    }

    private static <T> int gallopRight(T t4, T[] tArr, int i4, int i5, int i6, Comparator<? super T> comparator) {
        int i7;
        int i8;
        int i9 = i4 + i6;
        if (comparator.compare(t4, tArr[i9]) < 0) {
            int i10 = i6 + 1;
            int i11 = 0;
            int i12 = 1;
            while (i12 < i10 && comparator.compare(t4, tArr[i9 - i12]) < 0) {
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
            while (i17 < i15 && comparator.compare(t4, tArr[i9 + i17]) >= 0) {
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
            if (comparator.compare(t4, tArr[i4 + i22]) < 0) {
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
        T[] tArr = this.a;
        int gallopRight = gallopRight(tArr[i8], tArr, i5, i6, 0, this.f8854c);
        int i12 = i5 + gallopRight;
        int i13 = i6 - gallopRight;
        if (i13 == 0) {
            return;
        }
        T[] tArr2 = this.a;
        int gallopLeft = gallopLeft(tArr2[(i12 + i13) - 1], tArr2, i8, i9, i9 - 1, this.f8854c);
        if (gallopLeft == 0) {
            return;
        }
        if (i13 <= gallopLeft) {
            mergeLo(i12, i13, i8, gallopLeft);
        } else {
            mergeHi(i12, i13, i8, gallopLeft);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r1[r0 - 4] <= (r1[r2] + r1[r0 - 3])) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r1[r0 - 3] > (r1[r2] + r1[r0 - 1])) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        r1 = r6.runLen;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r1[r0 - 3] >= r1[r0 - 1]) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        r2 = r0 - 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void mergeCollapse() {
        /*
            r6 = this;
        L0:
            int r0 = r6.stackSize
            r1 = 1
            if (r0 <= r1) goto L48
            int r2 = r0 + (-2)
            if (r2 < r1) goto L18
            int[] r1 = r6.runLen
            int r3 = r0 + (-3)
            r3 = r1[r3]
            r4 = r1[r2]
            int r5 = r0 + (-1)
            r1 = r1[r5]
            int r4 = r4 + r1
            if (r3 <= r4) goto L2a
        L18:
            r1 = 2
            if (r2 < r1) goto L39
            int[] r1 = r6.runLen
            int r3 = r0 + (-4)
            r3 = r1[r3]
            r4 = r1[r2]
            int r5 = r0 + (-3)
            r1 = r1[r5]
            int r4 = r4 + r1
            if (r3 > r4) goto L39
        L2a:
            int[] r1 = r6.runLen
            int r3 = r0 + (-3)
            r3 = r1[r3]
            int r4 = r0 + (-1)
            r1 = r1[r4]
            if (r3 >= r1) goto L44
            int r2 = r0 + (-3)
            goto L44
        L39:
            int[] r1 = r6.runLen
            r3 = r1[r2]
            int r0 = r0 + (-1)
            r0 = r1[r0]
            if (r3 <= r0) goto L44
            goto L48
        L44:
            r6.mergeAt(r2)
            goto L0
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.TimSort.mergeCollapse():void");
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

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        r12 = r1;
        r13 = r2;
        r14 = r3;
        r15 = r4;
        r16 = r5;
        r17 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r6 = r15 - gallopRight(r8[r16], r7, r22, r15, r15 - 1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008d, code lost:
    
        if (r6 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008f, code lost:
    
        r12 = r12 - r6;
        r3 = r14 - r6;
        r4 = r15 - r6;
        java.lang.System.arraycopy(r7, r3 + 1, r7, r12 + 1, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        if (r4 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a4, code lost:
    
        r14 = r3;
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
    
        r2 = r13;
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        r6 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        r18 = r12 - 1;
        r19 = r16 - 1;
        r7[r12] = r8[r16];
        r12 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        if (r12 != 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        r1 = r12 - gallopLeft(r7[r14], r8, 0, r12, r13 - 2, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        if (r1 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cd, code lost:
    
        r2 = r18 - r1;
        r5 = r19 - r1;
        r3 = r12 - r1;
        java.lang.System.arraycopy(r8, r5 + 1, r7, r2 + 1, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00da, code lost:
    
        if (r3 > 1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        r18 = r2;
        r12 = r3;
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e9, code lost:
    
        r2 = r18 - 1;
        r3 = r14 - 1;
        r7[r18] = r7[r14];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        if (r15 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0128, code lost:
    
        r17 = r17 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012b, code lost:
    
        if (r6 < 7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012d, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0130, code lost:
    
        if (r1 < 7) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0132, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0136, code lost:
    
        if ((r1 | r5) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0145, code lost:
    
        r14 = r3;
        r13 = r12;
        r12 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0138, code lost:
    
        if (r17 >= 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013a, code lost:
    
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0134, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012f, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f5, code lost:
    
        r4 = r15;
        r5 = r16;
        r6 = r17;
        r20 = r12;
        r12 = r2;
        r2 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00dc, code lost:
    
        r12 = r2;
        r2 = r3;
        r3 = r14;
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e7, code lost:
    
        r16 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b2, code lost:
    
        r2 = r12;
        r3 = r14;
        r4 = r15;
        r6 = r17;
        r12 = r18;
        r5 = r19;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[EDGE_INSN: B:19:0x0076->B:20:0x0076 BREAK  A[LOOP:1: B:12:0x0040->B:72:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[LOOP:1: B:12:0x0040->B:72:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void mergeHi(int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.TimSort.mergeHi(int, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        r12 = r1;
        r13 = r2;
        r14 = r3;
        r15 = r4;
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        r9 = r6;
        r6 = gallopRight(r7[r15], r8, r6, r13, 0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (r6 == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        java.lang.System.arraycopy(r8, r9, r7, r14, r6);
        r1 = r14 + r6;
        r2 = r9 + r6;
        r3 = r13 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
    
        if (r3 > r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        r14 = r1;
        r9 = r2;
        r13 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        r6 = r2;
        r2 = r3;
        r9 = r10;
        r4 = r15;
        r5 = r16;
        r17 = r12;
        r12 = r1;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r5 = r14 + 1;
        r4 = r15 + 1;
        r7[r14] = r7[r15];
        r12 = r12 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a4, code lost:
    
        if (r12 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
    
        r15 = r4;
        r1 = gallopLeft(r8[r9], r7, r4, r12, 0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bd, code lost:
    
        if (r1 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bf, code lost:
    
        java.lang.System.arraycopy(r7, r15, r7, r5, r1);
        r2 = r5 + r1;
        r4 = r15 + r1;
        r3 = r12 - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        if (r3 != 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
    
        r5 = r2;
        r12 = r3;
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
    
        r2 = r5 + 1;
        r6 = r9 + 1;
        r7[r5] = r8[r9];
        r13 = r13 - 1;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e2, code lost:
    
        if (r13 != 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010c, code lost:
    
        r16 = r16 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010f, code lost:
    
        if (r6 < 7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0111, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0114, code lost:
    
        if (r1 < 7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0116, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011a, code lost:
    
        if ((r1 | r4) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        r14 = r2;
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011c, code lost:
    
        if (r16 >= 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011e, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0118, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0113, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e4, code lost:
    
        r1 = r12;
        r4 = r15;
        r5 = r16;
        r12 = r2;
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ca, code lost:
    
        r12 = r2;
        r1 = r3;
        r6 = r9;
        r2 = r13;
        r5 = r16;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d6, code lost:
    
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00a6, code lost:
    
        r6 = r9;
        r9 = r10;
        r1 = r12;
        r2 = r13;
        r12 = r5;
        r5 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x012f A[LOOP:1: B:12:0x0033->B:19:0x012f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[EDGE_INSN: B:20:0x006b->B:21:0x006b BREAK  A[LOOP:1: B:12:0x0033->B:19:0x012f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void mergeLo(int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.TimSort.mergeLo(int, int, int, int):void");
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
        throw new IllegalArgumentException(Application.s("\u0e8b") + i5 + Application.s("ຌ") + i6 + Application.s("ຍ"));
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

    static <T> void sort(T[] tArr, int i4, int i5, Comparator<? super T> comparator) {
        if (comparator == null) {
            Arrays.sort(tArr, i4, i5);
            return;
        }
        rangeCheck(tArr.length, i4, i5);
        int i6 = i5 - i4;
        if (i6 < 2) {
            return;
        }
        if (i6 < 32) {
            binarySort(tArr, i4, i5, countRunAndMakeAscending(tArr, i4, i5, comparator) + i4, comparator);
            return;
        }
        TimSort timSort = new TimSort(tArr, comparator);
        int minRunLength = minRunLength(i6);
        do {
            int countRunAndMakeAscending = countRunAndMakeAscending(tArr, i4, i5, comparator);
            if (countRunAndMakeAscending < minRunLength) {
                int i7 = i6 <= minRunLength ? i6 : minRunLength;
                binarySort(tArr, i4, i4 + i7, countRunAndMakeAscending + i4, comparator);
                countRunAndMakeAscending = i7;
            }
            timSort.pushRun(i4, countRunAndMakeAscending);
            timSort.mergeCollapse();
            i4 += countRunAndMakeAscending;
            i6 -= countRunAndMakeAscending;
        } while (i6 != 0);
        timSort.mergeForceCollapse();
    }

    static <T> void sort(T[] tArr, Comparator<? super T> comparator) {
        sort(tArr, 0, tArr.length, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void doSort(T[] tArr, Comparator<T> comparator, int i4, int i5) {
        this.stackSize = 0;
        rangeCheck(tArr.length, i4, i5);
        int i6 = i5 - i4;
        if (i6 < 2) {
            return;
        }
        if (i6 < 32) {
            binarySort(tArr, i4, i5, countRunAndMakeAscending(tArr, i4, i5, comparator) + i4, comparator);
            return;
        }
        this.a = tArr;
        this.f8854c = comparator;
        this.tmpCount = 0;
        int minRunLength = minRunLength(i6);
        do {
            int countRunAndMakeAscending = countRunAndMakeAscending(tArr, i4, i5, comparator);
            if (countRunAndMakeAscending < minRunLength) {
                int i7 = i6 <= minRunLength ? i6 : minRunLength;
                binarySort(tArr, i4, i4 + i7, countRunAndMakeAscending + i4, comparator);
                countRunAndMakeAscending = i7;
            }
            pushRun(i4, countRunAndMakeAscending);
            mergeCollapse();
            i4 += countRunAndMakeAscending;
            i6 -= countRunAndMakeAscending;
        } while (i6 != 0);
        mergeForceCollapse();
        this.a = null;
        this.f8854c = null;
        T[] tArr2 = this.tmp;
        int i8 = this.tmpCount;
        for (int i9 = 0; i9 < i8; i9++) {
            tArr2[i9] = null;
        }
    }
}
