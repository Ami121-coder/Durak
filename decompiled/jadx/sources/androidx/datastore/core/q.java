package androidx.datastore.core;

/* loaded from: classes.dex */
public final class q extends t {

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f4850b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Throwable th, int i4) {
        super(i4, null);
        kotlin.jvm.internal.p.i(th, "readException");
        this.f4850b = th;
    }

    public final Throwable b() {
        return this.f4850b;
    }
}
