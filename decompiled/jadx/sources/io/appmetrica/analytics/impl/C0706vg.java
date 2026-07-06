package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.vg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0706vg {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final SafePackageManager f12078b;

    /* renamed from: c, reason: collision with root package name */
    public final Sa f12079c;

    /* renamed from: d, reason: collision with root package name */
    public final Ec f12080d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12081e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12082f;

    /* renamed from: g, reason: collision with root package name */
    public final String f12083g;

    public /* synthetic */ C0706vg(Context context) {
        this(context, new SafePackageManager(), AbstractC0766y1.a());
    }

    public C0706vg(Context context, SafePackageManager safePackageManager, Sa sa) {
        this.a = context;
        this.f12078b = safePackageManager;
        this.f12079c = sa;
        Ec ec = new Ec(0);
        ec.a(EnumC0457lg.f11625d, 1);
        ec.a(EnumC0457lg.f11624c, 2);
        this.f12080d = ec;
        this.f12081e = TimeUnit.DAYS.toSeconds(1L);
        this.f12082f = Application.s("ﵹ");
        this.f12083g = Application.s("ﵺ");
    }

    public static final int a(C0706vg c0706vg, C0482mg c0482mg, C0482mg c0482mg2) {
        int a = n7.a.a(c0482mg.f11674c - c0482mg2.f11674c);
        return a == 0 ? ((Number) c0706vg.f12080d.a(c0482mg.f11675d)).intValue() - ((Number) c0706vg.f12080d.a(c0482mg2.f11675d)).intValue() : a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
    
        if (((java.lang.Number) r5.b()).longValue() < r13.f12081e) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0482mg a(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0706vg.a(java.util.List):io.appmetrica.analytics.impl.mg");
    }
}
