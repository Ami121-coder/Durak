package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.BooleanArray;
import com.badlogic.gdx.utils.FloatArray;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.ShortArray;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class DelaunayTriangulator {
    private static final int COMPLETE = 1;
    private static final float EPSILON = 1.0E-6f;
    private static final int INCOMPLETE = 2;
    private static final int INSIDE = 0;
    private float[] sortedPoints;
    private final IntArray quicksortStack = new IntArray();
    private final ShortArray triangles = new ShortArray(false, 16);
    private final ShortArray originalIndices = new ShortArray(false, 0);
    private final IntArray edges = new IntArray();
    private final BooleanArray complete = new BooleanArray(false, 16);
    private final float[] superTriangle = new float[6];
    private final Vector2 centroid = new Vector2();

    private int circumCircle(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12;
        float f13;
        float f14;
        float abs = Math.abs(f7 - f9);
        float abs2 = Math.abs(f9 - f11);
        if (abs >= 1.0E-6f) {
            float f15 = (-(f8 - f6)) / (f9 - f7);
            float f16 = (f6 + f8) / 2.0f;
            float f17 = (f7 + f9) / 2.0f;
            if (abs2 < 1.0E-6f) {
                f12 = (f10 + f8) / 2.0f;
            } else {
                float f18 = (-(f10 - f8)) / (f11 - f9);
                f12 = ((((f15 * f16) - (((f10 + f8) / 2.0f) * f18)) + ((f11 + f9) / 2.0f)) - f17) / (f15 - f18);
            }
            f13 = f17 + (f15 * (f12 - f16));
            f14 = f12;
        } else {
            if (abs2 < 1.0E-6f) {
                return 2;
            }
            f14 = (f6 + f8) / 2.0f;
            f13 = (((-(f10 - f8)) / (f11 - f9)) * (f14 - ((f10 + f8) / 2.0f))) + ((f11 + f9) / 2.0f);
        }
        float f19 = f8 - f14;
        float f20 = f9 - f13;
        float f21 = (f19 * f19) + (f20 * f20);
        float f22 = f4 - f14;
        float f23 = f22 * f22;
        float f24 = f5 - f13;
        if (((f24 * f24) + f23) - f21 <= 1.0E-6f) {
            return 0;
        }
        return (f4 <= f14 || f23 <= f21) ? 2 : 1;
    }

    private int quicksortPartition(float[] fArr, int i4, int i5, short[] sArr) {
        float f4;
        float f5 = fArr[i4];
        int i6 = i4 + 2;
        while (i6 < i5) {
            while (i6 < i5 && fArr[i6] <= f5) {
                i6 += 2;
            }
            while (true) {
                f4 = fArr[i5];
                if (f4 <= f5) {
                    break;
                }
                i5 -= 2;
            }
            if (i6 < i5) {
                float f6 = fArr[i6];
                fArr[i6] = f4;
                fArr[i5] = f6;
                int i7 = i6 + 1;
                float f7 = fArr[i7];
                int i8 = i5 + 1;
                fArr[i7] = fArr[i8];
                fArr[i8] = f7;
                int i9 = i6 / 2;
                short s4 = sArr[i9];
                int i10 = i5 / 2;
                sArr[i9] = sArr[i10];
                sArr[i10] = s4;
            }
        }
        float f8 = fArr[i5];
        if (f5 > f8) {
            fArr[i4] = f8;
            fArr[i5] = f5;
            int i11 = i4 + 1;
            float f9 = fArr[i11];
            int i12 = i5 + 1;
            fArr[i11] = fArr[i12];
            fArr[i12] = f9;
            int i13 = i4 / 2;
            short s5 = sArr[i13];
            int i14 = i5 / 2;
            sArr[i13] = sArr[i14];
            sArr[i14] = s5;
        }
        return i5;
    }

    private void sort(float[] fArr, int i4) {
        int i5 = i4 / 2;
        this.originalIndices.clear();
        this.originalIndices.ensureCapacity(i5);
        short[] sArr = this.originalIndices.items;
        for (short s4 = 0; s4 < i5; s4 = (short) (s4 + 1)) {
            sArr[s4] = s4;
        }
        IntArray intArray = this.quicksortStack;
        intArray.add(0);
        intArray.add(i4 - 2);
        while (intArray.size > 0) {
            int pop = intArray.pop();
            int pop2 = intArray.pop();
            if (pop > pop2) {
                int quicksortPartition = quicksortPartition(fArr, pop2, pop, sArr);
                int i6 = quicksortPartition - pop2;
                int i7 = pop - quicksortPartition;
                if (i6 > i7) {
                    intArray.add(pop2);
                    intArray.add(quicksortPartition - 2);
                }
                intArray.add(quicksortPartition + 2);
                intArray.add(pop);
                if (i7 >= i6) {
                    intArray.add(pop2);
                    intArray.add(quicksortPartition - 2);
                }
            }
        }
    }

    public ShortArray computeTriangles(FloatArray floatArray, boolean z4) {
        return computeTriangles(floatArray.items, 0, floatArray.size, z4);
    }

    public ShortArray computeTriangles(float[] fArr, int i4, int i5, boolean z4) {
        float[] fArr2;
        int i6;
        int i7;
        int i8;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float[] fArr3;
        int i9;
        int i10;
        boolean[] zArr;
        short[] sArr;
        int i11;
        IntArray intArray;
        float[] fArr4;
        ShortArray shortArray;
        BooleanArray booleanArray;
        if (i5 > 32767) {
            throw new IllegalArgumentException(Application.s("ૺ"));
        }
        ShortArray shortArray2 = this.triangles;
        shortArray2.clear();
        if (i5 < 6) {
            return shortArray2;
        }
        shortArray2.ensureCapacity(i5);
        int i12 = 0;
        if (z4) {
            fArr2 = fArr;
            i6 = i4;
        } else {
            float[] fArr5 = this.sortedPoints;
            if (fArr5 == null || fArr5.length < i5) {
                this.sortedPoints = new float[i5];
            }
            System.arraycopy(fArr, i4, this.sortedPoints, 0, i5);
            float[] fArr6 = this.sortedPoints;
            sort(fArr6, i5);
            fArr2 = fArr6;
            i6 = 0;
        }
        int i13 = i6 + i5;
        float f10 = fArr2[0];
        int i14 = 1;
        float f11 = fArr2[1];
        float f12 = f10;
        float f13 = f11;
        for (int i15 = i6 + 2; i15 < i13; i15 += 2) {
            float f14 = fArr2[i15];
            if (f14 < f12) {
                f12 = f14;
            }
            if (f14 > f10) {
                f10 = f14;
            }
            float f15 = fArr2[i15 + 1];
            if (f15 < f11) {
                f11 = f15;
            }
            if (f15 > f13) {
                f13 = f15;
            }
        }
        float f16 = f10 - f12;
        float f17 = f13 - f11;
        if (f16 <= f17) {
            f16 = f17;
        }
        float f18 = f16 * 20.0f;
        float f19 = (f10 + f12) / 2.0f;
        float f20 = (f13 + f11) / 2.0f;
        float[] fArr7 = this.superTriangle;
        fArr7[0] = f19 - f18;
        float f21 = f20 - f18;
        fArr7[1] = f21;
        fArr7[2] = f19;
        fArr7[3] = f20 + f18;
        fArr7[4] = f19 + f18;
        fArr7[5] = f21;
        IntArray intArray2 = this.edges;
        intArray2.ensureCapacity(i5 / 2);
        BooleanArray booleanArray2 = this.complete;
        booleanArray2.clear();
        booleanArray2.ensureCapacity(i5);
        shortArray2.add(i13);
        shortArray2.add(i13 + 2);
        shortArray2.add(i13 + 4);
        booleanArray2.add(false);
        int i16 = i6;
        while (i16 < i13) {
            float f22 = fArr2[i16];
            float f23 = fArr2[i16 + 1];
            short[] sArr2 = shortArray2.items;
            boolean[] zArr2 = booleanArray2.items;
            int i17 = shortArray2.size - i14;
            while (i17 >= 0) {
                int i18 = i17 / 3;
                if (zArr2[i18]) {
                    zArr = zArr2;
                    sArr = sArr2;
                    i11 = i16;
                    booleanArray = booleanArray2;
                    fArr4 = fArr7;
                    shortArray = shortArray2;
                    fArr3 = fArr2;
                    i8 = i6;
                    i9 = i13;
                    i10 = i17;
                    intArray = intArray2;
                } else {
                    int i19 = i17 - 2;
                    short s4 = sArr2[i19];
                    short s5 = sArr2[i17 - 1];
                    i8 = i6;
                    short s6 = sArr2[i17];
                    if (s4 >= i13) {
                        int i20 = s4 - i13;
                        float f24 = fArr7[i20];
                        f5 = fArr7[i20 + 1];
                        f4 = f24;
                    } else {
                        f4 = fArr2[s4];
                        f5 = fArr2[s4 + 1];
                    }
                    if (s5 >= i13) {
                        int i21 = s5 - i13;
                        float f25 = fArr7[i21];
                        f7 = fArr7[i21 + 1];
                        f6 = f25;
                    } else {
                        f6 = fArr2[s5];
                        f7 = fArr2[s5 + 1];
                    }
                    if (s6 >= i13) {
                        int i22 = s6 - i13;
                        float f26 = fArr7[i22];
                        f9 = fArr7[i22 + 1];
                        f8 = f26;
                    } else {
                        f8 = fArr2[s6];
                        f9 = fArr2[s6 + 1];
                    }
                    fArr3 = fArr2;
                    i9 = i13;
                    i10 = i17;
                    zArr = zArr2;
                    float f27 = f4;
                    sArr = sArr2;
                    i11 = i16;
                    BooleanArray booleanArray3 = booleanArray2;
                    ShortArray shortArray3 = shortArray2;
                    intArray = intArray2;
                    float f28 = f8;
                    fArr4 = fArr7;
                    int circumCircle = circumCircle(f22, f23, f27, f5, f6, f7, f28, f9);
                    if (circumCircle != 0) {
                        if (circumCircle == 1) {
                            zArr[i18] = true;
                        }
                        shortArray = shortArray3;
                        booleanArray = booleanArray3;
                    } else {
                        intArray.add(s4, s5, s5, s6);
                        intArray.add(s6, s4);
                        shortArray = shortArray3;
                        shortArray.removeRange(i19, i10);
                        booleanArray = booleanArray3;
                        booleanArray.removeIndex(i18);
                    }
                }
                i17 = i10 - 3;
                i6 = i8;
                booleanArray2 = booleanArray;
                intArray2 = intArray;
                sArr2 = sArr;
                fArr7 = fArr4;
                fArr2 = fArr3;
                i13 = i9;
                zArr2 = zArr;
                i16 = i11;
                shortArray2 = shortArray;
            }
            int i23 = i16;
            BooleanArray booleanArray4 = booleanArray2;
            float[] fArr8 = fArr7;
            ShortArray shortArray4 = shortArray2;
            float[] fArr9 = fArr2;
            int i24 = i6;
            int i25 = i13;
            IntArray intArray3 = intArray2;
            int[] iArr = intArray3.items;
            int i26 = intArray3.size;
            int i27 = 0;
            while (i27 < i26) {
                int i28 = iArr[i27];
                if (i28 != -1) {
                    int i29 = i27 + 1;
                    int i30 = iArr[i29];
                    boolean z5 = false;
                    for (int i31 = i27 + 2; i31 < i26; i31 += 2) {
                        if (i28 == iArr[i31 + 1] && i30 == iArr[i31]) {
                            iArr[i31] = -1;
                            z5 = true;
                        }
                    }
                    if (!z5) {
                        shortArray4.add(i28);
                        shortArray4.add(iArr[i29]);
                        i7 = i23;
                        shortArray4.add(i7);
                        booleanArray4.add(false);
                        i27 += 2;
                        i23 = i7;
                    }
                }
                i7 = i23;
                i27 += 2;
                i23 = i7;
            }
            intArray3.clear();
            i6 = i24;
            booleanArray2 = booleanArray4;
            i12 = 0;
            intArray2 = intArray3;
            fArr7 = fArr8;
            fArr2 = fArr9;
            i13 = i25;
            i14 = 1;
            shortArray2 = shortArray4;
            i16 = i23 + 2;
        }
        ShortArray shortArray5 = shortArray2;
        int i32 = i12;
        int i33 = i6;
        int i34 = i13;
        short[] sArr3 = shortArray5.items;
        int i35 = shortArray5.size - 1;
        while (i35 >= 0) {
            int i36 = i34;
            if (sArr3[i35] >= i36 || sArr3[i35 - 1] >= i36 || sArr3[i35 - 2] >= i36) {
                shortArray5.removeIndex(i35);
                shortArray5.removeIndex(i35 - 1);
                shortArray5.removeIndex(i35 - 2);
            }
            i35 -= 3;
            i34 = i36;
        }
        if (!z4) {
            short[] sArr4 = this.originalIndices.items;
            int i37 = shortArray5.size;
            for (int i38 = i32; i38 < i37; i38++) {
                sArr3[i38] = (short) (sArr4[sArr3[i38] / 2] * 2);
            }
        }
        if (i33 == 0) {
            int i39 = shortArray5.size;
            for (int i40 = i32; i40 < i39; i40++) {
                sArr3[i40] = (short) (sArr3[i40] / 2);
            }
        } else {
            int i41 = shortArray5.size;
            for (int i42 = i32; i42 < i41; i42++) {
                sArr3[i42] = (short) ((sArr3[i42] - i33) / 2);
            }
        }
        return shortArray5;
    }

    public ShortArray computeTriangles(float[] fArr, boolean z4) {
        return computeTriangles(fArr, 0, fArr.length, z4);
    }

    public void trim(ShortArray shortArray, float[] fArr, float[] fArr2, int i4, int i5) {
        short[] sArr = shortArray.items;
        for (int i6 = shortArray.size - 1; i6 >= 0; i6 -= 3) {
            int i7 = i6 - 2;
            int i8 = sArr[i7] * 2;
            int i9 = i6 - 1;
            int i10 = sArr[i9] * 2;
            int i11 = sArr[i6] * 2;
            GeometryUtils.triangleCentroid(fArr[i8], fArr[i8 + 1], fArr[i10], fArr[i10 + 1], fArr[i11], fArr[i11 + 1], this.centroid);
            Vector2 vector2 = this.centroid;
            if (!Intersector.isPointInPolygon(fArr2, i4, i5, vector2.f8838x, vector2.f8839y)) {
                shortArray.removeIndex(i6);
                shortArray.removeIndex(i9);
                shortArray.removeIndex(i7);
            }
        }
    }
}
