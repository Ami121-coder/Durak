package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.cn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0234cn implements Kn {
    public final Kn a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11096b;

    public C0234cn(Kn kn, Object obj) {
        this.a = kn;
        this.f11096b = obj;
    }

    @Override // io.appmetrica.analytics.impl.Kn
    public final Object a(Object obj) {
        return obj != this.a.a(obj) ? this.f11096b : obj;
    }
}
