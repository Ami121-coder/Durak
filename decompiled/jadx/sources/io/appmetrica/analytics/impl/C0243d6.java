package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ServiceInfo;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.internal.AppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.d6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0243d6 extends Og {

    /* renamed from: f, reason: collision with root package name */
    public final Context f11121f;

    /* renamed from: g, reason: collision with root package name */
    public final C0682uh f11122g;

    /* renamed from: h, reason: collision with root package name */
    public final C0621s6 f11123h;

    /* renamed from: i, reason: collision with root package name */
    public final L1 f11124i;

    /* renamed from: j, reason: collision with root package name */
    public final C0522o6 f11125j;

    public C0243d6(Context context, C0541p0 c0541p0, Yk yk, C0682uh c0682uh) {
        super(c0541p0, yk, c0682uh);
        this.f11121f = context;
        this.f11122g = c0682uh;
        this.f11123h = C0215c4.l().i();
        this.f11124i = C0215c4.l().f();
        this.f11125j = new C0522o6(context);
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final synchronized void a() {
        try {
            if (this.f12144c) {
                return;
            }
            this.f12144c = true;
            String a = this.f11123h.a.a();
            L1 l12 = this.f11124i;
            Context context = this.f11121f;
            l12.getClass();
            ServiceInfo serviceInfo = PackageManagerUtils.getServiceInfo(context, AppMetricaService.class);
            if (kotlin.jvm.internal.p.e(a, serviceInfo != null ? serviceInfo.processName : null)) {
                this.f11125j.a(this.f11122g);
            } else {
                this.a.c();
                this.f12144c = false;
                super.a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final boolean c() {
        this.f11125j.a(this.f11122g);
        return false;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        a();
        return z6.q.a;
    }
}
