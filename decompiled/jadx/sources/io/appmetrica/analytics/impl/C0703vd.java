package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* renamed from: io.appmetrica.analytics.impl.vd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0703vd {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final La f12073b;

    /* renamed from: c, reason: collision with root package name */
    public final C0774y9 f12074c;

    /* renamed from: d, reason: collision with root package name */
    public final Ae f12075d;

    /* renamed from: e, reason: collision with root package name */
    public final oo f12076e;

    /* renamed from: f, reason: collision with root package name */
    public volatile IdentifiersResult f12077f;

    public C0703vd(Context context, La la) {
        this(context, la, AbstractC0728wd.a(context), new Ae(context), new oo());
    }

    public C0703vd(Context context, La la, C0774y9 c0774y9, Ae ae, oo ooVar) {
        this.a = context;
        this.f12073b = la;
        this.f12074c = c0774y9;
        this.f12075d = ae;
        this.f12076e = ooVar;
        try {
            c0774y9.a();
            ae.a();
            c0774y9.b();
        } catch (Throwable unused) {
            this.f12074c.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.internal.IdentifiersResult a() {
        /*
            r5 = this;
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f12077f
            if (r0 == 0) goto L18
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r1 = r0.status
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK
            if (r1 != r2) goto L18
            io.appmetrica.analytics.impl.oo r1 = r5.f12076e
            java.lang.String r2 = r0.id
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.oo.a(r2)
            if (r1 == 0) goto L18
            return r0
        L18:
            r1 = 0
            io.appmetrica.analytics.impl.y9 r2 = r5.f12074c     // Catch: java.lang.Throwable -> L7d
            java.util.concurrent.locks.ReentrantLock r3 = r2.a     // Catch: java.lang.Throwable -> L7d
            r3.lock()     // Catch: java.lang.Throwable -> L7d
            io.appmetrica.analytics.impl.Z9 r2 = r2.f12225b     // Catch: java.lang.Throwable -> L7d
            r2.a()     // Catch: java.lang.Throwable -> L7d
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f12077f     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L3d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = r0.status     // Catch: java.lang.Throwable -> L7d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L7d
            if (r2 != r3) goto L3d
            io.appmetrica.analytics.impl.oo r2 = r5.f12076e     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = r0.id     // Catch: java.lang.Throwable -> L7d
            r2.getClass()     // Catch: java.lang.Throwable -> L7d
            boolean r2 = io.appmetrica.analytics.impl.oo.a(r3)     // Catch: java.lang.Throwable -> L7d
            if (r2 == 0) goto L3d
            goto L7d
        L3d:
            io.appmetrica.analytics.impl.Ae r2 = r5.f12075d     // Catch: java.lang.Throwable -> L7d
            android.content.Context r2 = r2.a     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = "ﵷ"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)     // Catch: java.lang.Throwable -> L7d
            java.io.File r2 = io.appmetrica.analytics.coreutils.internal.io.FileUtils.getFileFromSdkStorage(r2, r3)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = io.appmetrica.analytics.impl.Ka.a(r2)     // Catch: java.lang.Throwable -> L7d
            io.appmetrica.analytics.impl.oo r3 = r5.f12076e     // Catch: java.lang.Throwable -> L7d
            r3.getClass()     // Catch: java.lang.Throwable -> L7d
            boolean r3 = io.appmetrica.analytics.impl.oo.a(r2)     // Catch: java.lang.Throwable -> L7d
            if (r3 != 0) goto L68
            io.appmetrica.analytics.impl.La r2 = r5.f12073b     // Catch: java.lang.Throwable -> L7d
            android.content.Context r3 = r5.a     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = r2.a(r3)     // Catch: java.lang.Throwable -> L7d
            io.appmetrica.analytics.impl.Ae r3 = r5.f12075d     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = r3.a(r2)     // Catch: java.lang.Throwable -> L7d
        L68:
            io.appmetrica.analytics.impl.oo r3 = r5.f12076e     // Catch: java.lang.Throwable -> L7d
            r3.getClass()     // Catch: java.lang.Throwable -> L7d
            boolean r3 = io.appmetrica.analytics.impl.oo.a(r2)     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L7d
            io.appmetrica.analytics.internal.IdentifiersResult r3 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L7d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r4 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L7d
            r3.<init>(r2, r4, r1)     // Catch: java.lang.Throwable -> L7d
            r5.f12077f = r3     // Catch: java.lang.Throwable -> L7c
        L7c:
            r0 = r3
        L7d:
            io.appmetrica.analytics.impl.y9 r2 = r5.f12074c
            io.appmetrica.analytics.impl.Z9 r3 = r2.f12225b
            r3.b()
            java.util.concurrent.locks.ReentrantLock r2 = r2.a
            r2.unlock()
            if (r0 == 0) goto L8c
            goto L99
        L8c:
            io.appmetrica.analytics.internal.IdentifiersResult r0 = new io.appmetrica.analytics.internal.IdentifiersResult
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.UNKNOWN
            java.lang.String r3 = "ﵸ"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r0.<init>(r1, r2, r3)
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0703vd.a():io.appmetrica.analytics.internal.IdentifiersResult");
    }
}
