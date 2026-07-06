package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.ga, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0324ga implements ProtobufConverter {
    public final AbstractC0480me a;

    public C0324ga() {
        this(new Rl());
    }

    public C0324ga(Rl rl) {
        this.a = rl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0470m4 toModel(C0588qm c0588qm) {
        C0420k4 c0420k4 = new C0420k4();
        c0420k4.f11542d = c0588qm.f11895d;
        c0420k4.f11541c = c0588qm.f11894c;
        c0420k4.f11540b = c0588qm.f11893b;
        c0420k4.a = c0588qm.a;
        c0420k4.f11543e = c0588qm.f11896e;
        c0420k4.f11544f = this.a.a(c0588qm.f11897f);
        return new C0470m4(c0420k4);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0588qm fromModel(C0470m4 c0470m4) {
        C0588qm c0588qm = new C0588qm();
        c0588qm.f11893b = c0470m4.f11641b;
        c0588qm.a = c0470m4.a;
        c0588qm.f11894c = c0470m4.f11642c;
        c0588qm.f11895d = c0470m4.f11643d;
        c0588qm.f11896e = c0470m4.f11644e;
        c0588qm.f11897f = this.a.a(c0470m4.f11645f);
        return c0588qm;
    }
}
