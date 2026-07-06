package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.p0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0541p0 {

    /* renamed from: k, reason: collision with root package name */
    public static final long f11798k = TimeUnit.SECONDS.toMillis(10);
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final ICommonExecutor f11799b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11800c;

    /* renamed from: d, reason: collision with root package name */
    public IAppMetricaService f11801d;

    /* renamed from: e, reason: collision with root package name */
    public CountDownLatch f11802e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f11803f;

    /* renamed from: g, reason: collision with root package name */
    public final G1 f11804g;

    /* renamed from: h, reason: collision with root package name */
    public final H1 f11805h;

    /* renamed from: i, reason: collision with root package name */
    public final RunnableC0491n0 f11806i;

    /* renamed from: j, reason: collision with root package name */
    public final ServiceConnectionC0516o0 f11807j;

    public C0541p0(Context context, ICommonExecutor iCommonExecutor) {
        this(context, iCommonExecutor, C0215c4.l().e(), new H1());
    }

    public C0541p0(Context context, ICommonExecutor iCommonExecutor, G1 g12, H1 h12) {
        this.f11801d = null;
        this.f11803f = new Object();
        this.f11806i = new RunnableC0491n0(this);
        this.f11807j = new ServiceConnectionC0516o0(this);
        this.a = context.getApplicationContext();
        this.f11799b = iCommonExecutor;
        this.f11800c = false;
        this.f11804g = g12;
        this.f11805h = h12;
    }

    public final void a(Long l4) {
        try {
            synchronized (this) {
                try {
                    CountDownLatch countDownLatch = this.f11802e;
                    if (countDownLatch == null) {
                        return;
                    }
                    countDownLatch.await(l4.longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException unused) {
        }
    }

    public final synchronized boolean a() {
        return this.f11801d != null;
    }

    public final void b() {
        synchronized (this.f11803f) {
            this.f11799b.remove(this.f11806i);
        }
    }

    public final void c() {
        ICommonExecutor iCommonExecutor = this.f11799b;
        synchronized (this.f11803f) {
            try {
                iCommonExecutor.remove(this.f11806i);
                if (!this.f11800c) {
                    iCommonExecutor.executeDelayed(this.f11806i, f11798k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
