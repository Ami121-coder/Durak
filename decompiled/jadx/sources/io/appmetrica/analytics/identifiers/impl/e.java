package io.appmetrica.analytics.identifiers.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class e implements ServiceConnection {
    public final Intent a;

    /* renamed from: b, reason: collision with root package name */
    public IBinder f9829b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9830c = new Object();

    public e(Intent intent, String str) {
        this.a = intent;
        String.format(Application.s("\uf649"), str);
    }

    public final void a(Context context) {
        synchronized (this.f9830c) {
            this.f9829b = null;
            this.f9830c.notifyAll();
        }
        context.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        synchronized (this.f9830c) {
            this.f9829b = null;
            this.f9830c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        synchronized (this.f9830c) {
            this.f9830c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f9830c) {
            this.f9829b = iBinder;
            this.f9830c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f9830c) {
            this.f9829b = null;
            this.f9830c.notifyAll();
        }
    }
}
