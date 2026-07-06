package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.Objects;

/* renamed from: io.appmetrica.analytics.impl.sc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0627sc extends C0242d5 {
    public C0627sc(Context context, R4 r4, C0545p4 c0545p4, W4 w4, C0284em c0284em, InterfaceC0331gh interfaceC0331gh, ICommonExecutor iCommonExecutor, int i4, C0411jk c0411jk, Gb gb, InterfaceC0649t9 interfaceC0649t9) {
        super(context, r4, c0545p4, w4, c0284em, interfaceC0331gh, iCommonExecutor, i4, gb, interfaceC0649t9);
    }

    public final C0532og a(C0578qc c0578qc) {
        C0430ke c0430ke = new C0430ke(c0578qc);
        Objects.requireNonNull(c0578qc);
        return new C0532og(c0430ke, new C0553pc(c0578qc), c0578qc);
    }

    @Override // io.appmetrica.analytics.impl.C0242d5
    public final InterfaceC0599r9 a(InterfaceC0724w9 interfaceC0724w9, M6 m6, Pg pg, C0545p4 c0545p4, R4 r4, Ve ve) {
        return this.f11119l.a(interfaceC0724w9, m6, pg, c0545p4, r4, ve).a();
    }
}
