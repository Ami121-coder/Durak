package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Zl extends N5 {

    /* renamed from: b, reason: collision with root package name */
    public final A3 f10898b;

    public Zl(Context context, String str) {
        this(context, str, new SafePackageManager(), C0526oa.k().f());
    }

    public Zl(Context context, String str, SafePackageManager safePackageManager, A3 a3) {
        super(context, str, safePackageManager);
        this.f10898b = a3;
    }

    public final C0181am a() {
        return new C0181am();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.N5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0181am load(M5 m5) {
        C0181am c0181am = (C0181am) super.load(m5);
        C0284em c0284em = m5.a;
        c0181am.f10941d = c0284em.f11215f;
        c0181am.f10942e = c0284em.f11216g;
        Yl yl = (Yl) m5.componentArguments;
        String str = yl.a;
        if (str != null) {
            c0181am.f10943f = str;
            c0181am.f10944g = yl.f10875b;
        }
        Map<String, String> map = yl.f10876c;
        c0181am.f10945h = map;
        c0181am.f10946i = (C0618s3) this.f10898b.a(new C0618s3(map, T7.f10593c));
        Yl yl2 = (Yl) m5.componentArguments;
        c0181am.f10948k = yl2.f10877d;
        c0181am.f10947j = yl2.f10878e;
        C0284em c0284em2 = m5.a;
        c0181am.f10949l = c0284em2.f11225p;
        c0181am.f10950m = c0284em2.f11227r;
        long j2 = c0284em2.f11231v;
        if (c0181am.f10951n == 0) {
            c0181am.f10951n = j2;
        }
        return c0181am;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    public final BaseRequestConfig createBlankConfig() {
        return new C0181am();
    }
}
