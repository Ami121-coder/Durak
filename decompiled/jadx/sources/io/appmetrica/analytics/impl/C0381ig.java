package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Map;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.ig, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0381ig implements InterfaceC0278eg {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final C0708vi f11438b;

    /* renamed from: c, reason: collision with root package name */
    public final Ue f11439c;

    /* renamed from: d, reason: collision with root package name */
    public final M7 f11440d;

    /* renamed from: e, reason: collision with root package name */
    public final C0582qg f11441e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f11442f;

    public C0381ig(C0708vi c0708vi, Ue ue, Handler handler) {
        this(c0708vi, ue, handler, ue.s());
    }

    public C0381ig(C0708vi c0708vi, Ue ue, Handler handler, boolean z4) {
        this(c0708vi, ue, handler, z4, new M7(z4), new C0582qg());
    }

    public C0381ig(C0708vi c0708vi, Ue ue, Handler handler, boolean z4, M7 m7, C0582qg c0582qg) {
        this.f11438b = c0708vi;
        this.f11439c = ue;
        this.a = z4;
        this.f11440d = m7;
        this.f11441e = c0582qg;
        this.f11442f = handler;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        C0708vi c0708vi = this.f11438b;
        ResultReceiverC0631sg resultReceiverC0631sg = new ResultReceiverC0631sg(this.f11442f, this);
        c0708vi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable(Application.s("ﯭ"), resultReceiverC0631sg);
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3("", "", 4098, 0, anonymousInstance);
        n32.f10500m = bundle;
        G4 g4 = c0708vi.a;
        c0708vi.a(C0708vi.a(n32, g4), g4, 1, (Map) null);
    }

    public final synchronized void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            M7 m7 = this.f11440d;
            m7.f10355b = deferredDeeplinkListener;
            if (m7.a) {
                m7.a(1);
            } else {
                m7.a();
            }
            this.f11439c.u();
        } catch (Throwable th) {
            this.f11439c.u();
            throw th;
        }
    }

    public final synchronized void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            M7 m7 = this.f11440d;
            m7.f10356c = deferredDeeplinkParametersListener;
            if (m7.a) {
                m7.a(1);
            } else {
                m7.a();
            }
            this.f11439c.u();
        } catch (Throwable th) {
            this.f11439c.u();
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0278eg
    public final void a(C0482mg c0482mg) {
        String str = c0482mg == null ? null : c0482mg.a;
        if (this.a) {
            return;
        }
        synchronized (this) {
            M7 m7 = this.f11440d;
            this.f11441e.getClass();
            m7.f10357d = C0582qg.a(str);
            m7.a();
        }
    }
}
