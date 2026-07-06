package androidx.datastore.core;

/* loaded from: classes.dex */
public final class k extends t {

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f4846b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Throwable th) {
        super(Integer.MAX_VALUE, null);
        kotlin.jvm.internal.p.i(th, "finalException");
        this.f4846b = th;
    }

    public final Throwable b() {
        return this.f4846b;
    }
}
