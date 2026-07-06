package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter;

/* loaded from: classes4.dex */
public final class Vc implements ModuleEventServiceHandlerReporter {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final C0450l9 f10693b;

    /* renamed from: c, reason: collision with root package name */
    public final Q5 f10694c;

    public Vc(boolean z4, C0450l9 c0450l9, Q5 q5) {
        this.a = z4;
        this.f10693b = c0450l9;
        this.f10694c = q5;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final boolean isMain() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final void report(CounterReportApi counterReportApi) {
        Q5 d3 = Q5.d(this.f10694c);
        d3.f10491d = counterReportApi.getType();
        d3.f10492e = counterReportApi.getCustomType();
        d3.setName(counterReportApi.getName());
        String value = counterReportApi.getValue();
        if (value != null) {
            d3.setValue(value);
        }
        byte[] valueBytes = counterReportApi.getValueBytes();
        if (valueBytes != null) {
            d3.setValueBytes(valueBytes);
        }
        d3.f10494g = counterReportApi.getBytesTruncated();
        C0450l9 c0450l9 = this.f10693b;
        c0450l9.a(d3, Qk.a(c0450l9.f11604c.b(d3), d3.f10496i));
    }
}
