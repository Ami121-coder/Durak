package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.bm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0207bm {
    public static final Set a = a7.i0.i(new String[]{Application.s("\ufaf9"), Application.s("\ufafa"), Application.s("\ufafb"), Application.s("\ufafc"), Application.s("\ufaf7"), Application.s("\ufaf8")});

    /* renamed from: b, reason: collision with root package name */
    public static final SystemTimeProvider f10992b = new SystemTimeProvider();

    /* renamed from: c, reason: collision with root package name */
    public static final D3 f10993c = new D3();

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0027. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0017 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(io.appmetrica.analytics.impl.C0284em r5, java.util.Collection r6, java.util.Map r7, l7.a r8) {
        /*
            r0 = 1
            if (r6 == 0) goto Lc5
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto Lb
            goto Lc5
        Lb:
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L13
            goto Lc5
        L13:
            java.util.Iterator r6 = r6.iterator()
        L17:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lc5
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.hashCode()
            switch(r2) {
                case -1367801046: goto L99;
                case 155670667: goto L85;
                case 299713912: goto L71;
                case 530949152: goto L54;
                case 703740463: goto L40;
                case 1117383061: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto La5
        L2b:
            java.lang.String r2 = "\ufafb"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L38
            goto La5
        L38:
            java.lang.String r1 = r5.a
            boolean r1 = a(r1)
            goto Lc2
        L40:
            java.lang.String r2 = "\ufaf7"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4d
            goto La5
        L4d:
            java.lang.String r1 = r5.f11219j
            boolean r1 = a(r1)
            goto Lc2
        L54:
            java.lang.String r2 = "\ufaf9"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L61
            goto La5
        L61:
            io.appmetrica.analytics.impl.D3 r1 = io.appmetrica.analytics.impl.AbstractC0207bm.f10993c
            java.lang.Object r2 = r8.invoke()
            io.appmetrica.analytics.impl.A3 r2 = (io.appmetrica.analytics.impl.A3) r2
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.D3.a(r7, r5, r2)
            goto Lc2
        L71:
            java.lang.String r2 = "\ufafa"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7e
            goto La5
        L7e:
            java.lang.String r1 = r5.f11211b
            boolean r1 = a(r1)
            goto Lc2
        L85:
            java.lang.String r2 = "\ufafc"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L92
            goto La5
        L92:
            java.lang.String r1 = r5.f11218i
            boolean r1 = a(r1)
            goto Lc2
        L99:
            java.lang.String r2 = "\ufaf8"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lbc
        La5:
            boolean r1 = r5.f11232w
            if (r1 != 0) goto Lc4
            long r1 = r5.f11224o
            io.appmetrica.analytics.impl.Bm r3 = r5.f11235z
            int r3 = r3.a
            long r3 = (long) r3
            long r1 = r1 + r3
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r3 = io.appmetrica.analytics.impl.AbstractC0207bm.f10992b
            long r3 = r3.currentTimeSeconds()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L17
            goto Lc4
        Lbc:
            java.lang.String r1 = r5.f11213d
            boolean r1 = a(r1)
        Lc2:
            if (r1 != 0) goto L17
        Lc4:
            r0 = 0
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.AbstractC0207bm.a(io.appmetrica.analytics.impl.em, java.util.Collection, java.util.Map, l7.a):boolean");
    }

    public static final boolean a(String str) {
        return !(str == null || str.length() == 0);
    }
}
