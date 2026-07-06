package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.Array;

/* loaded from: classes.dex */
public class CumulativeDistribution<T> {
    private Array<CumulativeDistribution<T>.CumulativeValue> values = new Array<>(false, 10, CumulativeValue.class);

    /* loaded from: classes.dex */
    public class CumulativeValue {
        public float frequency;
        public float interval;
        public T value;

        public CumulativeValue(T t4, float f4, float f5) {
            this.value = t4;
            this.frequency = f4;
            this.interval = f5;
        }
    }

    public void add(T t4) {
        this.values.add(new CumulativeValue(t4, 0.0f, 0.0f));
    }

    public void add(T t4, float f4) {
        this.values.add(new CumulativeValue(t4, 0.0f, f4));
    }

    public void clear() {
        this.values.clear();
    }

    public void generate() {
        float f4 = 0.0f;
        int i4 = 0;
        while (true) {
            Array<CumulativeDistribution<T>.CumulativeValue> array = this.values;
            if (i4 >= array.size) {
                return;
            }
            CumulativeDistribution<T>.CumulativeValue[] cumulativeValueArr = array.items;
            f4 += cumulativeValueArr[i4].interval;
            cumulativeValueArr[i4].frequency = f4;
            i4++;
        }
    }

    public void generateNormalized() {
        float f4 = 0.0f;
        int i4 = 0;
        float f5 = 0.0f;
        int i5 = 0;
        while (true) {
            Array<CumulativeDistribution<T>.CumulativeValue> array = this.values;
            if (i5 >= array.size) {
                break;
            }
            f5 += array.items[i5].interval;
            i5++;
        }
        while (true) {
            Array<CumulativeDistribution<T>.CumulativeValue> array2 = this.values;
            if (i4 >= array2.size) {
                return;
            }
            CumulativeDistribution<T>.CumulativeValue[] cumulativeValueArr = array2.items;
            f4 += cumulativeValueArr[i4].interval / f5;
            cumulativeValueArr[i4].frequency = f4;
            i4++;
        }
    }

    public void generateUniform() {
        float f4 = 1.0f / this.values.size;
        int i4 = 0;
        while (true) {
            Array<CumulativeDistribution<T>.CumulativeValue> array = this.values;
            if (i4 >= array.size) {
                return;
            }
            CumulativeDistribution<T>.CumulativeValue[] cumulativeValueArr = array.items;
            cumulativeValueArr[i4].interval = f4;
            CumulativeDistribution<T>.CumulativeValue cumulativeValue = cumulativeValueArr[i4];
            i4++;
            cumulativeValue.frequency = i4 * f4;
        }
    }

    public float getInterval(int i4) {
        return this.values.items[i4].interval;
    }

    public T getValue(int i4) {
        return this.values.items[i4].value;
    }

    public void setInterval(int i4, float f4) {
        this.values.items[i4].interval = f4;
    }

    public void setInterval(T t4, float f4) {
        Array.ArrayIterator<CumulativeDistribution<T>.CumulativeValue> it = this.values.iterator();
        while (it.hasNext()) {
            CumulativeDistribution<T>.CumulativeValue next = it.next();
            if (next.value == t4) {
                next.interval = f4;
                return;
            }
        }
    }

    public int size() {
        return this.values.size;
    }

    public T value() {
        return value(MathUtils.random());
    }

    public T value(float f4) {
        int i4 = this.values.size - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = ((i4 - i5) / 2) + i5;
            float f5 = this.values.items[i6].frequency;
            if (f4 >= f5) {
                if (f4 <= f5) {
                    break;
                }
                i5 = i6 + 1;
            } else {
                i4 = i6 - 1;
            }
        }
        return this.values.items[i5].value;
    }
}
