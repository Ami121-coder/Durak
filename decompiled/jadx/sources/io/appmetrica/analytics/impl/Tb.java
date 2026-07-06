package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class Tb implements Qb, ToggleObserver {
    public final ArrayList a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final IHandlerExecutor f10597b = C0526oa.k().w().b();

    /* renamed from: c, reason: collision with root package name */
    public Jn f10598c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10599d;

    public static final void a(Tb tb, LocationControllerObserver locationControllerObserver, boolean z4) {
        tb.a.add(locationControllerObserver);
        if (z4) {
            if (tb.f10599d) {
                locationControllerObserver.startLocationTracking();
            } else {
                locationControllerObserver.stopLocationTracking();
            }
        }
    }

    public static final void a(Tb tb, boolean z4) {
        if (tb.f10599d != z4) {
            tb.f10599d = z4;
            l7.l lVar = z4 ? Rb.a : Sb.a;
            Iterator it = tb.a.iterator();
            while (it.hasNext()) {
                lVar.invoke((LocationControllerObserver) it.next());
            }
        }
    }

    public final void a(Toggle toggle) {
        Jn jn = new Jn(toggle);
        this.f10598c = jn;
        jn.f10265c.registerObserver(this, true);
    }

    public final void a(final LocationControllerObserver locationControllerObserver, final boolean z4) {
        this.f10597b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.sp
            @Override // java.lang.Runnable
            public final void run() {
                Tb.a(Tb.this, locationControllerObserver, z4);
            }
        });
    }

    public final void a(Object obj) {
        Jn jn = this.f10598c;
        if (jn == null) {
            kotlin.jvm.internal.p.w(Application.s("令"));
            jn = null;
        }
        jn.f10264b.a(obj);
    }

    public final void a(boolean z4) {
        Jn jn = this.f10598c;
        if (jn == null) {
            kotlin.jvm.internal.p.w(Application.s("令"));
            jn = null;
        }
        jn.a.a(z4);
    }

    public final void b(Object obj) {
        Jn jn = this.f10598c;
        if (jn == null) {
            kotlin.jvm.internal.p.w(Application.s("令"));
            jn = null;
        }
        jn.f10264b.b(obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.ToggleObserver
    public final void onStateChanged(final boolean z4) {
        this.f10597b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.rp
            @Override // java.lang.Runnable
            public final void run() {
                Tb.a(Tb.this, z4);
            }
        });
    }
}
