package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.ld, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0454ld extends SafeRunnable {
    public final /* synthetic */ C0504nd a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11618b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f11619c;

    public C0454ld(C0504nd c0504nd, String str, byte[] bArr) {
        this.a = c0504nd;
        this.f11618b = str;
        this.f11619c = bArr;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0504nd.a(this.a).setSessionExtra(this.f11618b, this.f11619c);
    }
}
