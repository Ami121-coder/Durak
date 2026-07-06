package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModuleDummy;

/* loaded from: classes4.dex */
public final class Bd {
    public final Af a;

    /* renamed from: b, reason: collision with root package name */
    public final NativeCrashClientModule f9997b;

    /* renamed from: c, reason: collision with root package name */
    public final I0 f9998c;

    /* renamed from: d, reason: collision with root package name */
    public H0 f9999d;

    public Bd(Af af) {
        this.a = af;
        NativeCrashClientModule nativeCrashClientModule = (NativeCrashClientModule) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(Application.s("\uf6f2"), NativeCrashClientModule.class);
        this.f9997b = nativeCrashClientModule == null ? new NativeCrashClientModuleDummy() : nativeCrashClientModule;
        this.f9998c = new I0();
    }
}
