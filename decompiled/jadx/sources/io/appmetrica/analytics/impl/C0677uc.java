package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.uc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0677uc implements G8 {
    public final Pg a;

    /* renamed from: b, reason: collision with root package name */
    public final Ve f12031b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12032c = Application.s("﵍");

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f12033d;

    public C0677uc(Pg pg, C0545p4 c0545p4, Ve ve) {
        this.a = pg;
        this.f12031b = ve;
        this.f12033d = new AtomicBoolean(ve.a(false) || a(c0545p4));
    }

    public static boolean a(C0545p4 c0545p4) {
        String str = c0545p4.a;
        return (str == null || kotlin.jvm.internal.p.e(str, Application.s("﵎"))) ? false : true;
    }

    public final void a() {
        if (this.f12033d.compareAndSet(false, true)) {
            this.f12031b.b(true);
            a(Application.s("﵏"));
        }
    }

    public final void a(String str) {
        try {
            Pj pj = AbstractC0510nj.a;
            String str2 = this.f12032c;
            JSONObject put = new JSONObject().put(Application.s("ﵐ"), str).put(Application.s("ﵑ"), FrameworkDetector.framework());
            String s4 = Application.s("ﵒ");
            N9 i4 = C0526oa.I.i();
            String s5 = Application.s("ﵓ");
            Bundle applicationMetaData = i4.f10400d.getApplicationMetaData(i4.a);
            JSONObject put2 = put.put(s4, applicationMetaData != null ? applicationMetaData.getString(s5) : null);
            String s6 = Application.s("ﵔ");
            C0461lk c0461lk = C0526oa.I.D;
            String jSONObject = put2.put(s6, TimeUnit.SECONDS.convert(c0461lk.a.currentTimeMillis() - c0461lk.f11634b, TimeUnit.MILLISECONDS)).toString();
            pj.getClass();
            pj.a(new Nj(str2, jSONObject));
        } catch (Throwable unused) {
        }
    }

    @Override // io.appmetrica.analytics.impl.G8
    public final boolean b() {
        String str;
        if (!this.f12033d.get() && (str = ((C0408jh) this.a.a()).f11511m) != null && !kotlin.jvm.internal.p.e(str, Application.s("﵎")) && this.f12033d.compareAndSet(false, true)) {
            this.f12031b.b(true);
            a(Application.s("ﵕ"));
        }
        return this.f12033d.get();
    }
}
