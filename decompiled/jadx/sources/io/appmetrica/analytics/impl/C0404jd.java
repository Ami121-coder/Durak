package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.jd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0404jd extends SafeRunnable {
    public final /* synthetic */ C0504nd a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11500b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f11501c;

    public C0404jd(C0504nd c0504nd, int i4, String str) {
        this.a = c0504nd;
        this.f11500b = i4;
        this.f11501c = str;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0504nd.a(this.a).a(new G9(this.f11500b, this.f11501c));
    }
}
