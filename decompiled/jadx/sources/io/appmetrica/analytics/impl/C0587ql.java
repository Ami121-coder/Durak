package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* renamed from: io.appmetrica.analytics.impl.ql, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0587ql {
    public final Dc a;

    /* renamed from: b, reason: collision with root package name */
    public final Cc f11891b;

    public C0587ql(Dc dc, Cc cc) {
        this.a = dc;
        this.f11891b = cc;
    }

    public C0587ql(PublicLogger publicLogger, String str) {
        this(new Dc(str, publicLogger), new Cc(str, publicLogger));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean a(Gc gc, String str, String str2) {
        try {
            int size = gc.size();
            int i4 = this.a.f10067c.a;
            if (size >= i4 && (i4 != gc.size() || !gc.containsKey(str))) {
                Dc dc = this.a;
                dc.f10068d.warning(Application.s("ﳱ"), dc.f10069e, Integer.valueOf(dc.f10067c.a), str);
                return false;
            }
            this.f11891b.getClass();
            int i5 = gc.a;
            if (str2 != null) {
                i5 += str2.length();
            }
            if (gc.containsKey(str)) {
                String str3 = (String) gc.get(str);
                if (str3 != null) {
                    i5 -= str3.length();
                }
            } else {
                i5 += str.length();
            }
            if (i5 <= 4500) {
                gc.put(str, str2);
                return true;
            }
            Cc cc = this.f11891b;
            cc.f10040b.warning(Application.s("ﳲ"), cc.a, 4500, str);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(Gc gc, String str, String str2) {
        if (gc == null) {
            return false;
        }
        String a = this.a.a.a(str);
        String a3 = this.a.f10066b.a(str2);
        if (!gc.containsKey(a)) {
            if (a3 != null) {
                return a(gc, a, a3);
            }
            return false;
        }
        String str3 = (String) gc.get(a);
        if (a3 == null || !a3.equals(str3)) {
            return a(gc, a, a3);
        }
        return false;
    }
}
