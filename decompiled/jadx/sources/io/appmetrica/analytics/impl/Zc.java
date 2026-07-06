package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Zc implements ModuleSelfReporter {
    public final Pj a = AbstractC0766y1.a();

    /* renamed from: b, reason: collision with root package name */
    public final int f10895b = 4;

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportError(String str, String str2) {
        this.a.reportError(str, str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportError(String str, Throwable th) {
        Pj pj = this.a;
        pj.getClass();
        pj.a(new C0535oj(str, th));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(int i4, String str, String str2) {
        Pj pj = this.a;
        ModuleEvent build = ModuleEvent.newBuilder(i4).withName(str).withValue(str2).build();
        pj.getClass();
        pj.a(new Ej(build));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(String str) {
        Pj pj = this.a;
        ModuleEvent build = ModuleEvent.newBuilder(this.f10895b).withName(str).build();
        pj.getClass();
        pj.a(new Ej(build));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(String str, String str2) {
        Pj pj = this.a;
        ModuleEvent build = ModuleEvent.newBuilder(this.f10895b).withName(str).withValue(str2).build();
        pj.getClass();
        pj.a(new Ej(build));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(String str, Map<String, ? extends Object> map) {
        Pj pj = this.a;
        ModuleEvent build = ModuleEvent.newBuilder(this.f10895b).withName(str).withAttributes(map).build();
        pj.getClass();
        pj.a(new Ej(build));
    }
}
