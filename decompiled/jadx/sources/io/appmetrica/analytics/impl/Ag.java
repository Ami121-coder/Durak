package io.appmetrica.analytics.impl;

import android.content.Context;

/* loaded from: classes4.dex */
public final class Ag implements Pl, Ha {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final R4 f9936b;

    /* renamed from: c, reason: collision with root package name */
    public final S4 f9937c;

    /* renamed from: d, reason: collision with root package name */
    public final C0812zm f9938d;

    /* renamed from: e, reason: collision with root package name */
    public final Qa f9939e;

    public Ag(Context context, R4 r4, C0570q4 c0570q4, Z4 z4) {
        this(context, r4, c0570q4, z4, new S4(), Gl.a());
    }

    public Ag(Context context, R4 r4, C0570q4 c0570q4, Z4 z4, S4 s4, Gl gl) {
        this.a = context;
        this.f9936b = r4;
        this.f9937c = s4;
        C0812zm a = gl.a(context, r4, c0570q4.a);
        this.f9938d = a;
        this.f9939e = z4.a(context, r4, c0570q4.f11856b, a);
        gl.a(r4, this);
    }

    public final R4 a() {
        return this.f9936b;
    }

    @Override // io.appmetrica.analytics.impl.Pl
    public final void a(Il il, C0284em c0284em) {
        ((Y4) this.f9939e).getClass();
    }

    public final void a(Q5 q5, C0570q4 c0570q4) {
        if (!AbstractC0749x9.f12159c.contains(EnumC0222cb.a(q5.f10491d))) {
            this.f9939e.a(c0570q4.f11856b);
        }
        ((Y4) this.f9939e).a(q5);
    }

    @Override // io.appmetrica.analytics.impl.Pl
    public final void a(C0284em c0284em) {
        ((Y4) this.f9939e).a(c0284em);
    }

    public final void a(InterfaceC0318g4 interfaceC0318g4) {
        this.f9937c.a.add(interfaceC0318g4);
    }

    @Override // io.appmetrica.analytics.impl.Ha
    public final void a(C0570q4 c0570q4) {
        this.f9938d.a(c0570q4.a);
        this.f9939e.a(c0570q4.f11856b);
    }

    public final Context b() {
        return this.a;
    }

    public final void b(InterfaceC0318g4 interfaceC0318g4) {
        this.f9937c.a.remove(interfaceC0318g4);
    }
}
