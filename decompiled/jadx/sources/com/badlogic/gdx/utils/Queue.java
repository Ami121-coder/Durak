package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.reflect.ArrayReflection;
import com.google.android.play.core.common.Application;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class Queue<T> implements Iterable<T> {
    protected int head;
    private transient QueueIterable iterable;
    public int size;
    protected int tail;
    protected T[] values;

    /* loaded from: classes.dex */
    public static class QueueIterable<T> implements Iterable<T> {
        private final boolean allowRemove;
        private QueueIterator iterator1;
        private QueueIterator iterator2;
        private final Queue<T> queue;

        public QueueIterable(Queue<T> queue) {
            this(queue, true);
        }

        public QueueIterable(Queue<T> queue, boolean z4) {
            this.queue = queue;
            this.allowRemove = z4;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            if (Collections.allocateIterators) {
                return new QueueIterator(this.queue, this.allowRemove);
            }
            if (this.iterator1 == null) {
                this.iterator1 = new QueueIterator(this.queue, this.allowRemove);
                this.iterator2 = new QueueIterator(this.queue, this.allowRemove);
            }
            QueueIterator queueIterator = this.iterator1;
            if (!queueIterator.valid) {
                queueIterator.index = 0;
                queueIterator.valid = true;
                this.iterator2.valid = false;
                return queueIterator;
            }
            QueueIterator queueIterator2 = this.iterator2;
            queueIterator2.index = 0;
            queueIterator2.valid = true;
            queueIterator.valid = false;
            return queueIterator2;
        }
    }

    /* loaded from: classes.dex */
    public static class QueueIterator<T> implements Iterator<T>, Iterable<T> {
        private final boolean allowRemove;
        int index;
        private final Queue<T> queue;
        boolean valid;

        public QueueIterator(Queue<T> queue) {
            this(queue, true);
        }

        public QueueIterator(Queue<T> queue, boolean z4) {
            this.valid = true;
            this.queue = queue;
            this.allowRemove = z4;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.valid) {
                return this.index < this.queue.size;
            }
            throw new GdxRuntimeException(Application.s("า"));
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i4 = this.index;
            Queue<T> queue = this.queue;
            if (i4 >= queue.size) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            if (!this.valid) {
                throw new GdxRuntimeException(Application.s("า"));
            }
            this.index = i4 + 1;
            return queue.get(i4);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.allowRemove) {
                throw new GdxRuntimeException(Application.s("ำ"));
            }
            int i4 = this.index - 1;
            this.index = i4;
            this.queue.removeIndex(i4);
        }

        public void reset() {
            this.index = 0;
        }
    }

    public Queue() {
        this(16);
    }

    public Queue(int i4) {
        this.head = 0;
        this.tail = 0;
        this.size = 0;
        this.values = (T[]) new Object[i4];
    }

    public Queue(int i4, Class<T> cls) {
        this.head = 0;
        this.tail = 0;
        this.size = 0;
        this.values = (T[]) ((Object[]) ArrayReflection.newInstance(cls, i4));
    }

    public void addFirst(@Null T t4) {
        T[] tArr = this.values;
        if (this.size == tArr.length) {
            resize(tArr.length << 1);
            tArr = this.values;
        }
        int i4 = this.head - 1;
        if (i4 == -1) {
            i4 = tArr.length - 1;
        }
        tArr[i4] = t4;
        this.head = i4;
        this.size++;
    }

    public void addLast(@Null T t4) {
        T[] tArr = this.values;
        if (this.size == tArr.length) {
            resize(tArr.length << 1);
            tArr = this.values;
        }
        int i4 = this.tail;
        int i5 = i4 + 1;
        this.tail = i5;
        tArr[i4] = t4;
        if (i5 == tArr.length) {
            this.tail = 0;
        }
        this.size++;
    }

    public void clear() {
        if (this.size == 0) {
            return;
        }
        T[] tArr = this.values;
        int i4 = this.head;
        int i5 = this.tail;
        if (i4 < i5) {
            while (i4 < i5) {
                tArr[i4] = null;
                i4++;
            }
        } else {
            while (i4 < tArr.length) {
                tArr[i4] = null;
                i4++;
            }
            for (int i6 = 0; i6 < i5; i6++) {
                tArr[i6] = null;
            }
        }
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    public void ensureCapacity(int i4) {
        int i5 = this.size + i4;
        if (this.values.length < i5) {
            resize(i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r12) {
        /*
            r11 = this;
            r0 = 1
            if (r11 != r12) goto L4
            return r0
        L4:
            r1 = 0
            if (r12 == 0) goto L40
            boolean r2 = r12 instanceof com.badlogic.gdx.utils.Queue
            if (r2 != 0) goto Lc
            goto L40
        Lc:
            com.badlogic.gdx.utils.Queue r12 = (com.badlogic.gdx.utils.Queue) r12
            int r2 = r11.size
            int r3 = r12.size
            if (r3 == r2) goto L15
            return r1
        L15:
            T[] r3 = r11.values
            int r4 = r3.length
            T[] r5 = r12.values
            int r6 = r5.length
            int r7 = r11.head
            int r12 = r12.head
            r8 = r1
        L20:
            if (r8 >= r2) goto L3f
            r9 = r3[r7]
            r10 = r5[r12]
            if (r9 != 0) goto L2b
            if (r10 != 0) goto L31
            goto L32
        L2b:
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L32
        L31:
            return r1
        L32:
            int r7 = r7 + 1
            int r12 = r12 + 1
            if (r7 != r4) goto L39
            r7 = r1
        L39:
            if (r12 != r6) goto L3c
            r12 = r1
        L3c:
            int r8 = r8 + 1
            goto L20
        L3f:
            return r0
        L40:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.Queue.equals(java.lang.Object):boolean");
    }

    public boolean equalsIdentity(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Queue)) {
            return false;
        }
        Queue queue = (Queue) obj;
        int i4 = this.size;
        if (queue.size != i4) {
            return false;
        }
        T[] tArr = this.values;
        int length = tArr.length;
        T[] tArr2 = queue.values;
        int length2 = tArr2.length;
        int i5 = this.head;
        int i6 = queue.head;
        for (int i7 = 0; i7 < i4; i7++) {
            if (tArr[i5] != tArr2[i6]) {
                return false;
            }
            i5++;
            i6++;
            if (i5 == length) {
                i5 = 0;
            }
            if (i6 == length2) {
                i6 = 0;
            }
        }
        return true;
    }

    public T first() {
        if (this.size != 0) {
            return this.values[this.head];
        }
        throw new NoSuchElementException(Application.s("ิ"));
    }

    public T get(int i4) {
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(Application.s("ื") + i4);
        }
        if (i4 < this.size) {
            T[] tArr = this.values;
            int i5 = this.head + i4;
            if (i5 >= tArr.length) {
                i5 -= tArr.length;
            }
            return tArr[i5];
        }
        throw new IndexOutOfBoundsException(Application.s("ี") + i4 + Application.s("ึ") + this.size);
    }

    public int hashCode() {
        int i4 = this.size;
        T[] tArr = this.values;
        int length = tArr.length;
        int i5 = this.head;
        int i6 = i4 + 1;
        for (int i7 = 0; i7 < i4; i7++) {
            T t4 = tArr[i5];
            i6 *= 31;
            if (t4 != null) {
                i6 += t4.hashCode();
            }
            i5++;
            if (i5 == length) {
                i5 = 0;
            }
        }
        return i6;
    }

    public int indexOf(T t4, boolean z4) {
        int length;
        if (this.size == 0) {
            return -1;
        }
        T[] tArr = this.values;
        int i4 = this.head;
        int i5 = this.tail;
        int i6 = 0;
        if (z4 || t4 == null) {
            if (i4 < i5) {
                for (int i7 = i4; i7 < i5; i7++) {
                    if (tArr[i7] == t4) {
                        return i7 - i4;
                    }
                }
            } else {
                int length2 = tArr.length;
                for (int i8 = i4; i8 < length2; i8++) {
                    if (tArr[i8] == t4) {
                        return i8 - i4;
                    }
                }
                while (i6 < i5) {
                    if (tArr[i6] == t4) {
                        length = tArr.length;
                        return (i6 + length) - i4;
                    }
                    i6++;
                }
            }
            return -1;
        }
        if (i4 < i5) {
            for (int i9 = i4; i9 < i5; i9++) {
                if (t4.equals(tArr[i9])) {
                    return i9 - i4;
                }
            }
        } else {
            int length3 = tArr.length;
            for (int i10 = i4; i10 < length3; i10++) {
                if (t4.equals(tArr[i10])) {
                    return i10 - i4;
                }
            }
            while (i6 < i5) {
                if (t4.equals(tArr[i6])) {
                    length = tArr.length;
                    return (i6 + length) - i4;
                }
                i6++;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        if (Collections.allocateIterators) {
            return new QueueIterator(this, true);
        }
        if (this.iterable == null) {
            this.iterable = new QueueIterable(this);
        }
        return this.iterable.iterator();
    }

    public T last() {
        if (this.size == 0) {
            throw new NoSuchElementException(Application.s("ิ"));
        }
        T[] tArr = this.values;
        int i4 = this.tail - 1;
        if (i4 == -1) {
            i4 = tArr.length - 1;
        }
        return tArr[i4];
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public T removeFirst() {
        int i4 = this.size;
        if (i4 == 0) {
            throw new NoSuchElementException(Application.s("ิ"));
        }
        T[] tArr = this.values;
        int i5 = this.head;
        T t4 = tArr[i5];
        tArr[i5] = null;
        int i6 = i5 + 1;
        this.head = i6;
        if (i6 == tArr.length) {
            this.head = 0;
        }
        this.size = i4 - 1;
        return t4;
    }

    public T removeIndex(int i4) {
        T t4;
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(Application.s("ื") + i4);
        }
        if (i4 >= this.size) {
            throw new IndexOutOfBoundsException(Application.s("ี") + i4 + Application.s("ึ") + this.size);
        }
        T[] tArr = this.values;
        int i5 = this.head;
        int i6 = this.tail;
        int i7 = i4 + i5;
        if (i5 < i6) {
            t4 = tArr[i7];
            System.arraycopy(tArr, i7 + 1, tArr, i7, i6 - i7);
            tArr[i6] = null;
            this.tail--;
        } else if (i7 >= tArr.length) {
            int length = i7 - tArr.length;
            t4 = tArr[length];
            System.arraycopy(tArr, length + 1, tArr, length, i6 - length);
            this.tail--;
        } else {
            T t5 = tArr[i7];
            System.arraycopy(tArr, i5, tArr, i5 + 1, i7 - i5);
            tArr[i5] = null;
            int i8 = this.head + 1;
            this.head = i8;
            if (i8 == tArr.length) {
                this.head = 0;
            }
            t4 = t5;
        }
        this.size--;
        return t4;
    }

    public T removeLast() {
        int i4 = this.size;
        if (i4 == 0) {
            throw new NoSuchElementException(Application.s("ิ"));
        }
        T[] tArr = this.values;
        int i5 = this.tail - 1;
        if (i5 == -1) {
            i5 = tArr.length - 1;
        }
        T t4 = tArr[i5];
        tArr[i5] = null;
        this.tail = i5;
        this.size = i4 - 1;
        return t4;
    }

    public boolean removeValue(T t4, boolean z4) {
        int indexOf = indexOf(t4, z4);
        if (indexOf == -1) {
            return false;
        }
        removeIndex(indexOf);
        return true;
    }

    protected void resize(int i4) {
        T[] tArr = this.values;
        int i5 = this.head;
        int i6 = this.tail;
        T[] tArr2 = (T[]) ((Object[]) ArrayReflection.newInstance(tArr.getClass().getComponentType(), i4));
        if (i5 < i6) {
            System.arraycopy(tArr, i5, tArr2, 0, i6 - i5);
        } else if (this.size > 0) {
            int length = tArr.length - i5;
            System.arraycopy(tArr, i5, tArr2, 0, length);
            System.arraycopy(tArr, 0, tArr2, length, i6);
        }
        this.values = tArr2;
        this.head = 0;
        this.tail = this.size;
    }

    public String toString() {
        if (this.size == 0) {
            return Application.s("ุ");
        }
        T[] tArr = this.values;
        int i4 = this.head;
        int i5 = this.tail;
        StringBuilder stringBuilder = new StringBuilder(64);
        stringBuilder.append('[');
        stringBuilder.append(tArr[i4]);
        while (true) {
            i4 = (i4 + 1) % tArr.length;
            if (i4 == i5) {
                stringBuilder.append(']');
                return stringBuilder.toString();
            }
            stringBuilder.append(Application.s("ู")).append(tArr[i4]);
        }
    }

    public String toString(String str) {
        if (this.size == 0) {
            return "";
        }
        T[] tArr = this.values;
        int i4 = this.head;
        int i5 = this.tail;
        StringBuilder stringBuilder = new StringBuilder(64);
        stringBuilder.append(tArr[i4]);
        while (true) {
            i4 = (i4 + 1) % tArr.length;
            if (i4 == i5) {
                return stringBuilder.toString();
            }
            stringBuilder.append(str).append(tArr[i4]);
        }
    }
}
