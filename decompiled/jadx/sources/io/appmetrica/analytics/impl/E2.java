package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;

/* loaded from: classes4.dex */
public abstract class E2 implements ModulePreferences {
    public final InterfaceC0661tl a;

    public E2(InterfaceC0661tl interfaceC0661tl) {
        this.a = interfaceC0661tl;
    }

    public abstract String a(String str);

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final boolean getBoolean(String str, boolean z4) {
        return ((AbstractC0778yd) this.a).c(str, z4);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final int getInt(String str, int i4) {
        return ((AbstractC0778yd) this.a).c(str, i4);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final long getLong(String str, long j2) {
        return ((AbstractC0778yd) this.a).c(a(str), j2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final String getString(String str, String str2) {
        return ((AbstractC0778yd) this.a).c(a(str), str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putBoolean(String str, boolean z4) {
        AbstractC0778yd abstractC0778yd = (AbstractC0778yd) this.a;
        ((We) ((InterfaceC0661tl) abstractC0778yd.b(abstractC0778yd.f(a(str)), z4))).b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putInt(String str, int i4) {
        AbstractC0778yd abstractC0778yd = (AbstractC0778yd) this.a;
        ((We) ((InterfaceC0661tl) abstractC0778yd.b(abstractC0778yd.f(str), i4))).b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putLong(String str, long j2) {
        AbstractC0778yd abstractC0778yd = (AbstractC0778yd) this.a;
        ((We) ((InterfaceC0661tl) abstractC0778yd.b(abstractC0778yd.f(a(str)), j2))).b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putString(String str, String str2) {
        AbstractC0778yd abstractC0778yd = (AbstractC0778yd) this.a;
        ((We) ((InterfaceC0661tl) abstractC0778yd.b(abstractC0778yd.f(a(str)), str2))).b();
    }
}
