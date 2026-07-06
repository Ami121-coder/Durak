package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class Gl {
    public final C0576qa a = new C0576qa();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f10164b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public C0284em f10165c = null;

    /* renamed from: d, reason: collision with root package name */
    public final El f10166d = new El(this);

    public static final Gl a() {
        return Fl.a;
    }

    public final C0812zm a(Context context, R4 r4, Yl yl) {
        C0812zm c0812zm = (C0812zm) this.f10164b.get(r4.a);
        boolean z4 = true;
        if (c0812zm == null) {
            synchronized (this.f10164b) {
                try {
                    c0812zm = (C0812zm) this.f10164b.get(r4.a);
                    if (c0812zm == null) {
                        c0812zm = new C0812zm(new Am(context, r4.a, yl, this.f10166d));
                        c0812zm.f();
                        this.f10164b.put(r4.a, c0812zm);
                        z4 = false;
                    }
                } finally {
                }
            }
        }
        if (z4) {
            c0812zm.a(yl);
        }
        return c0812zm;
    }

    public final void a(R4 r4, Pl pl) {
        synchronized (this.f10164b) {
            try {
                this.a.a(r4.a, pl);
                C0284em c0284em = this.f10165c;
                if (c0284em != null) {
                    pl.a(c0284em);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
