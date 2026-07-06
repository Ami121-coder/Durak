package io.appmetrica.analytics.impl;

import android.content.Intent;

/* loaded from: classes4.dex */
public final class M0 implements Runnable {
    public final /* synthetic */ Intent a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10337b;

    public M0(C0666u1 c0666u1, Intent intent) {
        this.f10337b = c0666u1;
        this.a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0797z7 c0797z7 = this.f10337b.d().f11566b;
        Intent intent = this.a;
        c0797z7.getClass();
        if (intent != null) {
            c0797z7.a(intent.getDataString(), false);
        }
    }
}
