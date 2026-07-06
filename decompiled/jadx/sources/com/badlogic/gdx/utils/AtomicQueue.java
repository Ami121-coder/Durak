package com.badlogic.gdx.utils;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public class AtomicQueue<T> {
    private final AtomicReferenceArray<T> queue;
    private final AtomicInteger writeIndex = new AtomicInteger();
    private final AtomicInteger readIndex = new AtomicInteger();

    public AtomicQueue(int i4) {
        this.queue = new AtomicReferenceArray<>(i4);
    }

    private int next(int i4) {
        return (i4 + 1) % this.queue.length();
    }

    @Null
    public T poll() {
        int i4 = this.readIndex.get();
        if (i4 == this.writeIndex.get()) {
            return null;
        }
        T t4 = this.queue.get(i4);
        this.readIndex.set(next(i4));
        return t4;
    }

    public boolean put(@Null T t4) {
        int i4 = this.writeIndex.get();
        int i5 = this.readIndex.get();
        int next = next(i4);
        if (next == i5) {
            return false;
        }
        this.queue.set(i4, t4);
        this.writeIndex.set(next);
        return true;
    }
}
