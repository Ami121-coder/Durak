package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.qb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0577qb implements Runnable {
    public final WeakReference a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f11865b;

    public RunnableC0577qb(Handler handler, J2 j2) {
        this.a = new WeakReference(handler);
        this.f11865b = new WeakReference(j2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = (Handler) this.a.get();
        J2 j2 = (J2) this.f11865b.get();
        if (handler == null || j2 == null) {
            return;
        }
        boolean f4 = j2.f10213b.f();
        if (!f4) {
            PublicLogger publicLogger = j2.f10214c;
            Set set = AbstractC0749x9.a;
            EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
            N3 n32 = new N3("", "", 3, 0, publicLogger);
            C0708vi c0708vi = j2.f10219h;
            Eh eh = j2.f10213b;
            c0708vi.getClass();
            c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        }
        if (f4) {
            return;
        }
        C0552pb.a(handler, j2, this);
    }
}
