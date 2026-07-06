package com.badlogic.gdx.utils;

/* loaded from: classes.dex */
public abstract class FlushablePool<T> extends Pool<T> {
    protected Array<T> obtained;

    public FlushablePool() {
        this.obtained = new Array<>();
    }

    public FlushablePool(int i4) {
        super(i4);
        this.obtained = new Array<>();
    }

    public FlushablePool(int i4, int i5) {
        super(i4, i5);
        this.obtained = new Array<>();
    }

    public void flush() {
        super.freeAll(this.obtained);
        this.obtained.clear();
    }

    @Override // com.badlogic.gdx.utils.Pool
    public void free(T t4) {
        this.obtained.removeValue(t4, true);
        super.free(t4);
    }

    @Override // com.badlogic.gdx.utils.Pool
    public void freeAll(Array<T> array) {
        this.obtained.removeAll(array, true);
        super.freeAll(array);
    }

    @Override // com.badlogic.gdx.utils.Pool
    public T obtain() {
        T t4 = (T) super.obtain();
        this.obtained.add(t4);
        return t4;
    }
}
