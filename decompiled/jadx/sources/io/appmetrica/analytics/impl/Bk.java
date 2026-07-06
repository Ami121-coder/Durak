package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.internal.AppMetricaService;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class Bk implements ServiceWakeLock {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Ak f10005b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f10006c = new HashMap();

    public Bk(Context context, Ak ak) {
        this.a = context;
        this.f10005b = ak;
    }

    public final String a(String str) {
        return Application.s("\uf6f5") + str;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock
    public final synchronized boolean acquireWakeLock(String str) {
        try {
            if (this.f10006c.get(str) == null) {
                HashMap hashMap = this.f10006c;
                Ak ak = this.f10005b;
                Context context = this.a;
                String a = a(str);
                ak.a.getClass();
                Intent intent = new Intent(context, (Class<?>) AppMetricaService.class);
                intent.setAction(a);
                ServiceConnectionC0810zk serviceConnectionC0810zk = new ServiceConnectionC0810zk();
                try {
                    context.bindService(intent, serviceConnectionC0810zk, 1);
                } catch (Throwable unused) {
                    serviceConnectionC0810zk = null;
                }
                hashMap.put(str, serviceConnectionC0810zk);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10006c.get(str) != null;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock
    public final synchronized void releaseWakeLock(String str) {
        ServiceConnection serviceConnection = (ServiceConnection) this.f10006c.get(str);
        if (serviceConnection != null) {
            Ak ak = this.f10005b;
            a(str);
            Context context = this.a;
            ak.getClass();
            try {
                context.unbindService(serviceConnection);
            } catch (Throwable unused) {
            }
        }
    }
}
