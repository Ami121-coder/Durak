package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class OrderedMap<K, V> extends ObjectMap<K, V> {
    final Array<K> keys;

    /* loaded from: classes.dex */
    public static class OrderedMapEntries<K, V> extends ObjectMap.Entries<K, V> {
        private Array<K> keys;

        public OrderedMapEntries(OrderedMap<K, V> orderedMap) {
            super(orderedMap);
            this.keys = orderedMap.keys;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Entries, java.util.Iterator
        public ObjectMap.Entry next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ฃ"));
            }
            int i4 = this.nextIndex;
            this.currentIndex = i4;
            this.entry.key = this.keys.get(i4);
            ObjectMap.Entry<K, V> entry = this.entry;
            entry.value = this.map.get(entry.key);
            int i5 = this.nextIndex + 1;
            this.nextIndex = i5;
            this.hasNext = i5 < this.map.size;
            return this.entry;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Entries, com.badlogic.gdx.utils.ObjectMap.MapIterator, java.util.Iterator
        public void remove() {
            if (this.currentIndex < 0) {
                throw new IllegalStateException(Application.s("ค"));
            }
            this.map.remove(this.entry.key);
            this.nextIndex--;
            this.currentIndex = -1;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Entries, com.badlogic.gdx.utils.ObjectMap.MapIterator
        public void reset() {
            this.currentIndex = -1;
            this.nextIndex = 0;
            this.hasNext = this.map.size > 0;
        }
    }

    /* loaded from: classes.dex */
    public static class OrderedMapKeys<K> extends ObjectMap.Keys<K> {
        private Array<K> keys;

        public OrderedMapKeys(OrderedMap<K, ?> orderedMap) {
            super(orderedMap);
            this.keys = orderedMap.keys;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Keys, java.util.Iterator
        public K next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ฅ"));
            }
            K k4 = this.keys.get(this.nextIndex);
            int i4 = this.nextIndex;
            this.currentIndex = i4;
            int i5 = i4 + 1;
            this.nextIndex = i5;
            this.hasNext = i5 < this.map.size;
            return k4;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Keys, com.badlogic.gdx.utils.ObjectMap.MapIterator, java.util.Iterator
        public void remove() {
            int i4 = this.currentIndex;
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("ฆ"));
            }
            ((OrderedMap) this.map).removeIndex(i4);
            this.nextIndex = this.currentIndex;
            this.currentIndex = -1;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Keys, com.badlogic.gdx.utils.ObjectMap.MapIterator
        public void reset() {
            this.currentIndex = -1;
            this.nextIndex = 0;
            this.hasNext = this.map.size > 0;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Keys
        public Array<K> toArray() {
            return toArray(new Array<>(true, this.keys.size - this.nextIndex));
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Keys
        public Array<K> toArray(Array<K> array) {
            Array<K> array2 = this.keys;
            int i4 = this.nextIndex;
            array.addAll((Array<? extends K>) array2, i4, array2.size - i4);
            this.nextIndex = this.keys.size;
            this.hasNext = false;
            return array;
        }
    }

    /* loaded from: classes.dex */
    public static class OrderedMapValues<V> extends ObjectMap.Values<V> {
        private Array keys;

        public OrderedMapValues(OrderedMap<?, V> orderedMap) {
            super(orderedMap);
            this.keys = orderedMap.keys;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Values, java.util.Iterator
        public V next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ง"));
            }
            V v4 = this.map.get(this.keys.get(this.nextIndex));
            int i4 = this.nextIndex;
            this.currentIndex = i4;
            int i5 = i4 + 1;
            this.nextIndex = i5;
            this.hasNext = i5 < this.map.size;
            return v4;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Values, com.badlogic.gdx.utils.ObjectMap.MapIterator, java.util.Iterator
        public void remove() {
            int i4 = this.currentIndex;
            if (i4 < 0) {
                throw new IllegalStateException(Application.s("จ"));
            }
            ((OrderedMap) this.map).removeIndex(i4);
            this.nextIndex = this.currentIndex;
            this.currentIndex = -1;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Values, com.badlogic.gdx.utils.ObjectMap.MapIterator
        public void reset() {
            this.currentIndex = -1;
            this.nextIndex = 0;
            this.hasNext = this.map.size > 0;
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Values
        public Array<V> toArray() {
            return toArray(new Array<>(true, this.keys.size - this.nextIndex));
        }

        @Override // com.badlogic.gdx.utils.ObjectMap.Values
        public Array<V> toArray(Array<V> array) {
            int i4 = this.keys.size;
            array.ensureCapacity(i4 - this.nextIndex);
            Object[] objArr = this.keys.items;
            for (int i5 = this.nextIndex; i5 < i4; i5++) {
                array.add(this.map.get(objArr[i5]));
            }
            this.currentIndex = i4 - 1;
            this.nextIndex = i4;
            this.hasNext = false;
            return array;
        }
    }

    public OrderedMap() {
        this.keys = new Array<>();
    }

    public OrderedMap(int i4) {
        super(i4);
        this.keys = new Array<>(i4);
    }

    public OrderedMap(int i4, float f4) {
        super(i4, f4);
        this.keys = new Array<>(i4);
    }

    public OrderedMap(OrderedMap<? extends K, ? extends V> orderedMap) {
        super(orderedMap);
        this.keys = new Array<>(orderedMap.keys);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean alter(K k4, K k5) {
        int indexOf;
        if (containsKey(k5) || (indexOf = this.keys.indexOf(k4, false)) == -1) {
            return false;
        }
        super.put(k5, super.remove(k4));
        this.keys.set(indexOf, k5);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean alterIndex(int i4, K k4) {
        if (i4 < 0 || i4 >= this.size || containsKey(k4)) {
            return false;
        }
        super.put(k4, super.remove(this.keys.get(i4)));
        this.keys.set(i4, k4);
        return true;
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public void clear() {
        this.keys.clear();
        super.clear();
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public void clear(int i4) {
        this.keys.clear();
        super.clear(i4);
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public ObjectMap.Entries<K, V> entries() {
        if (Collections.allocateIterators) {
            return new OrderedMapEntries(this);
        }
        if (this.entries1 == null) {
            this.entries1 = new OrderedMapEntries(this);
            this.entries2 = new OrderedMapEntries(this);
        }
        ObjectMap.Entries entries = this.entries1;
        if (entries.valid) {
            this.entries2.reset();
            ObjectMap.Entries<K, V> entries2 = this.entries2;
            entries2.valid = true;
            this.entries1.valid = false;
            return entries2;
        }
        entries.reset();
        ObjectMap.Entries<K, V> entries3 = this.entries1;
        entries3.valid = true;
        this.entries2.valid = false;
        return entries3;
    }

    @Override // com.badlogic.gdx.utils.ObjectMap, java.lang.Iterable
    public ObjectMap.Entries<K, V> iterator() {
        return entries();
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public ObjectMap.Keys<K> keys() {
        if (Collections.allocateIterators) {
            return new OrderedMapKeys(this);
        }
        if (this.keys1 == null) {
            this.keys1 = new OrderedMapKeys(this);
            this.keys2 = new OrderedMapKeys(this);
        }
        ObjectMap.Keys keys = this.keys1;
        if (keys.valid) {
            this.keys2.reset();
            ObjectMap.Keys<K> keys2 = this.keys2;
            keys2.valid = true;
            this.keys1.valid = false;
            return keys2;
        }
        keys.reset();
        ObjectMap.Keys<K> keys3 = this.keys1;
        keys3.valid = true;
        this.keys2.valid = false;
        return keys3;
    }

    public Array<K> orderedKeys() {
        return this.keys;
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public V put(K k4, V v4) {
        int locateKey = locateKey(k4);
        if (locateKey >= 0) {
            V[] vArr = this.valueTable;
            V v5 = vArr[locateKey];
            vArr[locateKey] = v4;
            return v5;
        }
        int i4 = -(locateKey + 1);
        this.keyTable[i4] = k4;
        this.valueTable[i4] = v4;
        this.keys.add(k4);
        int i5 = this.size + 1;
        this.size = i5;
        if (i5 < this.threshold) {
            return null;
        }
        resize(this.keyTable.length << 1);
        return null;
    }

    public <T extends K> void putAll(OrderedMap<T, ? extends V> orderedMap) {
        ensureCapacity(orderedMap.size);
        Array<T> array = orderedMap.keys;
        T[] tArr = array.items;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            T t4 = tArr[i5];
            put(t4, orderedMap.get(t4));
        }
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public V remove(K k4) {
        this.keys.removeValue(k4, false);
        return (V) super.remove(k4);
    }

    public V removeIndex(int i4) {
        return (V) super.remove(this.keys.removeIndex(i4));
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    protected String toString(String str, boolean z4) {
        if (this.size == 0) {
            return z4 ? Application.s("ฉ") : "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(32);
        if (z4) {
            sb.append('{');
        }
        Array<K> array = this.keys;
        int i4 = array.size;
        for (int i5 = 0; i5 < i4; i5++) {
            K k4 = array.get(i5);
            if (i5 > 0) {
                sb.append(str);
            }
            Object s4 = Application.s("ช");
            sb.append(k4 == this ? s4 : k4);
            sb.append('=');
            V v4 = get(k4);
            if (v4 != this) {
                s4 = v4;
            }
            sb.append(s4);
        }
        if (z4) {
            sb.append('}');
        }
        return sb.toString();
    }

    @Override // com.badlogic.gdx.utils.ObjectMap
    public ObjectMap.Values<V> values() {
        if (Collections.allocateIterators) {
            return new OrderedMapValues(this);
        }
        if (this.values1 == null) {
            this.values1 = new OrderedMapValues(this);
            this.values2 = new OrderedMapValues(this);
        }
        ObjectMap.Values values = this.values1;
        if (values.valid) {
            this.values2.reset();
            ObjectMap.Values<V> values2 = this.values2;
            values2.valid = true;
            this.values1.valid = false;
            return values2;
        }
        values.reset();
        ObjectMap.Values<V> values3 = this.values1;
        values3.valid = true;
        this.values2.valid = false;
        return values3;
    }
}
