package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import java.io.File;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.d4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0241d4 {
    public final C0192b7 a;

    /* renamed from: b, reason: collision with root package name */
    public C0651tb f11106b;

    /* renamed from: c, reason: collision with root package name */
    public C0676ub f11107c;

    /* renamed from: d, reason: collision with root package name */
    public C0171ac f11108d;

    public C0241d4(File file) {
        this.a = new C0192b7(file);
    }

    public final synchronized Ia a(Context context) {
        C0676ub c0676ub;
        c0676ub = this.f11107c;
        if (c0676ub == null) {
            c0676ub = new C0676ub(c(context));
            this.f11107c = c0676ub;
        }
        return c0676ub;
    }

    public final synchronized Ia b(Context context) {
        return c(context);
    }

    public final Ia c(Context context) {
        C0171ac c0171ac;
        C0651tb c0651tb = this.f11106b;
        if (c0651tb == null) {
            synchronized (this) {
                c0171ac = this.f11108d;
                if (c0171ac == null) {
                    C0192b7 c0192b7 = this.a;
                    String a = new C0166a7(c0192b7.a, c0192b7.f10974b, true).a(context, new O3());
                    N6 n6 = AbstractC0745x5.f12156c;
                    n6.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put(Application.s("ﭔ"), InterfaceC0670u5.a);
                    C0337gn c0337gn = n6.f10394c;
                    X6 x6 = n6.a;
                    T6 t62 = x6.f10783c;
                    U6 u6 = x6.f10784d;
                    C0576qa c0576qa = new C0576qa(false);
                    c0576qa.a(112, new P3());
                    C0414jn c0414jn = new C0414jn(Application.s("ﭕ"), hashMap);
                    c0337gn.getClass();
                    c0171ac = new C0171ac(context, a, new Z9(a), new C0363hn(t62, u6, c0576qa, c0414jn));
                    this.f11108d = c0171ac;
                }
            }
            c0651tb = new C0651tb(c0171ac);
            this.f11106b = c0651tb;
        }
        return c0651tb;
    }
}
