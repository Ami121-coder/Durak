package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class Wj {
    public volatile long a;

    /* renamed from: b, reason: collision with root package name */
    public Ye f10773b;

    /* renamed from: c, reason: collision with root package name */
    public TimeProvider f10774c;

    public static Wj c() {
        return Vj.a;
    }

    public final synchronized long a() {
        return (System.currentTimeMillis() / 1000) + this.a;
    }

    public final synchronized void a(long j2, Long l4) {
        try {
            this.a = (j2 - this.f10774c.currentTimeMillis()) / 1000;
            boolean z4 = true;
            if (this.f10773b.b(true)) {
                if (l4 != null) {
                    long abs = Math.abs(j2 - this.f10774c.currentTimeMillis());
                    Ye ye = this.f10773b;
                    if (abs <= TimeUnit.SECONDS.toMillis(l4.longValue())) {
                        z4 = false;
                    }
                    ye.d(z4);
                } else {
                    this.f10773b.d(false);
                }
            }
            this.f10773b.d(this.a);
            this.f10773b.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(Ye ye, TimeProvider timeProvider) {
        this.f10773b = ye;
        this.a = ye.a(0);
        this.f10774c = timeProvider;
    }

    public final synchronized void b() {
        this.f10773b.d(false);
        this.f10773b.b();
    }

    public final synchronized long d() {
        return this.a;
    }

    public final synchronized void e() {
        a(C0526oa.I.y(), new SystemTimeProvider());
    }

    public final synchronized boolean f() {
        return this.f10773b.b(true);
    }
}
