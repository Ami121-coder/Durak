package com.badlogic.gdx.math;

import com.badlogic.gdx.math.Vector;
import com.badlogic.gdx.utils.Array;

/* loaded from: classes.dex */
public class BSpline<T extends Vector<T>> implements Path<T> {
    private static final float d6 = 0.16666667f;
    public boolean continuous;
    public T[] controlPoints;
    public int degree;
    public Array<T> knots;
    public int spanCount;
    private T tmp;
    private T tmp2;
    private T tmp3;

    public BSpline() {
    }

    public BSpline(T[] tArr, int i4, boolean z4) {
        set(tArr, i4, z4);
    }

    public static <T extends Vector<T>> T calculate(T t4, float f4, T[] tArr, int i4, boolean z4, T t5) {
        int length = tArr.length;
        if (!z4) {
            length -= i4;
        }
        float f5 = length * f4;
        int i5 = f4 >= 1.0f ? length - 1 : (int) f5;
        return (T) calculate(t4, i5, f5 - i5, tArr, i4, z4, t5);
    }

    public static <T extends Vector<T>> T calculate(T t4, int i4, float f4, T[] tArr, int i5, boolean z4, T t5) {
        if (i5 == 3) {
            return (T) cubic(t4, i4, f4, tArr, z4, t5);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends Vector<T>> T cubic(T t4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        if (!z4) {
            length -= 3;
        }
        float f5 = length * f4;
        int i4 = f4 >= 1.0f ? length - 1 : (int) f5;
        return (T) cubic(t4, i4, f5 - i4, tArr, z4, t5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Vector<T>> T cubic(T t4, int i4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        float f5 = 1.0f - f4;
        float f6 = f4 * f4;
        float f7 = f6 * f4;
        t4.set(tArr[i4]).scl((((f7 * 3.0f) - (6.0f * f6)) + 4.0f) * d6);
        if (z4 || i4 > 0) {
            t4.add(t5.set(tArr[((length + i4) - 1) % length]).scl(f5 * f5 * f5 * d6));
        }
        if (z4 || i4 < length - 1) {
            t4.add(t5.set(tArr[(i4 + 1) % length]).scl((((-3.0f) * f7) + (f6 * 3.0f) + (f4 * 3.0f) + 1.0f) * d6));
        }
        if (z4 || i4 < length - 2) {
            t4.add(t5.set(tArr[(i4 + 2) % length]).scl(f7 * d6));
        }
        return t4;
    }

    public static <T extends Vector<T>> T cubic_derivative(T t4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        if (!z4) {
            length -= 3;
        }
        float f5 = length * f4;
        int i4 = f4 >= 1.0f ? length - 1 : (int) f5;
        return (T) cubic(t4, i4, f5 - i4, tArr, z4, t5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Vector<T>> T cubic_derivative(T t4, int i4, float f4, T[] tArr, boolean z4, T t5) {
        int length = tArr.length;
        float f5 = 1.0f - f4;
        float f6 = f4 * f4;
        t4.set(tArr[i4]).scl((1.5f * f6) - (2.0f * f4));
        if (z4 || i4 > 0) {
            t4.add(t5.set(tArr[((length + i4) - 1) % length]).scl((-0.5f) * f5 * f5));
        }
        if (z4 || i4 < length - 1) {
            t4.add(t5.set(tArr[(i4 + 1) % length]).scl(((-1.5f) * f6) + f4 + 0.5f));
        }
        if (z4 || i4 < length - 2) {
            t4.add(t5.set(tArr[(i4 + 2) % length]).scl(f6 * 0.5f));
        }
        return t4;
    }

    public static <T extends Vector<T>> T derivative(T t4, float f4, T[] tArr, int i4, boolean z4, T t5) {
        int length = tArr.length;
        if (!z4) {
            length -= i4;
        }
        float f5 = length * f4;
        int i5 = f4 >= 1.0f ? length - 1 : (int) f5;
        return (T) derivative(t4, i5, f5 - i5, tArr, i4, z4, t5);
    }

    public static <T extends Vector<T>> T derivative(T t4, int i4, float f4, T[] tArr, int i5, boolean z4, T t5) {
        if (i5 == 3) {
            return (T) cubic_derivative(t4, i4, f4, tArr, z4, t5);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.badlogic.gdx.math.Path
    public float approxLength(int i4) {
        float f4 = 0.0f;
        for (int i5 = 0; i5 < i4; i5++) {
            this.tmp2.set(this.tmp3);
            valueAt((BSpline<T>) this.tmp3, i5 / (i4 - 1.0f));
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
        T t5 = this.knots.get(i4);
        T t7 = this.knots.get(i4 > 0 ? i4 - 1 : this.spanCount - 1);
        T t8 = this.knots.get((i4 + 1) % this.spanCount);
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
            i4 += (int) (this.degree * 0.5f);
        }
        return (T) derivative(t4, i4, f4, this.controlPoints, this.degree, z4, this.tmp);
    }

    @Override // com.badlogic.gdx.math.Path
    public float locate(T t4) {
        return approximate((BSpline<T>) t4);
    }

    public int nearest(T t4) {
        return nearest(t4, 0, this.spanCount);
    }

    public int nearest(T t4, int i4, int i5) {
        while (i4 < 0) {
            i4 += this.spanCount;
        }
        int i6 = i4 % this.spanCount;
        float dst2 = t4.dst2(this.knots.get(i6));
        for (int i7 = 1; i7 < i5; i7++) {
            int i8 = (i4 + i7) % this.spanCount;
            float dst22 = t4.dst2(this.knots.get(i8));
            if (dst22 < dst2) {
                i6 = i8;
                dst2 = dst22;
            }
        }
        return i6;
    }

    public BSpline set(T[] tArr, int i4, boolean z4) {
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
        this.degree = i4;
        this.continuous = z4;
        int length = tArr.length;
        if (!z4) {
            length -= i4;
        }
        this.spanCount = length;
        Array<T> array = this.knots;
        if (array == null) {
            this.knots = new Array<>(length);
        } else {
            array.clear();
            this.knots.ensureCapacity(this.spanCount);
        }
        for (int i5 = 0; i5 < this.spanCount; i5++) {
            this.knots.add(calculate(tArr[0].cpy(), z4 ? i5 : (int) (i5 + (i4 * 0.5f)), 0.0f, tArr, i4, z4, this.tmp));
        }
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
            i4 += (int) (this.degree * 0.5f);
        }
        return (T) calculate(t4, i4, f4, this.controlPoints, this.degree, z4, this.tmp);
    }
}
