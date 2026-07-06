package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class b {
    private final AtomicInteger a;

    public b(int i4) {
        this.a = new AtomicInteger(i4);
    }

    public final int a() {
        return this.a.decrementAndGet();
    }

    public final int b() {
        return this.a.get();
    }

    public final int c() {
        return this.a.getAndIncrement();
    }

    public final int d() {
        return this.a.incrementAndGet();
    }
}
