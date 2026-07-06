package com.badlogic.gdx.utils;

import java.util.Comparator;

/* loaded from: classes.dex */
public class QuickSelect<T> {
    private T[] array;
    private Comparator<? super T> comp;

    private int medianOfThreePivot(int i4, int i5) {
        T[] tArr = this.array;
        T t4 = tArr[i4];
        int i6 = (i4 + i5) / 2;
        T t5 = tArr[i6];
        T t7 = tArr[i5];
        return this.comp.compare(t4, t5) > 0 ? this.comp.compare(t5, t7) > 0 ? i6 : this.comp.compare(t4, t7) > 0 ? i5 : i4 : this.comp.compare(t4, t7) > 0 ? i4 : this.comp.compare(t5, t7) > 0 ? i5 : i6;
    }

    private int partition(int i4, int i5, int i6) {
        T t4 = this.array[i6];
        swap(i5, i6);
        int i7 = i4;
        while (i4 < i5) {
            if (this.comp.compare(this.array[i4], t4) < 0) {
                swap(i7, i4);
                i7++;
            }
            i4++;
        }
        swap(i5, i7);
        return i7;
    }

    private int recursiveSelect(int i4, int i5, int i6) {
        if (i4 == i5) {
            return i4;
        }
        int partition = partition(i4, i5, medianOfThreePivot(i4, i5));
        int i7 = (partition - i4) + 1;
        return i7 == i6 ? partition : i6 < i7 ? recursiveSelect(i4, partition - 1, i6) : recursiveSelect(partition + 1, i5, i6 - i7);
    }

    private void swap(int i4, int i5) {
        T[] tArr = this.array;
        T t4 = tArr[i4];
        tArr[i4] = tArr[i5];
        tArr[i5] = t4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int select(T[] tArr, Comparator<T> comparator, int i4, int i5) {
        this.array = tArr;
        this.comp = comparator;
        return recursiveSelect(0, i5 - 1, i4);
    }
}
