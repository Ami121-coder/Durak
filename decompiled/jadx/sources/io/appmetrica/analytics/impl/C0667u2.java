package io.appmetrica.analytics.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.u2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0667u2 extends BroadcastReceiver {
    public final BiConsumer a;

    /* renamed from: b, reason: collision with root package name */
    public final ICommonExecutor f12026b;

    public C0667u2(O2 o2, ICommonExecutor iCommonExecutor) {
        this.a = o2;
        this.f12026b = iCommonExecutor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f12026b.execute(new RunnableC0642t2(this, context, intent));
    }
}
