package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.o0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ServiceConnectionC0516o0 implements ServiceConnection {
    public final /* synthetic */ C0541p0 a;

    public ServiceConnectionC0516o0(C0541p0 c0541p0) {
        this.a = c0541p0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.a) {
            this.a.f11801d = IAppMetricaService.Stub.asInterface(iBinder);
            this.a.f11802e.countDown();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.a) {
            this.a.f11801d = null;
        }
    }
}
