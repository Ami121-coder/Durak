package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.dg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0253dg {
    public final C0432kg a;

    /* renamed from: b, reason: collision with root package name */
    public final Aa f11136b;

    /* renamed from: c, reason: collision with root package name */
    public final C0706vg f11137c;

    /* renamed from: d, reason: collision with root package name */
    public final z6.f f11138d = kotlin.d.b(new C0175ag(this));

    /* renamed from: e, reason: collision with root package name */
    public final z6.f f11139e = kotlin.d.b(new Yf(this));

    /* renamed from: f, reason: collision with root package name */
    public final z6.f f11140f = kotlin.d.b(new C0227cg(this));

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f11141g = new ArrayList();

    public C0253dg(C0432kg c0432kg, C0681ug c0681ug, Aa aa, C0706vg c0706vg) {
        this.a = c0432kg;
        this.f11136b = aa;
        this.f11137c = c0706vg;
    }

    public static final Vf a(C0253dg c0253dg) {
        return (Vf) c0253dg.f11138d.getValue();
    }

    public static final void a(C0253dg c0253dg, C0482mg c0482mg, Vf vf) {
        boolean e4;
        c0253dg.f11141g.add(c0482mg);
        C0706vg c0706vg = c0253dg.f11137c;
        if (c0482mg == null) {
            c0706vg.getClass();
        } else {
            SafePackageManager safePackageManager = c0706vg.f12078b;
            Context context = c0706vg.a;
            String installerPackageName = safePackageManager.getInstallerPackageName(context, context.getPackageName());
            int ordinal = c0482mg.f11675d.ordinal();
            if (ordinal == 1) {
                e4 = kotlin.jvm.internal.p.e(c0706vg.f12082f, installerPackageName);
            } else if (ordinal == 2) {
                e4 = kotlin.jvm.internal.p.e(c0706vg.f12083g, installerPackageName);
            }
            if (e4) {
                c0253dg.a(c0482mg);
                return;
            }
        }
        vf.a();
    }

    public final void a(C0482mg c0482mg) {
        C0432kg c0432kg = this.a;
        synchronized (c0432kg) {
            c0432kg.f11573b = c0482mg;
            c0432kg.f11574c = true;
            c0432kg.f11575d.a(c0482mg);
            c0432kg.f11575d.d();
            c0432kg.a(c0432kg.f11573b);
        }
    }
}
