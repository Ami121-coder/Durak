package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Fc implements G8 {
    public final InterfaceC0679ue a;

    /* renamed from: b, reason: collision with root package name */
    public final l7.a f10117b;

    public Fc(InterfaceC0679ue interfaceC0679ue, l7.a aVar) {
        this.a = interfaceC0679ue;
        this.f10117b = aVar;
    }

    @Override // io.appmetrica.analytics.impl.G8
    public final boolean b() {
        return ((C0654te) this.a).f11988b.get() >= ((long) ((Number) this.f10117b.invoke()).intValue());
    }
}
