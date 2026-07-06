package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.ef, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0277ef implements ProtobufConverter {
    public final C0581qf a;

    /* renamed from: b, reason: collision with root package name */
    public final Ze f11197b;

    public C0277ef() {
        this(new C0581qf(), new Ze());
    }

    public C0277ef(C0581qf c0581qf, Ze ze) {
        this.a = c0581qf;
        this.f11197b = ze;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0226cf toModel(C0481mf c0481mf) {
        ArrayList arrayList = new ArrayList(c0481mf.f11672b.length);
        for (C0456lf c0456lf : c0481mf.f11672b) {
            arrayList.add(this.f11197b.toModel(c0456lf));
        }
        C0431kf c0431kf = c0481mf.a;
        return new C0226cf(c0431kf == null ? this.a.toModel(new C0431kf()) : this.a.toModel(c0431kf), arrayList);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0481mf fromModel(C0226cf c0226cf) {
        C0481mf c0481mf = new C0481mf();
        c0481mf.a = this.a.fromModel(c0226cf.a);
        c0481mf.f11672b = new C0456lf[c0226cf.f11072b.size()];
        Iterator<C0200bf> it = c0226cf.f11072b.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            c0481mf.f11672b[i4] = this.f11197b.fromModel(it.next());
            i4++;
        }
        return c0481mf;
    }
}
