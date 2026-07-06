package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public abstract class Ad implements Cdo, InterfaceC0393j2 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9928b;

    /* renamed from: c, reason: collision with root package name */
    public final ro f9929c;

    /* renamed from: d, reason: collision with root package name */
    public final K2 f9930d;

    /* renamed from: e, reason: collision with root package name */
    public PublicLogger f9931e = PublicLogger.getAnonymousInstance();

    public Ad(int i4, String str, ro roVar, K2 k22) {
        this.f9928b = i4;
        this.a = str;
        this.f9929c = roVar;
        this.f9930d = k22;
    }

    public final C0286eo a() {
        C0286eo c0286eo = new C0286eo();
        c0286eo.f11243b = this.f9928b;
        c0286eo.a = this.a.getBytes();
        c0286eo.f11245d = new C0338go();
        c0286eo.f11244c = new C0312fo();
        return c0286eo;
    }

    @Override // io.appmetrica.analytics.impl.Cdo
    public abstract /* synthetic */ void a(C0235co c0235co);

    @Override // io.appmetrica.analytics.impl.Cdo
    public final void a(PublicLogger publicLogger) {
        this.f9931e = publicLogger;
    }

    public final K2 b() {
        return this.f9930d;
    }

    public final String c() {
        return this.a;
    }

    public final ro d() {
        return this.f9929c;
    }

    public final int e() {
        return this.f9928b;
    }

    public final boolean f() {
        po a = this.f9929c.a(this.a);
        if (a.a) {
            return true;
        }
        this.f9931e.warning(Application.s("\uf6c1") + this.a + Application.s("\uf6c2") + ((String) Nn.a.get(this.f9928b)) + Application.s("\uf6c3") + a.f11844b, new Object[0]);
        return false;
    }
}
