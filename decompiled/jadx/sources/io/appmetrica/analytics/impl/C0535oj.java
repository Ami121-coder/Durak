package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.oj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0535oj implements Ra {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f11793b;

    public C0535oj(String str, Throwable th) {
        this.a = str;
        this.f11793b = th;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportError(this.a, this.f11793b);
    }
}
