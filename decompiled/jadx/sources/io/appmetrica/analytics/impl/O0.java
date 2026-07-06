package io.appmetrica.analytics.impl;

import android.content.Intent;

/* loaded from: classes4.dex */
public final class O0 implements Runnable {
    public final /* synthetic */ Intent a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10423b;

    public O0(C0666u1 c0666u1, Intent intent) {
        this.f10423b = c0666u1;
        this.a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0797z7 c0797z7 = this.f10423b.d().f11566b;
        Intent intent = this.a;
        c0797z7.getClass();
        if (intent != null) {
            c0797z7.a(intent.getDataString(), false);
        }
    }
}
