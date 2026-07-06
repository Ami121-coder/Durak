package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.screenshot.impl.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0826m {
    public final C0823j a;

    /* renamed from: b, reason: collision with root package name */
    public final C0827n f12480b;

    /* renamed from: c, reason: collision with root package name */
    public final C0824k f12481c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0826m(io.appmetrica.analytics.screenshot.impl.F r5) {
        /*
            r4 = this;
            io.appmetrica.analytics.screenshot.impl.z r0 = r5.a()
            r1 = 0
            if (r0 == 0) goto Ld
            io.appmetrica.analytics.screenshot.impl.j r2 = new io.appmetrica.analytics.screenshot.impl.j
            r2.<init>(r0)
            goto Le
        Ld:
            r2 = r1
        Le:
            io.appmetrica.analytics.screenshot.impl.H r0 = r5.c()
            if (r0 == 0) goto L1a
            io.appmetrica.analytics.screenshot.impl.n r3 = new io.appmetrica.analytics.screenshot.impl.n
            r3.<init>(r0)
            goto L1b
        L1a:
            r3 = r1
        L1b:
            io.appmetrica.analytics.screenshot.impl.B r5 = r5.b()
            if (r5 == 0) goto L26
            io.appmetrica.analytics.screenshot.impl.k r1 = new io.appmetrica.analytics.screenshot.impl.k
            r1.<init>(r5)
        L26:
            r4.<init>(r2, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.screenshot.impl.C0826m.<init>(io.appmetrica.analytics.screenshot.impl.F):void");
    }

    public C0826m(C0823j c0823j, C0827n c0827n, C0824k c0824k) {
        this.a = c0823j;
        this.f12480b = c0827n;
        this.f12481c = c0824k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(C0826m.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("ﾭ"));
        }
        C0826m c0826m = (C0826m) obj;
        return kotlin.jvm.internal.p.e(this.a, c0826m.a) && kotlin.jvm.internal.p.e(this.f12480b, c0826m.f12480b) && kotlin.jvm.internal.p.e(this.f12481c, c0826m.f12481c);
    }

    public final int hashCode() {
        C0823j c0823j = this.a;
        int hashCode = (c0823j != null ? c0823j.hashCode() : 0) * 31;
        C0827n c0827n = this.f12480b;
        int hashCode2 = (hashCode + (c0827n != null ? c0827n.hashCode() : 0)) * 31;
        C0824k c0824k = this.f12481c;
        return hashCode2 + (c0824k != null ? c0824k.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("ﾮ") + this.a + Application.s("ﾯ") + this.f12480b + Application.s("ﾰ") + this.f12481c + ')';
    }
}
