package com.badlogic.gdx.graphics.g3d;

import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import com.badlogic.gdx.utils.Array;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes.dex */
public class Attributes implements Iterable<Attribute>, Comparator<Attribute>, Comparable<Attributes> {
    protected long mask;
    protected final Array<Attribute> attributes = new Array<>();
    protected boolean sorted = true;

    private final void disable(long j2) {
        this.mask = (~j2) & this.mask;
    }

    private final void enable(long j2) {
        this.mask = j2 | this.mask;
    }

    public int attributesHash() {
        sort();
        int i4 = this.attributes.size;
        long j2 = this.mask + 71;
        int i5 = 1;
        for (int i6 = 0; i6 < i4; i6++) {
            long hashCode = this.mask * this.attributes.get(i6).hashCode();
            i5 = (i5 * 7) & MeshBuilder.MAX_INDEX;
            j2 += hashCode * i5;
        }
        return (int) ((j2 >> 32) ^ j2);
    }

    public void clear() {
        this.mask = 0L;
        this.attributes.clear();
    }

    @Override // java.util.Comparator
    public final int compare(Attribute attribute, Attribute attribute2) {
        return (int) (attribute.type - attribute2.type);
    }

    @Override // java.lang.Comparable
    public int compareTo(Attributes attributes) {
        if (attributes == this) {
            return 0;
        }
        long j2 = this.mask;
        long j4 = attributes.mask;
        if (j2 != j4) {
            return j2 < j4 ? -1 : 1;
        }
        sort();
        attributes.sort();
        int i4 = 0;
        while (true) {
            Array<Attribute> array = this.attributes;
            if (i4 >= array.size) {
                return 0;
            }
            int compareTo = array.get(i4).compareTo(attributes.attributes.get(i4));
            if (compareTo != 0) {
                if (compareTo < 0) {
                    return -1;
                }
                return compareTo > 0 ? 1 : 0;
            }
            i4++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (!(obj instanceof Attributes)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return same((Attributes) obj, true);
    }

    public final Attribute get(long j2) {
        if (!has(j2)) {
            return null;
        }
        int i4 = 0;
        while (true) {
            Array<Attribute> array = this.attributes;
            if (i4 >= array.size) {
                return null;
            }
            if (array.get(i4).type == j2) {
                return this.attributes.get(i4);
            }
            i4++;
        }
    }

    public final <T extends Attribute> T get(Class<T> cls, long j2) {
        return (T) get(j2);
    }

    public final Array<Attribute> get(Array<Attribute> array, long j2) {
        int i4 = 0;
        while (true) {
            Array<Attribute> array2 = this.attributes;
            if (i4 >= array2.size) {
                return array;
            }
            if ((array2.get(i4).type & j2) != 0) {
                array.add(this.attributes.get(i4));
            }
            i4++;
        }
    }

    public final long getMask() {
        return this.mask;
    }

    public final boolean has(long j2) {
        return j2 != 0 && (this.mask & j2) == j2;
    }

    public int hashCode() {
        return attributesHash();
    }

    protected int indexOf(long j2) {
        if (!has(j2)) {
            return -1;
        }
        int i4 = 0;
        while (true) {
            Array<Attribute> array = this.attributes;
            if (i4 >= array.size) {
                return -1;
            }
            if (array.get(i4).type == j2) {
                return i4;
            }
            i4++;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Attribute> iterator() {
        return this.attributes.iterator();
    }

    public final void remove(long j2) {
        for (int i4 = this.attributes.size - 1; i4 >= 0; i4--) {
            long j4 = this.attributes.get(i4).type;
            if ((j2 & j4) == j4) {
                this.attributes.removeIndex(i4);
                disable(j4);
                this.sorted = false;
            }
        }
        sort();
    }

    public final boolean same(Attributes attributes) {
        return same(attributes, false);
    }

    public final boolean same(Attributes attributes, boolean z4) {
        if (attributes == this) {
            return true;
        }
        if (attributes == null || this.mask != attributes.mask) {
            return false;
        }
        if (!z4) {
            return true;
        }
        sort();
        attributes.sort();
        int i4 = 0;
        while (true) {
            Array<Attribute> array = this.attributes;
            if (i4 >= array.size) {
                return true;
            }
            if (!array.get(i4).equals(attributes.attributes.get(i4))) {
                return false;
            }
            i4++;
        }
    }

    public final void set(Attribute attribute) {
        int indexOf = indexOf(attribute.type);
        if (indexOf < 0) {
            enable(attribute.type);
            this.attributes.add(attribute);
            this.sorted = false;
        } else {
            this.attributes.set(indexOf, attribute);
        }
        sort();
    }

    public final void set(Attribute attribute, Attribute attribute2) {
        set(attribute);
        set(attribute2);
    }

    public final void set(Attribute attribute, Attribute attribute2, Attribute attribute3) {
        set(attribute);
        set(attribute2);
        set(attribute3);
    }

    public final void set(Attribute attribute, Attribute attribute2, Attribute attribute3, Attribute attribute4) {
        set(attribute);
        set(attribute2);
        set(attribute3);
        set(attribute4);
    }

    public final void set(Iterable<Attribute> iterable) {
        Iterator<Attribute> it = iterable.iterator();
        while (it.hasNext()) {
            set(it.next());
        }
    }

    public final void set(Attribute... attributeArr) {
        for (Attribute attribute : attributeArr) {
            set(attribute);
        }
    }

    public int size() {
        return this.attributes.size;
    }

    public final void sort() {
        if (this.sorted) {
            return;
        }
        this.attributes.sort(this);
        this.sorted = true;
    }
}
