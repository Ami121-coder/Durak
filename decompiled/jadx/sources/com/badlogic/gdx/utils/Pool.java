package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class Pool<T> {
    private final Array<T> freeObjects;
    public final int max;
    public int peak;

    /* loaded from: classes.dex */
    public interface Poolable {
        void reset();
    }

    public Pool() {
        this(16, Integer.MAX_VALUE);
    }

    public Pool(int i4) {
        this(i4, Integer.MAX_VALUE);
    }

    public Pool(int i4, int i5) {
        this.freeObjects = new Array<>(false, i4);
        this.max = i5;
    }

    public void clear() {
        Array<T> array = this.freeObjects;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            discard(array.get(i5));
        }
        array.clear();
    }

    protected void discard(T t4) {
        reset(t4);
    }

    public void fill(int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            Array<T> array = this.freeObjects;
            if (array.size < this.max) {
                array.add(newObject());
            }
        }
        this.peak = Math.max(this.peak, this.freeObjects.size);
    }

    public void free(T t4) {
        if (t4 == null) {
            throw new IllegalArgumentException(Application.s("ԃ"));
        }
        Array<T> array = this.freeObjects;
        if (array.size >= this.max) {
            discard(t4);
            return;
        }
        array.add(t4);
        this.peak = Math.max(this.peak, this.freeObjects.size);
        reset(t4);
    }

    public void freeAll(Array<T> array) {
        if (array == null) {
            throw new IllegalArgumentException(Application.s("Ԅ"));
        }
        Array<T> array2 = this.freeObjects;
        int i4 = this.max;
        int i5 = array.size;
        for (int i6 = 0; i6 < i5; i6++) {
            T t4 = array.get(i6);
            if (t4 != null) {
                if (array2.size < i4) {
                    array2.add(t4);
                    reset(t4);
                } else {
                    discard(t4);
                }
            }
        }
        this.peak = Math.max(this.peak, array2.size);
    }

    public int getFree() {
        return this.freeObjects.size;
    }

    protected abstract T newObject();

    public T obtain() {
        Array<T> array = this.freeObjects;
        return array.size == 0 ? newObject() : array.pop();
    }

    protected void reset(T t4) {
        if (t4 instanceof Poolable) {
            ((Poolable) t4).reset();
        }
    }
}
