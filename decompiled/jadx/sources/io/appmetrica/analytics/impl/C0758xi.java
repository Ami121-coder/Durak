package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.xi, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0758xi implements InterfaceC0231ck {

    /* renamed from: e, reason: collision with root package name */
    public static final C0733wi f12169e = new C0733wi();

    /* renamed from: f, reason: collision with root package name */
    public static final long f12170f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f12171g;
    public final C0541p0 a;

    /* renamed from: b, reason: collision with root package name */
    public final Xj f12172b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeProvider f12173c;

    /* renamed from: d, reason: collision with root package name */
    public final ICommonExecutor f12174d;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f12170f = timeUnit.toMillis(1L);
        f12171g = timeUnit.toMillis(4L);
    }

    public C0758xi(C0541p0 c0541p0, Xj xj) {
        this(c0541p0, xj, new SystemTimeProvider());
    }

    public C0758xi(C0541p0 c0541p0, Xj xj, TimeProvider timeProvider) {
        this.a = c0541p0;
        this.f12172b = xj;
        this.f12173c = timeProvider;
        this.f12174d = C0215c4.l().g().b();
    }

    public final void a(Af af) {
        ICommonExecutor iCommonExecutor = this.f12174d;
        Xj xj = this.f12172b;
        iCommonExecutor.submit(new C0604re(xj.f10793b, xj.f10794c, af));
    }

    public final void a(C0682uh c0682uh) {
        Callable og;
        ICommonExecutor iCommonExecutor = this.f12174d;
        if (c0682uh.f12034b) {
            Xj xj = this.f12172b;
            og = new C0243d6(xj.a, xj.f10793b, xj.f10794c, c0682uh);
        } else {
            Xj xj2 = this.f12172b;
            og = new Og(xj2.f10793b, xj2.f10794c, c0682uh);
        }
        iCommonExecutor.submit(og);
    }

    public final void b(Af af) {
        ICommonExecutor iCommonExecutor = this.f12174d;
        Xj xj = this.f12172b;
        iCommonExecutor.submit(new Di(xj.f10793b, xj.f10794c, af));
    }

    public final void b(C0682uh c0682uh) {
        long uptimeMillis = this.f12173c.uptimeMillis();
        Xj xj = this.f12172b;
        C0243d6 c0243d6 = new C0243d6(xj.a, xj.f10793b, xj.f10794c, c0682uh);
        long j2 = kotlin.jvm.internal.p.e(Looper.myLooper(), Looper.getMainLooper()) ? f12170f : f12171g;
        if (this.a.a()) {
            try {
                this.f12174d.submit(c0243d6).get(j2, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
        }
        if (c0243d6.f12144c) {
            return;
        }
        try {
            c0243d6.a();
            Thread.sleep(Math.max(0L, j2 - (this.f12173c.uptimeMillis() - uptimeMillis)));
        } catch (Throwable unused2) {
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0231ck
    public final void reportData(int i4, Bundle bundle) {
        ICommonExecutor iCommonExecutor = this.f12174d;
        Xj xj = this.f12172b;
        iCommonExecutor.submit(new Mn(xj.f10793b, xj.f10794c, i4, bundle));
    }
}
