package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class V4 extends U4 {
    public V4(Y4 y4) {
        super(y4);
    }

    @Override // io.appmetrica.analytics.impl.U4
    public final boolean b(int i4) {
        return i4 < 113;
    }

    @Override // io.appmetrica.analytics.impl.U4
    public final void c() {
        String s4 = Application.s("罹");
        String s5 = Application.s("裏");
        Ve ve = this.a.f10812c;
        try {
            Tk tk = new Tk(ve, Application.s("裡"));
            Long a = tk.f10618c.a(s5);
            if (a != null) {
                tk.a(s5, Long.valueOf(TimeUnit.SECONDS.toMillis(a.longValue())));
            }
            Long a3 = tk.f10618c.a(s4);
            if (a3 != null) {
                tk.a(s4, Long.valueOf(TimeUnit.SECONDS.toMillis(a3.longValue())));
            }
        } catch (Throwable unused) {
        }
        try {
            Tk tk2 = new Tk(ve, Application.s("里"));
            Long a5 = tk2.f10618c.a(s5);
            if (a5 != null) {
                tk2.a(s5, Long.valueOf(TimeUnit.SECONDS.toMillis(a5.longValue())));
            }
            Long a6 = tk2.f10618c.a(s4);
            if (a6 != null) {
                tk2.a(s4, Long.valueOf(TimeUnit.SECONDS.toMillis(a6.longValue())));
            }
        } catch (Throwable unused2) {
        }
    }
}
