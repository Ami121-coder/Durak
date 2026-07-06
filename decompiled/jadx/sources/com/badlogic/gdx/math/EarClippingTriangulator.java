package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.FloatArray;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.ShortArray;

/* loaded from: classes.dex */
public class EarClippingTriangulator {
    private static final int CONCAVE = -1;
    private static final int CONVEX = 1;
    private short[] indices;
    private int vertexCount;
    private float[] vertices;
    private final ShortArray indicesArray = new ShortArray();
    private final IntArray vertexTypes = new IntArray();
    private final ShortArray triangles = new ShortArray();

    private int classifyVertex(int i4) {
        short[] sArr = this.indices;
        int i5 = sArr[previousIndex(i4)] * 2;
        int i6 = sArr[i4] * 2;
        int i7 = sArr[nextIndex(i4)] * 2;
        float[] fArr = this.vertices;
        return computeSpannedAreaSign(fArr[i5], fArr[i5 + 1], fArr[i6], fArr[i6 + 1], fArr[i7], fArr[i7 + 1]);
    }

    private static int computeSpannedAreaSign(float f4, float f5, float f6, float f7, float f8, float f9) {
        return (int) Math.signum((f4 * (f9 - f7)) + (f6 * (f5 - f9)) + (f8 * (f7 - f5)));
    }

    private void cutEarTip(int i4) {
        short[] sArr = this.indices;
        ShortArray shortArray = this.triangles;
        shortArray.add(sArr[previousIndex(i4)]);
        shortArray.add(sArr[i4]);
        shortArray.add(sArr[nextIndex(i4)]);
        this.indicesArray.removeIndex(i4);
        this.vertexTypes.removeIndex(i4);
        this.vertexCount--;
    }

    private int findEarTip() {
        int i4 = this.vertexCount;
        for (int i5 = 0; i5 < i4; i5++) {
            if (isEarTip(i5)) {
                return i5;
            }
        }
        int[] iArr = this.vertexTypes.items;
        for (int i6 = 0; i6 < i4; i6++) {
            if (iArr[i6] != -1) {
                return i6;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isEarTip(int i4) {
        int i5;
        int[] iArr = this.vertexTypes.items;
        if (iArr[i4] == -1) {
            return false;
        }
        int previousIndex = previousIndex(i4);
        int nextIndex = nextIndex(i4);
        short[] sArr = this.indices;
        int i6 = sArr[previousIndex] * 2;
        int i7 = sArr[i4] * 2;
        int i8 = sArr[nextIndex] * 2;
        float[] fArr = this.vertices;
        float f4 = fArr[i6];
        int i9 = 1;
        float f5 = fArr[i6 + 1];
        float f6 = fArr[i7];
        float f7 = fArr[i7 + 1];
        float f8 = fArr[i8];
        float f9 = fArr[i8 + 1];
        int nextIndex2 = nextIndex(nextIndex);
        while (nextIndex2 != previousIndex) {
            if (iArr[nextIndex2] != i9) {
                int i10 = sArr[nextIndex2] * 2;
                float f10 = fArr[i10];
                float f11 = fArr[i10 + i9];
                i5 = i9;
                if (computeSpannedAreaSign(f8, f9, f4, f5, f10, f11) >= 0 && computeSpannedAreaSign(f4, f5, f6, f7, f10, f11) >= 0 && computeSpannedAreaSign(f6, f7, f8, f9, f10, f11) >= 0) {
                    return false;
                }
            } else {
                i5 = i9;
            }
            nextIndex2 = nextIndex(nextIndex2);
            i9 = i5;
        }
        return i9;
    }

    private int nextIndex(int i4) {
        return (i4 + 1) % this.vertexCount;
    }

    private int previousIndex(int i4) {
        if (i4 == 0) {
            i4 = this.vertexCount;
        }
        return i4 - 1;
    }

    private void triangulate() {
        int i4;
        int[] iArr = this.vertexTypes.items;
        while (true) {
            i4 = this.vertexCount;
            int i5 = 0;
            if (i4 <= 3) {
                break;
            }
            int findEarTip = findEarTip();
            cutEarTip(findEarTip);
            int previousIndex = previousIndex(findEarTip);
            if (findEarTip != this.vertexCount) {
                i5 = findEarTip;
            }
            iArr[previousIndex] = classifyVertex(previousIndex);
            iArr[i5] = classifyVertex(i5);
        }
        if (i4 == 3) {
            ShortArray shortArray = this.triangles;
            short[] sArr = this.indices;
            shortArray.add(sArr[0]);
            shortArray.add(sArr[1]);
            shortArray.add(sArr[2]);
        }
    }

    public ShortArray computeTriangles(FloatArray floatArray) {
        return computeTriangles(floatArray.items, 0, floatArray.size);
    }

    public ShortArray computeTriangles(float[] fArr) {
        return computeTriangles(fArr, 0, fArr.length);
    }

    public ShortArray computeTriangles(float[] fArr, int i4, int i5) {
        this.vertices = fArr;
        int i6 = i5 / 2;
        this.vertexCount = i6;
        int i7 = i4 / 2;
        ShortArray shortArray = this.indicesArray;
        shortArray.clear();
        shortArray.ensureCapacity(i6);
        shortArray.size = i6;
        short[] sArr = shortArray.items;
        this.indices = sArr;
        if (GeometryUtils.isClockwise(fArr, i4, i5)) {
            for (short s4 = 0; s4 < i6; s4 = (short) (s4 + 1)) {
                sArr[s4] = (short) (i7 + s4);
            }
        } else {
            int i8 = i6 - 1;
            for (int i9 = 0; i9 < i6; i9++) {
                sArr[i9] = (short) ((i7 + i8) - i9);
            }
        }
        IntArray intArray = this.vertexTypes;
        intArray.clear();
        intArray.ensureCapacity(i6);
        for (int i10 = 0; i10 < i6; i10++) {
            intArray.add(classifyVertex(i10));
        }
        ShortArray shortArray2 = this.triangles;
        shortArray2.clear();
        shortArray2.ensureCapacity(Math.max(0, i6 - 2) * 3);
        triangulate();
        return shortArray2;
    }
}
