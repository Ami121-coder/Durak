package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Fj implements Ra {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f10126b;

    public Fj(String str, byte[] bArr) {
        this.a = str;
        this.f10126b = bArr;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.setSessionExtra(this.a, this.f10126b);
    }
}
