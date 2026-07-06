package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.ni, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0509ni {
    public final HashMap a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final C0790z0 f11731b;

    public C0509ni(C0790z0 c0790z0) {
        this.f11731b = c0790z0;
    }

    public static C0509ni a() {
        return AbstractC0484mi.a;
    }

    public final C0306fi a(Context context, String str) {
        C0306fi c0306fi = (C0306fi) this.a.get(str);
        if (c0306fi == null) {
            synchronized (this.a) {
                try {
                    c0306fi = (C0306fi) this.a.get(str);
                    if (c0306fi == null) {
                        IHandlerExecutor a = C0215c4.l().f11002c.a();
                        this.f11731b.getClass();
                        if (C0765y0.f12195e == null) {
                            ((A9) a).f9925b.post(new RunnableC0459li(this, context));
                        }
                        c0306fi = new C0306fi(context.getApplicationContext(), str, new C0790z0());
                        this.a.put(str, c0306fi);
                        c0306fi.d(str);
                    }
                } finally {
                }
            }
        }
        return c0306fi;
    }
}
