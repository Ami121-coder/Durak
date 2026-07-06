package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.ObjectSet;
import com.google.android.play.core.common.Application;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class OrderedSet<T> extends ObjectSet<T> {
    final Array<T> items;
    transient OrderedSetIterator iterator1;
    transient OrderedSetIterator iterator2;

    /* loaded from: classes.dex */
    public static class OrderedSetIterator<K> extends ObjectSet.ObjectSetIterator<K> {
        private Array<K> items;

        public OrderedSetIterator(OrderedSet<K> orderedSet) {
            super(orderedSet);
            this.items = orderedSet.items;
        }

        @Override // com.badlogic.gdx.utils.ObjectSet.ObjectSetIterator, java.util.Iterator
        public K next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ซ"));
            }
            K k4 = this.items.get(this.nextIndex);
            int i4 = this.nextIndex + 1;
            this.nextIndex = i4;
            this.hasNext = i4 < this.set.size;
            return k4;
        }

        @Override // com.badlogic.gdx.utils.ObjectSet.ObjectSetIterator, java.util.Iterator
        public void remove() {
            int i4 = this.nextIndex;
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("ฌ"));
            }
            int i5 = i4 - 1;
            this.nextIndex = i5;
            ((OrderedSet) this.set).removeIndex(i5);
        }

        @Override // com.badlogic.gdx.utils.ObjectSet.ObjectSetIterator
        public void reset() {
            this.nextIndex = 0;
            this.hasNext = this.set.size > 0;
        }

        @Override // com.badlogic.gdx.utils.ObjectSet.ObjectSetIterator
        public Array<K> toArray() {
            return toArray(new Array<>(true, this.set.size - this.nextIndex));
        }

        @Override // com.badlogic.gdx.utils.ObjectSet.ObjectSetIterator
        public Array<K> toArray(Array<K> array) {
            Array<K> array2 = this.items;
            int i4 = this.nextIndex;
            array.addAll((Array<? extends K>) array2, i4, array2.size - i4);
            this.nextIndex = this.items.size;
            this.hasNext = false;
            return array;
        }
    }

    public OrderedSet() {
        this.items = new Array<>();
    }

    public OrderedSet(int i4) {
        super(i4);
        this.items = new Array<>(i4);
    }

    public OrderedSet(int i4, float f4) {
        super(i4, f4);
        this.items = new Array<>(i4);
    }

    public OrderedSet(OrderedSet<? extends T> orderedSet) {
        super(orderedSet);
        this.items = new Array<>(orderedSet.items);
    }

    public static <T> OrderedSet<T> with(T... tArr) {
        OrderedSet<T> orderedSet = new OrderedSet<>();
        orderedSet.addAll(tArr);
        return orderedSet;
    }

    @Override // com.badlogic.gdx.utils.ObjectSet
    public boolean add(T t4) {
        if (!super.add(t4)) {
            return false;
        }
        this.items.add(t4);
        return true;
    }

    public boolean add(T t4, int i4) {
        if (super.add(t4)) {
            this.items.insert(i4, t4);
            return true;
        }
        int indexOf = this.items.indexOf(t4, true);
        if (indexOf == i4) {
            return false;
        }
        Array<T> array = this.items;
        array.insert(i4, array.removeIndex(indexOf));
        return false;
    }

    public void addAll(OrderedSet<T> orderedSet) {
        ensureCapacity(orderedSet.size);
        Array<T> array = orderedSet.items;
        T[] tArr = array.items;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            add(tArr[i5]);
        }
    }

    public boolean alter(T t4, T t5) {
        if (contains(t5) || !super.remove(t4)) {
            return false;
        }
        super.add(t5);
        Array<T> array = this.items;
        array.set(array.indexOf(t4, false), t5);
        return true;
    }

    public boolean alterIndex(int i4, T t4) {
        if (i4 < 0 || i4 >= this.size || contains(t4)) {
            return false;
        }
        super.remove(this.items.get(i4));
        super.add(t4);
        this.items.set(i4, t4);
        return true;
    }

    @Override // com.badlogic.gdx.utils.ObjectSet
    public void clear() {
        this.items.clear();
        super.clear();
    }

    @Override // com.badlogic.gdx.utils.ObjectSet
    public void clear(int i4) {
        this.items.clear();
        super.clear(i4);
    }

    @Override // com.badlogic.gdx.utils.ObjectSet, java.lang.Iterable
    public OrderedSetIterator<T> iterator() {
        if (Collections.allocateIterators) {
            return new OrderedSetIterator<>(this);
        }
        if (this.iterator1 == null) {
            this.iterator1 = new OrderedSetIterator(this);
            this.iterator2 = new OrderedSetIterator(this);
        }
        OrderedSetIterator orderedSetIterator = this.iterator1;
        if (orderedSetIterator.valid) {
            this.iterator2.reset();
            OrderedSetIterator<T> orderedSetIterator2 = this.iterator2;
            orderedSetIterator2.valid = true;
            this.iterator1.valid = false;
            return orderedSetIterator2;
        }
        orderedSetIterator.reset();
        OrderedSetIterator<T> orderedSetIterator3 = this.iterator1;
        orderedSetIterator3.valid = true;
        this.iterator2.valid = false;
        return orderedSetIterator3;
    }

    public Array<T> orderedItems() {
        return this.items;
    }

    @Override // com.badlogic.gdx.utils.ObjectSet
    public boolean remove(T t4) {
        if (!super.remove(t4)) {
            return false;
        }
        this.items.removeValue(t4, false);
        return true;
    }

    public T removeIndex(int i4) {
        T removeIndex = this.items.removeIndex(i4);
        super.remove(removeIndex);
        return removeIndex;
    }

    @Override // com.badlogic.gdx.utils.ObjectSet
    public String toString() {
        if (this.size == 0) {
            return Application.s("ญ");
        }
        T[] tArr = this.items.items;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(32);
        sb.append('{');
        sb.append(tArr[0]);
        for (int i4 = 1; i4 < this.size; i4++) {
            sb.append(Application.s("ฎ"));
            sb.append(tArr[i4]);
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // com.badlogic.gdx.utils.ObjectSet
    public String toString(String str) {
        return this.items.toString(str);
    }
}
