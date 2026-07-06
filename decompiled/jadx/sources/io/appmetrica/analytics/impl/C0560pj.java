package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.pj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0560pj implements Ra {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11841b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f11842c;

    public C0560pj(String str, String str2, Throwable th) {
        this.a = str;
        this.f11841b = str2;
        this.f11842c = th;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportError(this.a, this.f11841b, this.f11842c);
    }
}
