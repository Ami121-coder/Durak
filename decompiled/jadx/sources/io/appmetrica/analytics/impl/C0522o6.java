package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.o6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0522o6 {
    public final C0195ba a;

    /* renamed from: b, reason: collision with root package name */
    public final C0320g6 f11740b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f11741c;

    /* renamed from: d, reason: collision with root package name */
    public final C0169aa f11742d;

    public C0522o6(Context context) {
        this(context, new C0195ba(), new C0320g6(), C0169aa.a(context));
    }

    public C0522o6(Context context, C0195ba c0195ba, C0320g6 c0320g6, C0169aa c0169aa) {
        this.f11741c = context;
        this.a = c0195ba;
        this.f11740b = c0320g6;
        this.f11742d = c0169aa;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.C0682uh r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.f11741c
            java.io.File r0 = io.appmetrica.analytics.coreutils.internal.io.FileUtils.getCrashesDirectory(r0)
            io.appmetrica.analytics.impl.g6 r1 = r6.f11740b
            r1.getClass()
            if (r0 != 0) goto Lf
            goto Lbb
        Lf:
            boolean r1 = r0.exists()
            if (r1 == 0) goto L27
            boolean r1 = r0.isDirectory()
            if (r1 == 0) goto L1c
            goto L2d
        L1c:
            boolean r1 = r0.delete()
            if (r1 == 0) goto Lbb
            boolean r1 = r0.mkdir()
            goto L2b
        L27:
            boolean r1 = r0.mkdir()
        L2b:
            if (r1 == 0) goto Lbb
        L2d:
            io.appmetrica.analytics.impl.Eh r1 = r7.f12037e
            io.appmetrica.analytics.impl.Af r1 = r1.a
            android.content.ContentValues r2 = r1.a
            java.lang.String r3 = "ﲮ"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            java.lang.Integer r2 = r2.getAsInteger(r3)
            android.content.ContentValues r1 = r1.a
            java.lang.String r3 = "ﲯ"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            java.lang.String r1 = r1.getAsString(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = "ﲰ"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            io.appmetrica.analytics.impl.aa r2 = r6.f11742d
            io.appmetrica.analytics.impl.y9 r2 = r2.b(r1)
            java.util.concurrent.locks.ReentrantLock r3 = r2.a     // Catch: java.lang.Throwable -> Laf
            r3.lock()     // Catch: java.lang.Throwable -> Laf
            io.appmetrica.analytics.impl.Z9 r3 = r2.f12225b     // Catch: java.lang.Throwable -> Laf
            r3.a()     // Catch: java.lang.Throwable -> Laf
            io.appmetrica.analytics.impl.ba r3 = r6.a     // Catch: java.lang.Throwable -> Laf
            r3.getClass()     // Catch: java.lang.Throwable -> Laf
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> Laf
            r3.<init>(r0, r1)     // Catch: java.lang.Throwable -> Laf
            java.io.PrintWriter r0 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> Laf
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> Laf
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Laf
            r5.<init>(r3)     // Catch: java.lang.Throwable -> Laf
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Laf
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Laf
            io.appmetrica.analytics.impl.kb r3 = new io.appmetrica.analytics.impl.kb     // Catch: java.lang.Throwable -> Lb0
            io.appmetrica.analytics.impl.Q5 r4 = r7.a     // Catch: java.lang.Throwable -> Lb0
            io.appmetrica.analytics.impl.Eh r5 = r7.f12037e     // Catch: java.lang.Throwable -> Lb0
            java.util.HashMap r7 = r7.f12036d     // Catch: java.lang.Throwable -> Lb0
            r3.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r7 = r3.k()     // Catch: java.lang.Throwable -> Lb0
            r0.write(r7)     // Catch: java.lang.Throwable -> Lb0
            io.appmetrica.analytics.impl.ko.a(r0)
            r2.c()
            io.appmetrica.analytics.impl.aa r7 = r6.f11742d
            monitor-enter(r7)
            java.util.HashMap r0 = r7.f10924b     // Catch: java.lang.Throwable -> Lac
            r0.remove(r1)     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r7)
            goto Lbb
        Lac:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        Laf:
            r0 = 0
        Lb0:
            io.appmetrica.analytics.impl.ko.a(r0)
            r2.c()
            io.appmetrica.analytics.impl.aa r7 = r6.f11742d
            r7.a(r1)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0522o6.a(io.appmetrica.analytics.impl.uh):void");
    }
}
