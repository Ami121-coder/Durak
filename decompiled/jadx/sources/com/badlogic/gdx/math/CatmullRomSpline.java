package com.badlogic.gdx.math;

import com.badlogic.gdx.math.Vector;

/* loaded from: classes.dex */
public class CatmullRomSpline<T extends Vector<T>> implements Path<T> {
    public boolean continuous;
    public T[] controlPoints;
    public int spanCount;
    private T tmp;
    private T tmp2;
    private T tmp3;

    public CatmullRomSpline() {
    }

    public CatmullRomSpline(T[] tArr, boolean z4) {
        set(tArr, z4);
    }

    public static <T extends Vector<T>> T calculate(T t4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        if (!z4) {
            length -= 3;
        }
        float f5 = length * f4;
        int i4 = f4 >= 1.0f ? length - 1 : (int) f5;
        return (T) calculate(t4, i4, f5 - i4, tArr, z4, t5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Vector<T>> T calculate(T t4, int i4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        float f5 = f4 * f4;
        float f6 = f5 * f4;
        t4.set(tArr[i4]).scl(((1.5f * f6) - (2.5f * f5)) + 1.0f);
        if (z4 || i4 > 0) {
            t4.add(t5.set(tArr[((length + i4) - 1) % length]).scl((((-0.5f) * f6) + f5) - (f4 * 0.5f)));
        }
        if (z4 || i4 < length - 1) {
            t4.add(t5.set(tArr[(i4 + 1) % length]).scl(((-1.5f) * f6) + (2.0f * f5) + (f4 * 0.5f)));
        }
        if (z4 || i4 < length - 2) {
            t4.add(t5.set(tArr[(i4 + 2) % length]).scl((f6 * 0.5f) - (f5 * 0.5f)));
        }
        return t4;
    }

    public static <T extends Vector<T>> T derivative(T t4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        if (!z4) {
            length -= 3;
        }
        float f5 = length * f4;
        int i4 = f4 >= 1.0f ? length - 1 : (int) f5;
        return (T) derivative(t4, i4, f5 - i4, tArr, z4, t5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Vector<T>> T derivative(T t4, int i4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        float f5 = f4 * f4;
        float f6 = -f4;
        float f7 = 4.5f * f5;
        t4.set(tArr[i4]).scl((5.0f * f6) + f7);
        if (z4 || i4 > 0) {
            t4.add(t5.set(tArr[((length + i4) - 1) % length]).scl(((2.0f * f4) - 0.5f) - (f5 * 1.5f)));
        }
        if (z4 || i4 < length - 1) {
            t4.add(t5.set(tArr[(i4 + 1) % length]).scl(((f4 * 4.0f) + 0.5f) - f7));
        }
        if (z4 || i4 < length - 2) {
            t4.add(t5.set(tArr[(i4 + 2) % length]).scl(f6 + (f5 * 1.5f)));
        }
        return t4;
    }

    @Override // com.badlogic.gdx.math.Path
    public float approxLength(int i4) {
        float f4 = 0.0f;
        for (int i5 = 0; i5 < i4; i5++) {
            this.tmp2.set(this.tmp3);
            valueAt((CatmullRomSpline<T>) this.tmp3, i5 / (i4 - 1.0f));
            if (i5 > 0) {
                f4 += this.tmp2.dst(this.tmp3);
            }
        }
        return f4;
    }

    @Override // com.badlogic.gdx.math.Path
    public float approximate(T t4) {
        return approximate(t4, nearest(t4));
    }

    public float approximate(T t4, int i4) {
        T[] tArr = this.controlPoints;
        T t5 = tArr[i4];
        T t7 = tArr[i4 > 0 ? i4 - 1 : this.spanCount - 1];
        T t8 = tArr[(i4 + 1) % this.spanCount];
        if (t4.dst2(t8) >= t4.dst2(t7)) {
            if (i4 <= 0) {
                i4 = this.spanCount;
            }
            i4--;
            t8 = t5;
            t5 = t7;
        }
        float dst2 = t5.dst2(t8);
        float dst22 = t4.dst2(t8);
        float dst23 = t4.dst2(t5);
        float sqrt = (float) Math.sqrt(dst2);
        return (i4 + MathUtils.clamp((sqrt - (((dst22 + dst2) - dst23) / (2.0f * sqrt))) / sqrt, 0.0f, 1.0f)) / this.spanCount;
    }

    public float approximate(T t4, int i4, int i5) {
        return approximate(t4, nearest(t4, i4, i5));
    }

    @Override // com.badlogic.gdx.math.Path
    public T derivativeAt(T t4, float f4) {
        int i4 = this.spanCount;
        float f5 = i4 * f4;
        int i5 = f4 >= 1.0f ? i4 - 1 : (int) f5;
        return derivativeAt(t4, i5, f5 - i5);
    }

    public T derivativeAt(T t4, int i4, float f4) {
        boolean z4 = this.continuous;
        if (!z4) {
            i4++;
        }
        return (T) derivative(t4, i4, f4, this.controlPoints, z4, this.tmp);
    }

    @Override // com.badlogic.gdx.math.Path
    public float locate(T t4) {
        return approximate((CatmullRomSpline<T>) t4);
    }

    public int nearest(T t4) {
        return nearest(t4, 0, this.spanCount);
    }

    public int nearest(T t4, int i4, int i5) {
        while (i4 < 0) {
            i4 += this.spanCount;
        }
        int i6 = i4 % this.spanCount;
        float dst2 = t4.dst2(this.controlPoints[i6]);
        for (int i7 = 1; i7 < i5; i7++) {
            int i8 = (i4 + i7) % this.spanCount;
            float dst22 = t4.dst2(this.controlPoints[i8]);
            if (dst22 < dst2) {
                i6 = i8;
                dst2 = dst22;
            }
        }
        return i6;
    }

    public CatmullRomSpline set(T[] tArr, boolean z4) {
        if (this.tmp == null) {
            this.tmp = (T) tArr[0].cpy();
        }
        if (this.tmp2 == null) {
            this.tmp2 = (T) tArr[0].cpy();
        }
        if (this.tmp3 == null) {
            this.tmp3 = (T) tArr[0].cpy();
        }
        this.controlPoints = tArr;
        this.continuous = z4;
        int length = tArr.length;
        if (!z4) {
            length -= 3;
        }
        this.spanCount = length;
        return this;
    }

    @Override // com.badlogic.gdx.math.Path
    public T valueAt(T t4, float f4) {
        int i4 = this.spanCount;
        float f5 = i4 * f4;
        int i5 = f4 >= 1.0f ? i4 - 1 : (int) f5;
        return valueAt(t4, i5, f5 - i5);
    }

    public T valueAt(T t4, int i4, float f4) {
        boolean z4 = this.continuous;
        if (!z4) {
            i4++;
        }
        return (T) calculate(t4, i4, f4, this.controlPoints, z4, this.tmp);
    }
}
