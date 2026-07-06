package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.Collections;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class VertexAttributes implements Iterable<VertexAttribute>, Comparable<VertexAttributes> {
    private final VertexAttribute[] attributes;
    private ReadonlyIterable<VertexAttribute> iterable;
    public final int vertexSize;
    private long mask = -1;
    private int boneWeightUnits = -1;
    private int textureCoordinates = -1;

    /* loaded from: classes.dex */
    private static class ReadonlyIterable<T> implements Iterable<T> {
        private final T[] array;
        private ReadonlyIterator iterator1;
        private ReadonlyIterator iterator2;

        public ReadonlyIterable(T[] tArr) {
            this.array = tArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            if (Collections.allocateIterators) {
                return new ReadonlyIterator(this.array);
            }
            if (this.iterator1 == null) {
                this.iterator1 = new ReadonlyIterator(this.array);
                this.iterator2 = new ReadonlyIterator(this.array);
            }
            ReadonlyIterator readonlyIterator = this.iterator1;
            if (!readonlyIterator.valid) {
                readonlyIterator.index = 0;
                readonlyIterator.valid = true;
                this.iterator2.valid = false;
                return readonlyIterator;
            }
            ReadonlyIterator readonlyIterator2 = this.iterator2;
            readonlyIterator2.index = 0;
            readonlyIterator2.valid = true;
            readonlyIterator.valid = false;
            return readonlyIterator2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ReadonlyIterator<T> implements Iterator<T>, Iterable<T> {
        private final T[] array;
        int index;
        boolean valid = true;

        public ReadonlyIterator(T[] tArr) {
            this.array = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.index < this.array.length;
            }
            throw new GdxRuntimeException(Application.s("ؖ"));
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i4 = this.index;
            T[] tArr = this.array;
            if (i4 >= tArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("ؖ"));
            }
            this.index = i4 + 1;
            return tArr[i4];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new GdxRuntimeException(Application.s("ؗ"));
        }

        public void reset() {
            this.index = 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class Usage {
        public static final int BiNormal = 256;
        public static final int BoneWeight = 64;
        public static final int ColorPacked = 4;
        public static final int ColorUnpacked = 2;
        public static final int Generic = 32;
        public static final int Normal = 8;
        public static final int Position = 1;
        public static final int Tangent = 128;
        public static final int TextureCoordinates = 16;
    }

    public VertexAttributes(VertexAttribute... vertexAttributeArr) {
        if (vertexAttributeArr.length == 0) {
            throw new IllegalArgumentException(Application.s("ؘ"));
        }
        VertexAttribute[] vertexAttributeArr2 = new VertexAttribute[vertexAttributeArr.length];
        for (int i4 = 0; i4 < vertexAttributeArr.length; i4++) {
            vertexAttributeArr2[i4] = vertexAttributeArr[i4];
        }
        this.attributes = vertexAttributeArr2;
        this.vertexSize = calculateOffsets();
    }

    private int calculateOffsets() {
        int i4 = 0;
        int i5 = 0;
        while (true) {
            VertexAttribute[] vertexAttributeArr = this.attributes;
            if (i4 >= vertexAttributeArr.length) {
                return i5;
            }
            VertexAttribute vertexAttribute = vertexAttributeArr[i4];
            vertexAttribute.offset = i5;
            i5 += vertexAttribute.getSizeInBytes();
            i4++;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(VertexAttributes vertexAttributes) {
        VertexAttribute[] vertexAttributeArr = this.attributes;
        int length = vertexAttributeArr.length;
        VertexAttribute[] vertexAttributeArr2 = vertexAttributes.attributes;
        if (length != vertexAttributeArr2.length) {
            return vertexAttributeArr.length - vertexAttributeArr2.length;
        }
        long mask = getMask();
        long mask2 = vertexAttributes.getMask();
        if (mask != mask2) {
            return mask < mask2 ? -1 : 1;
        }
        for (int length2 = this.attributes.length - 1; length2 >= 0; length2--) {
            VertexAttribute vertexAttribute = this.attributes[length2];
            VertexAttribute vertexAttribute2 = vertexAttributes.attributes[length2];
            int i4 = vertexAttribute.usage;
            int i5 = vertexAttribute2.usage;
            if (i4 != i5) {
                return i4 - i5;
            }
            int i6 = vertexAttribute.unit;
            int i7 = vertexAttribute2.unit;
            if (i6 != i7) {
                return i6 - i7;
            }
            int i8 = vertexAttribute.numComponents;
            int i9 = vertexAttribute2.numComponents;
            if (i8 != i9) {
                return i8 - i9;
            }
            boolean z4 = vertexAttribute.normalized;
            if (z4 != vertexAttribute2.normalized) {
                return z4 ? 1 : -1;
            }
            int i10 = vertexAttribute.type;
            int i11 = vertexAttribute2.type;
            if (i10 != i11) {
                return i10 - i11;
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VertexAttributes)) {
            return false;
        }
        VertexAttributes vertexAttributes = (VertexAttributes) obj;
        if (this.attributes.length != vertexAttributes.attributes.length) {
            return false;
        }
        int i4 = 0;
        while (true) {
            VertexAttribute[] vertexAttributeArr = this.attributes;
            if (i4 >= vertexAttributeArr.length) {
                return true;
            }
            if (!vertexAttributeArr[i4].equals(vertexAttributes.attributes[i4])) {
                return false;
            }
            i4++;
        }
    }

    public VertexAttribute findByUsage(int i4) {
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (get(i5).usage == i4) {
                return get(i5);
            }
        }
        return null;
    }

    public VertexAttribute get(int i4) {
        return this.attributes[i4];
    }

    public int getBoneWeights() {
        if (this.boneWeightUnits < 0) {
            int i4 = 0;
            this.boneWeightUnits = 0;
            while (true) {
                VertexAttribute[] vertexAttributeArr = this.attributes;
                if (i4 >= vertexAttributeArr.length) {
                    break;
                }
                VertexAttribute vertexAttribute = vertexAttributeArr[i4];
                if (vertexAttribute.usage == 64) {
                    this.boneWeightUnits = Math.max(this.boneWeightUnits, vertexAttribute.unit + 1);
                }
                i4++;
            }
        }
        return this.boneWeightUnits;
    }

    public long getMask() {
        if (this.mask == -1) {
            long j2 = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= this.attributes.length) {
                    break;
                }
                j2 |= r3[i4].usage;
                i4++;
            }
            this.mask = j2;
        }
        return this.mask;
    }

    public long getMaskWithSizePacked() {
        return getMask() | (this.attributes.length << 32);
    }

    public int getOffset(int i4) {
        return getOffset(i4, 0);
    }

    public int getOffset(int i4, int i5) {
        VertexAttribute findByUsage = findByUsage(i4);
        return findByUsage == null ? i5 : findByUsage.offset / 4;
    }

    public int getTextureCoordinates() {
        if (this.textureCoordinates < 0) {
            int i4 = 0;
            this.textureCoordinates = 0;
            while (true) {
                VertexAttribute[] vertexAttributeArr = this.attributes;
                if (i4 >= vertexAttributeArr.length) {
                    break;
                }
                VertexAttribute vertexAttribute = vertexAttributeArr[i4];
                if (vertexAttribute.usage == 16) {
                    this.textureCoordinates = Math.max(this.textureCoordinates, vertexAttribute.unit + 1);
                }
                i4++;
            }
        }
        return this.textureCoordinates;
    }

    public int hashCode() {
        long length = this.attributes.length * 61;
        int i4 = 0;
        while (true) {
            if (i4 >= this.attributes.length) {
                return (int) (length ^ (length >> 32));
            }
            length = (length * 61) + r3[i4].hashCode();
            i4++;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<VertexAttribute> iterator() {
        if (this.iterable == null) {
            this.iterable = new ReadonlyIterable<>(this.attributes);
        }
        return this.iterable.iterator();
    }

    public int size() {
        return this.attributes.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ؙ"));
        for (int i4 = 0; i4 < this.attributes.length; i4++) {
            sb.append(Application.s("ؚ"));
            sb.append(this.attributes[i4].alias);
            String s4 = Application.s("؛");
            sb.append(s4);
            sb.append(this.attributes[i4].usage);
            sb.append(s4);
            sb.append(this.attributes[i4].numComponents);
            sb.append(s4);
            sb.append(this.attributes[i4].offset);
            sb.append(Application.s("\u061c"));
            sb.append(Application.s("؝"));
        }
        sb.append(Application.s("؞"));
        return sb.toString();
    }
}
