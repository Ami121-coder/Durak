package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.qj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0585qj implements Ra {
    public final /* synthetic */ Throwable a;

    public C0585qj(Throwable th) {
        this.a = th;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportUnhandledException(this.a);
    }
}
