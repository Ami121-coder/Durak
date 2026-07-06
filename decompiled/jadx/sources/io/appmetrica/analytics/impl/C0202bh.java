package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.bh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0202bh extends Qg {
    public C0202bh(Y4 y4) {
        super(y4);
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Ck ck;
        Sk sk;
        C0450l9 c0450l9 = this.a.f10823n;
        Qk qk = c0450l9.f11604c;
        if (qk.f10521g == 0) {
            ck = qk.f10518d.b();
            Ck b2 = qk.f10519e.b();
            if ((ck == null ? -1L : ck.f10051d) <= (b2 != null ? b2.f10051d : -1L)) {
                ck = b2;
            }
        } else {
            ck = qk.f10520f;
        }
        if (ck != null) {
            sk = new Sk();
            sk.a = ck.f10051d;
            long andIncrement = ck.f10053f.getAndIncrement();
            Tk tk = ck.f10049b;
            tk.a(Application.s("\ufaf2"), Long.valueOf(ck.f10053f.get()));
            tk.b();
            sk.f10568b = andIncrement;
            sk.f10569c = TimeUnit.MILLISECONDS.toSeconds(ck.f10057j);
            sk.f10570d = ck.f10050c.a;
        } else {
            long j2 = q5.f10497j;
            long a = qk.f10516b.a();
            M6 m6 = qk.a.f10814e;
            Uk uk = Uk.f10676c;
            m6.a(a, uk, j2);
            Sk sk2 = new Sk();
            sk2.a = a;
            sk2.f10570d = uk;
            sk2.f10568b = 0L;
            sk2.f10569c = 0L;
            sk = sk2;
        }
        c0450l9.a(q5, sk);
        return false;
    }
}
