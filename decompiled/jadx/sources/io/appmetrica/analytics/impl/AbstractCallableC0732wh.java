package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* renamed from: io.appmetrica.analytics.impl.wh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractCallableC0732wh implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public static final C0707vh f12142d = new C0707vh();
    public final C0541p0 a;

    /* renamed from: b, reason: collision with root package name */
    public final Yk f12143b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12144c;

    public AbstractCallableC0732wh(C0541p0 c0541p0, Yk yk) {
        this.a = c0541p0;
        this.f12143b = yk;
    }

    public void a() {
        IAppMetricaService iAppMetricaService;
        try {
            if (this.f12144c) {
                return;
            }
            this.f12144c = true;
            int i4 = 0;
            do {
                C0541p0 c0541p0 = this.a;
                synchronized (c0541p0) {
                    iAppMetricaService = c0541p0.f11801d;
                }
                if (iAppMetricaService != null) {
                    try {
                        a(iAppMetricaService);
                        Yk yk = this.f12143b;
                        if (yk != null && !((C0358hi) yk).a()) {
                            return;
                        }
                        this.a.c();
                        return;
                    } catch (RemoteException unused) {
                    }
                }
                i4++;
                if (!c() || P1.f10461e.get()) {
                    return;
                }
            } while (i4 < 3);
        } catch (Throwable th) {
            a(th);
        }
    }

    public abstract void a(IAppMetricaService iAppMetricaService);

    public void a(Throwable th) {
    }

    public final void a(boolean z4) {
        this.f12144c = z4;
    }

    public final C0541p0 b() {
        return this.a;
    }

    public boolean c() {
        C0541p0 c0541p0 = this.a;
        synchronized (c0541p0) {
            try {
                if (c0541p0.f11801d == null) {
                    c0541p0.f11802e = new CountDownLatch(1);
                    H1 h12 = c0541p0.f11805h;
                    Context context = c0541p0.a;
                    h12.getClass();
                    Intent a = H1.a(context);
                    try {
                        c0541p0.f11804g.b(c0541p0.a);
                        c0541p0.a.bindService(a, c0541p0.f11807j, 1);
                    } catch (Throwable unused) {
                    }
                }
            } finally {
            }
        }
        this.a.a(5000L);
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        a();
        return z6.q.a;
    }

    public final boolean d() {
        return this.f12144c;
    }
}
