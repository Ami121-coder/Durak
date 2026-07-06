package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.ph, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0558ph extends Qg {
    public C0558ph(Y4 y4) {
        super(y4);
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        ((C0446l5) this.a.f10825p).e();
        Qk qk = this.a.f10819j;
        synchronized (qk) {
            try {
                Ck b2 = qk.b(q5);
                if (b2.f10054g) {
                    b2.f10054g = false;
                    Tk tk = b2.f10049b;
                    tk.a(Application.s("ﳞ"), Boolean.FALSE);
                    tk.b();
                }
                if (qk.f10521g != 1) {
                    qk.b(qk.f10520f, q5);
                }
                qk.f10521g = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
