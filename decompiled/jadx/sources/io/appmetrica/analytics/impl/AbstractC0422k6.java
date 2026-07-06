package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ICrashTransformer;

/* renamed from: io.appmetrica.analytics.impl.k6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0422k6 implements Ga {
    public final InterfaceC0397j6 a;

    /* renamed from: b, reason: collision with root package name */
    public final ICrashTransformer f11545b;

    /* renamed from: c, reason: collision with root package name */
    public final N9 f11546c;

    public AbstractC0422k6(InterfaceC0397j6 interfaceC0397j6, ICrashTransformer iCrashTransformer, N9 n9) {
        this.a = interfaceC0397j6;
        this.f11545b = iCrashTransformer;
        this.f11546c = n9;
    }

    public final ICrashTransformer a() {
        return this.f11545b;
    }

    @Override // io.appmetrica.analytics.impl.Ga
    public final void a(Throwable th, V v4) {
        if (this.a.a(th)) {
            ICrashTransformer iCrashTransformer = this.f11545b;
            if (iCrashTransformer == null || th == null || (th = iCrashTransformer.process(th)) != null) {
                Pn a = Sn.a(th, v4, null, (String) this.f11546c.f10398b.a(), (Boolean) this.f11546c.f10399c.a());
                C0326gc c0326gc = (C0326gc) ((Ah) this).f9940d;
                c0326gc.a.a().a(c0326gc.f11334b).a(a);
            }
        }
    }

    public final InterfaceC0397j6 b() {
        return this.a;
    }
}
