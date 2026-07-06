package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class Qk {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk f10516b;

    /* renamed from: c, reason: collision with root package name */
    public final X4 f10517c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0313g f10518d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0313g f10519e;

    /* renamed from: f, reason: collision with root package name */
    public Ck f10520f;

    /* renamed from: g, reason: collision with root package name */
    public int f10521g = 0;

    public Qk(Y4 y4, Pk pk, X4 x4, C0376ia c0376ia, A2 a22) {
        this.a = y4;
        this.f10517c = x4;
        this.f10518d = c0376ia;
        this.f10519e = a22;
        this.f10516b = pk;
    }

    public static Sk a(Ck ck, long j2) {
        Sk sk = new Sk();
        sk.a = ck.f10051d;
        long andIncrement = ck.f10053f.getAndIncrement();
        Tk tk = ck.f10049b;
        tk.a(Application.s("碌"), Long.valueOf(ck.f10053f.get()));
        tk.b();
        sk.f10568b = andIncrement;
        Tk tk2 = ck.f10049b;
        long j4 = j2 - ck.f10052e;
        ck.f10057j = j4;
        tk2.a(Application.s("祿"), Long.valueOf(j4));
        sk.f10569c = TimeUnit.MILLISECONDS.toSeconds(ck.f10057j);
        sk.f10570d = ck.f10050c.a;
        return sk;
    }

    public final synchronized long a() {
        Ck ck;
        ck = this.f10520f;
        return ck == null ? 10000000000L : ck.f10051d - 1;
    }

    public final Ck a(Q5 q5) {
        this.a.f10822m.info(Application.s("綠"), new Object[0]);
        long j2 = q5.f10496i;
        AbstractC0313g abstractC0313g = this.f10518d;
        Dk dk = new Dk(j2, q5.f10497j);
        abstractC0313g.getClass();
        Ck a = abstractC0313g.a(dk);
        this.f10521g = 3;
        ((C0446l5) this.a.f10825p).e();
        X4 x4 = this.f10517c;
        x4.a.f10823n.a(Q5.a(q5, C0526oa.I.i()), a(a, j2));
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0144 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(io.appmetrica.analytics.impl.Ck r17, io.appmetrica.analytics.impl.Q5 r18) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Qk.a(io.appmetrica.analytics.impl.Ck, io.appmetrica.analytics.impl.Q5):boolean");
    }

    public final synchronized Ck b(Q5 q5) {
        try {
            if (this.f10521g == 0) {
                Ck b2 = this.f10518d.b();
                if (a(b2, q5)) {
                    this.f10520f = b2;
                    this.f10521g = 3;
                } else {
                    Ck b5 = this.f10519e.b();
                    if (a(b5, q5)) {
                        this.f10520f = b5;
                        this.f10521g = 2;
                    } else {
                        this.f10520f = null;
                        this.f10521g = 1;
                    }
                }
            }
            if (this.f10521g != 1 && !a(this.f10520f, q5)) {
                this.f10521g = 1;
                this.f10520f = null;
            }
            int a = L7.a(this.f10521g);
            if (a == 1) {
                Ck ck = this.f10520f;
                long j2 = q5.f10496i;
                ck.f10056i = j2;
                Tk tk = ck.f10049b;
                tk.a(Application.s("鹿"), Long.valueOf(j2));
                tk.b();
                return this.f10520f;
            }
            if (a == 2) {
                return this.f10520f;
            }
            this.a.f10822m.info(Application.s("錄"), new Object[0]);
            this.f10521g = 2;
            long j4 = q5.f10496i;
            AbstractC0313g abstractC0313g = this.f10519e;
            Dk dk = new Dk(j4, q5.f10497j);
            abstractC0313g.getClass();
            Ck a3 = abstractC0313g.a(dk);
            if (this.a.f10829t.c()) {
                X4 x4 = this.f10517c;
                x4.a.f10823n.a(Q5.a(q5, C0526oa.I.i()), a(a3, q5.f10496i));
            } else {
                int i4 = q5.f10491d;
                EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
                if (i4 == 6145) {
                    X4 x42 = this.f10517c;
                    x42.a.f10823n.a(q5, a(a3, j4));
                    X4 x43 = this.f10517c;
                    x43.a.f10823n.a(Q5.a(q5, C0526oa.I.i()), a(a3, j4));
                }
            }
            this.f10520f = a3;
            return a3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(Ck ck, Q5 q5) {
        if (ck.f10054g && ck.f10051d > 0) {
            X4 x4 = this.f10517c;
            Q5 a = Q5.a(q5, EnumC0222cb.f11048g);
            Sk sk = new Sk();
            sk.a = ck.f10051d;
            sk.f10570d = ck.f10050c.a;
            long andIncrement = ck.f10053f.getAndIncrement();
            Tk tk = ck.f10049b;
            tk.a(Application.s("碌"), Long.valueOf(ck.f10053f.get()));
            tk.b();
            sk.f10568b = andIncrement;
            sk.f10569c = TimeUnit.MILLISECONDS.toSeconds(Math.max(ck.f10056i - ck.f10052e, ck.f10057j));
            x4.a.f10823n.a(a, sk);
            if (ck.f10054g) {
                ck.f10054g = false;
                Tk tk2 = ck.f10049b;
                tk2.a(Application.s("論"), Boolean.FALSE);
                tk2.b();
            }
        }
        PublicLogger publicLogger = this.a.f10822m;
        int ordinal = ck.f10050c.a.ordinal();
        if (ordinal == 0) {
            publicLogger.info(Application.s("弄"), new Object[0]);
        } else if (ordinal == 1) {
            publicLogger.info(Application.s("壟"), new Object[0]);
        }
        synchronized (ck) {
            Tk tk3 = ck.f10049b;
            tk3.getClass();
            tk3.f10618c = new C0325gb();
            tk3.b();
            ck.f10055h = null;
        }
    }

    public final synchronized void c(Q5 q5) {
        try {
            if (this.f10521g == 0) {
                Ck b2 = this.f10518d.b();
                if (a(b2, q5)) {
                    this.f10520f = b2;
                    this.f10521g = 3;
                } else {
                    Ck b5 = this.f10519e.b();
                    if (a(b5, q5)) {
                        this.f10520f = b5;
                        this.f10521g = 2;
                    } else {
                        this.f10520f = null;
                        this.f10521g = 1;
                    }
                }
            }
            int a = L7.a(this.f10521g);
            if (a == 0) {
                this.f10520f = a(q5);
            } else if (a == 1) {
                b(this.f10520f, q5);
                this.f10520f = a(q5);
            } else if (a == 2) {
                if (a(this.f10520f, q5)) {
                    Ck ck = this.f10520f;
                    long j2 = q5.f10496i;
                    ck.f10056i = j2;
                    Tk tk = ck.f10049b;
                    tk.a(Application.s("鹿"), Long.valueOf(j2));
                    tk.b();
                } else {
                    this.f10520f = a(q5);
                }
            }
        } finally {
        }
    }
}
