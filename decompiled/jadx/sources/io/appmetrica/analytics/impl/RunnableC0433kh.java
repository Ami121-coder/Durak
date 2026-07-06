package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.kh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0433kh implements Runnable {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Q5 f11577b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f11578c;

    /* renamed from: d, reason: collision with root package name */
    public final C0189b4 f11579d;

    public RunnableC0433kh(Context context, Q5 q5, Bundle bundle, C0189b4 c0189b4) {
        this.a = context;
        this.f11577b = q5;
        this.f11578c = bundle;
        this.f11579d = c0189b4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            I3 a = I3.a(this.a, this.f11578c);
            if (a == null) {
                return;
            }
            Q3 a3 = Q3.a(a);
            C0256dj v4 = C0526oa.I.v();
            v4.a(a.f10186b.getAppVersion(), a.f10186b.getAppBuildNumber());
            v4.a(a.f10186b.getDeviceType());
            C0570q4 c0570q4 = new C0570q4(new Yl(a), new C0545p4(a.f10186b, AbstractC0351hb.c(a.a.a.getAsString(Application.s("ﱈ")))), a.a.f9935b);
            this.f11579d.a(a3, c0570q4).a(this.f11577b, c0570q4);
        } catch (Throwable th) {
            Pj pj = AbstractC0510nj.a;
            String str = Application.s("ﱉ") + this.f11577b.f10491d + Application.s("ﱊ") + this.f11577b.f10492e + Application.s("ﱋ") + th.getMessage();
            pj.getClass();
            pj.a(new C0535oj(str, th));
        }
    }
}
