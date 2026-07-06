package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.lh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0458lh extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final C0630sf f11627b;

    /* renamed from: c, reason: collision with root package name */
    public final wo f11628c;

    /* renamed from: d, reason: collision with root package name */
    public final SafePackageManager f11629d;

    /* renamed from: e, reason: collision with root package name */
    public final TimeProvider f11630e;

    public C0458lh(Y4 y4) {
        this(y4, y4.u(), C0526oa.k().t(), new SafePackageManager(), new SystemTimeProvider());
    }

    public C0458lh(Y4 y4, wo woVar, C0630sf c0630sf, SafePackageManager safePackageManager, SystemTimeProvider systemTimeProvider) {
        super(y4);
        this.f11628c = woVar;
        this.f11627b = c0630sf;
        this.f11629d = safePackageManager;
        this.f11630e = systemTimeProvider;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Y4 y4 = this.a;
        if (this.f11628c.d()) {
            return false;
        }
        Q5 a = ((C0408jh) y4.f10820k.a()).f11503e ? Q5.a(q5, EnumC0222cb.F) : Q5.a(q5, EnumC0222cb.f11045d);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Application.s("ﱚ"), (String) WrapUtils.getOrDefault(this.f11629d.getInstallerPackageName(y4.a, y4.f10811b.a), ""));
            String s4 = Application.s("ﱛ");
            C0630sf c0630sf = this.f11627b;
            c0630sf.f10510h.a(c0630sf.a);
            jSONObject.put(s4, ((C0556pf) c0630sf.c()).b());
        } catch (Throwable unused) {
        }
        a.setValue(jSONObject.toString());
        C0450l9 c0450l9 = y4.f10823n;
        c0450l9.a(a, Qk.a(c0450l9.f11604c.b(a), a.f10496i));
        wo woVar = this.f11628c;
        synchronized (woVar) {
            xo xoVar = woVar.a;
            xoVar.a(xoVar.a().put(Application.s("ﱜ"), true));
        }
        this.f11628c.a(this.f11630e.currentTimeMillis());
        return false;
    }
}
