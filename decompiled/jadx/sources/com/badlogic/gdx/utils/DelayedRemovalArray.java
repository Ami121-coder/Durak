package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.util.Comparator;

/* loaded from: classes.dex */
public class DelayedRemovalArray<T> extends Array<T> {
    private int clear;
    private int iterating;
    private IntArray remove;

    public DelayedRemovalArray() {
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(int i4) {
        super(i4);
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(Array array) {
        super(array);
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(Class cls) {
        super(cls);
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(boolean z4, int i4) {
        super(z4, i4);
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(boolean z4, int i4, Class cls) {
        super(z4, i4, cls);
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(boolean z4, T[] tArr, int i4, int i5) {
        super(z4, tArr, i4, i5);
        this.remove = new IntArray(0);
    }

    public DelayedRemovalArray(T[] tArr) {
        super(tArr);
        this.remove = new IntArray(0);
    }

    private void remove(int i4) {
        if (i4 < this.clear) {
            return;
        }
        int i5 = this.remove.size;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = this.remove.get(i6);
            if (i4 == i7) {
                return;
            }
            if (i4 < i7) {
                this.remove.insert(i6, i4);
                return;
            }
        }
        this.remove.add(i4);
    }

    public static <T> DelayedRemovalArray<T> with(T... tArr) {
        return new DelayedRemovalArray<>(tArr);
    }

    public void begin() {
        this.iterating++;
    }

    @Override // com.badlogic.gdx.utils.Array
    public void clear() {
        if (this.iterating > 0) {
            this.clear = this.size;
        } else {
            super.clear();
        }
    }

    public void end() {
        int i4 = this.iterating;
        if (i4 == 0) {
            throw new IllegalStateException(Application.s("ം"));
        }
        int i5 = i4 - 1;
        this.iterating = i5;
        if (i5 == 0) {
            int i6 = this.clear;
            if (i6 <= 0 || i6 != this.size) {
                int i7 = this.remove.size;
                for (int i8 = 0; i8 < i7; i8++) {
                    int pop = this.remove.pop();
                    if (pop >= this.clear) {
                        removeIndex(pop);
                    }
                }
                for (int i9 = this.clear - 1; i9 >= 0; i9--) {
                    removeIndex(i9);
                }
            } else {
                this.remove.clear();
                clear();
            }
            this.clear = 0;
        }
    }

    @Override // com.badlogic.gdx.utils.Array
    public void insert(int i4, T t4) {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.insert(i4, t4);
    }

    @Override // com.badlogic.gdx.utils.Array
    public void insertRange(int i4, int i5) {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.insertRange(i4, i5);
    }

    @Override // com.badlogic.gdx.utils.Array
    public T pop() {
        if (this.iterating <= 0) {
            return (T) super.pop();
        }
        throw new IllegalStateException(Application.s("ഃ"));
    }

    @Override // com.badlogic.gdx.utils.Array
    public T removeIndex(int i4) {
        if (this.iterating <= 0) {
            return (T) super.removeIndex(i4);
        }
        remove(i4);
        return get(i4);
    }

    @Override // com.badlogic.gdx.utils.Array
    public void removeRange(int i4, int i5) {
        if (this.iterating <= 0) {
            super.removeRange(i4, i5);
            return;
        }
        while (i5 >= i4) {
            remove(i5);
            i5--;
        }
    }

    @Override // com.badlogic.gdx.utils.Array
    public boolean removeValue(T t4, boolean z4) {
        if (this.iterating <= 0) {
            return super.removeValue(t4, z4);
        }
        int indexOf = indexOf(t4, z4);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // com.badlogic.gdx.utils.Array
    public void reverse() {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.reverse();
    }

    @Override // com.badlogic.gdx.utils.Array
    public void set(int i4, T t4) {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.set(i4, t4);
    }

    @Override // com.badlogic.gdx.utils.Array
    public T[] setSize(int i4) {
        if (this.iterating <= 0) {
            return (T[]) super.setSize(i4);
        }
        throw new IllegalStateException(Application.s("ഃ"));
    }

    @Override // com.badlogic.gdx.utils.Array
    public void shuffle() {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.shuffle();
    }

    @Override // com.badlogic.gdx.utils.Array
    public void sort() {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.sort();
    }

    @Override // com.badlogic.gdx.utils.Array
    public void sort(Comparator<? super T> comparator) {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.sort(comparator);
    }

    @Override // com.badlogic.gdx.utils.Array
    public void swap(int i4, int i5) {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.swap(i4, i5);
    }

    @Override // com.badlogic.gdx.utils.Array
    public void truncate(int i4) {
        if (this.iterating > 0) {
            throw new IllegalStateException(Application.s("ഃ"));
        }
        super.truncate(i4);
    }
}
