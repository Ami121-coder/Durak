package androidx.datastore.core;

/* loaded from: classes.dex */
public final class e extends t {

    /* renamed from: b, reason: collision with root package name */
    private final Object f4844b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4845c;

    public e(Object obj, int i4, int i5) {
        super(i5, null);
        this.f4844b = obj;
        this.f4845c = i4;
    }

    public final void b() {
        Object obj = this.f4844b;
        if ((obj != null ? obj.hashCode() : 0) != this.f4845c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f4844b;
    }
}
