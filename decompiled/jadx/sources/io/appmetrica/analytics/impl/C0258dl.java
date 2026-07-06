package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.dl, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0258dl implements InterfaceC0219c8 {
    public final Ff a;

    /* renamed from: b, reason: collision with root package name */
    public final C0304fg f11147b;

    public C0258dl() {
        this(new Ff(), new C0304fg());
    }

    public C0258dl(Ff ff, C0304fg c0304fg) {
        this.a = ff;
        this.f11147b = c0304fg;
    }

    public final C0232cl a(List<Ci> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Ci> fromModel(C0232cl c0232cl) {
        Ci ci;
        C0698v8 c0698v8 = new C0698v8();
        c0698v8.a = 3;
        c0698v8.f12066d = new C0648t8();
        Ci fromModel = this.a.fromModel(c0232cl.a);
        c0698v8.f12066d.a = (C0524o8) fromModel.a;
        C0731wg c0731wg = c0232cl.f11073b;
        if (c0731wg != null) {
            ci = this.f11147b.fromModel(c0731wg);
            c0698v8.f12066d.f11968b = (C0574q8) ci.a;
        } else {
            ci = null;
        }
        return Collections.singletonList(new Ci(c0698v8, new C0188b3(C0188b3.b(fromModel, ci))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
