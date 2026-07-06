package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;

/* renamed from: io.appmetrica.analytics.impl.t2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0642t2 implements Runnable {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f11961b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0667u2 f11962c;

    public RunnableC0642t2(C0667u2 c0667u2, Context context, Intent intent) {
        this.f11962c = c0667u2;
        this.a = context;
        this.f11961b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11962c.a.consume(this.a, this.f11961b);
    }
}
