package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class Y4 implements Qa, Fa, InterfaceC0382ih {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final R4 f10811b;

    /* renamed from: c, reason: collision with root package name */
    public final Ve f10812c;

    /* renamed from: d, reason: collision with root package name */
    public final Ye f10813d;

    /* renamed from: e, reason: collision with root package name */
    public final M6 f10814e;

    /* renamed from: f, reason: collision with root package name */
    public final C0633si f10815f;

    /* renamed from: g, reason: collision with root package name */
    public final Y8 f10816g;

    /* renamed from: h, reason: collision with root package name */
    public final C0391j0 f10817h;

    /* renamed from: i, reason: collision with root package name */
    public final C0416k0 f10818i;

    /* renamed from: j, reason: collision with root package name */
    public final Qk f10819j;

    /* renamed from: k, reason: collision with root package name */
    public final Pg f10820k;

    /* renamed from: l, reason: collision with root package name */
    public final N8 f10821l;

    /* renamed from: m, reason: collision with root package name */
    public final PublicLogger f10822m;

    /* renamed from: n, reason: collision with root package name */
    public final C0450l9 f10823n;

    /* renamed from: o, reason: collision with root package name */
    public final T4 f10824o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0599r9 f10825p;

    /* renamed from: q, reason: collision with root package name */
    public final C0494n3 f10826q;

    /* renamed from: r, reason: collision with root package name */
    public final TimePassedChecker f10827r;

    /* renamed from: s, reason: collision with root package name */
    public final C0630sf f10828s;

    /* renamed from: t, reason: collision with root package name */
    public final wo f10829t;

    /* renamed from: u, reason: collision with root package name */
    public final Ik f10830u;

    /* renamed from: v, reason: collision with root package name */
    public final C0568q2 f10831v;

    public Y4(Context context, R4 r4, C0416k0 c0416k0, TimePassedChecker timePassedChecker, C0242d5 c0242d5, C0545p4 c0545p4) {
        this.a = context.getApplicationContext();
        this.f10811b = r4;
        this.f10818i = c0416k0;
        this.f10827r = timePassedChecker;
        wo f4 = c0242d5.f();
        this.f10829t = f4;
        this.f10828s = C0526oa.k().t();
        Ve a = c0242d5.e().a();
        this.f10812c = a;
        this.f10831v = c0242d5.a(a);
        Pg a3 = c0242d5.a(this);
        this.f10820k = a3;
        PublicLogger a5 = c0242d5.d().a();
        this.f10822m = a5;
        this.f10813d = C0526oa.k().y();
        C0391j0 a6 = c0416k0.a(r4, a5, a);
        this.f10817h = a6;
        this.f10821l = c0242d5.a();
        M6 b2 = c0242d5.b(this);
        this.f10814e = b2;
        C0683ui d3 = c0242d5.d(this);
        this.f10824o = C0242d5.b();
        w();
        Qk a7 = C0242d5.a(this, f4, new X4(this));
        this.f10819j = a7;
        a5.info(Application.s("\uf722"), r4.toString(), a6.a().a);
        Ik c2 = c0242d5.c();
        this.f10830u = c2;
        this.f10823n = c0242d5.a(a, f4, a7, b2, a6, c2, d3);
        Y8 c4 = C0242d5.c(this);
        this.f10816g = c4;
        this.f10815f = C0242d5.a(this, c4);
        this.f10826q = c0242d5.b(a);
        this.f10825p = c0242d5.a(d3, b2, a3, c0545p4, r4, a);
        b2.d();
    }

    public Y4(Context context, C0284em c0284em, R4 r4, C0545p4 c0545p4, InterfaceC0331gh interfaceC0331gh, W4 w4) {
        this(context, r4, new C0416k0(), new TimePassedChecker(), new C0242d5(context, r4, c0545p4, w4, c0284em, interfaceC0331gh, C0526oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0526oa.k().l(), new Q4()), c0545p4);
    }

    public final boolean A() {
        C0408jh c0408jh = (C0408jh) this.f10820k.a();
        return c0408jh.f11512n && this.f10827r.didTimePassSeconds(this.f10823n.f11612k, c0408jh.f11518t, Application.s("\uf723"));
    }

    public final boolean B() {
        C0284em c0284em;
        C0630sf c0630sf = this.f10828s;
        c0630sf.f10510h.a(c0630sf.a);
        boolean z4 = ((C0556pf) c0630sf.c()).f11837d;
        Pg pg = this.f10820k;
        synchronized (pg) {
            c0284em = pg.f11825c.a;
        }
        return !(z4 && c0284em.f11226q);
    }

    public void C() {
    }

    @Override // io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Pl
    public final void a(Il il, C0284em c0284em) {
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Q5 q5) {
        String a = Pf.a(Application.s("\uf724"), EnumC0222cb.a(q5.f10491d), q5.getName(), q5.getValue());
        if (a != null) {
            this.f10822m.info(a, new Object[0]);
        }
        String str = this.f10811b.f10529b;
        if (TextUtils.isEmpty(str) || Application.s("\uf725").equals(str)) {
            return;
        }
        this.f10815f.a(q5, new C0608ri());
    }

    @Override // io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Pl
    public final synchronized void a(C0284em c0284em) {
        this.f10820k.a(c0284em);
        ((C0446l5) this.f10825p).e();
    }

    @Override // io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Fa
    public synchronized void a(C0545p4 c0545p4) {
        long j2;
        try {
            this.f10820k.a(c0545p4);
            boolean z4 = false;
            if (Boolean.TRUE.equals(c0545p4.f11816h)) {
                this.f10822m.setEnabled(true);
            } else {
                if (Boolean.FALSE.equals(c0545p4.f11816h)) {
                    this.f10822m.setEnabled(false);
                }
            }
            C0568q2 c0568q2 = this.f10831v;
            Set<String> set = c0545p4.f11823o;
            long currentTimeMillis = c0568q2.f11854d.currentTimeMillis();
            boolean z5 = false;
            for (String str : set) {
                Long l4 = (Long) c0568q2.f11855e.get(str);
                if (l4 != null) {
                    j2 = l4.longValue();
                } else {
                    j2 = -1;
                    z5 = true;
                }
                if (currentTimeMillis - j2 > c0568q2.f11852b) {
                    c0568q2.f11855e.put(str, Long.valueOf(currentTimeMillis));
                    z4 = true;
                }
            }
            if (z4) {
                c0568q2.a(c0568q2.f11855e);
                c0568q2.a.a(c0568q2.f11855e);
            }
            if (z5) {
                this.f10820k.e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(String str) {
        this.f10812c.j(str).b();
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final R4 b() {
        return this.f10811b;
    }

    public final void b(Q5 q5) {
        this.f10817h.a(q5.f10493f);
        C0366i0 a = this.f10817h.a();
        C0416k0 c0416k0 = this.f10818i;
        Ve ve = this.f10812c;
        synchronized (c0416k0) {
            if (a.f11405b > ve.d().f11405b) {
                ve.a(a).b();
                this.f10822m.info(Application.s("\uf726"), this.f10811b, a.a);
            }
        }
    }

    public CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.MANUAL;
    }

    public final void d() {
        C0391j0 c0391j0 = this.f10817h;
        synchronized (c0391j0) {
            c0391j0.a = new Gc();
        }
        this.f10818i.a(this.f10817h.a(), this.f10812c);
    }

    public final synchronized void e() {
        ((C0446l5) this.f10825p).d();
    }

    public final C0568q2 f() {
        return this.f10831v;
    }

    public final C0494n3 g() {
        return this.f10826q;
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final Context getContext() {
        return this.a;
    }

    public final Ve h() {
        return this.f10812c;
    }

    public final M6 i() {
        return this.f10814e;
    }

    public final N8 j() {
        return this.f10821l;
    }

    public final Y8 k() {
        return this.f10816g;
    }

    public final C0450l9 l() {
        return this.f10823n;
    }

    public final InterfaceC0599r9 m() {
        return this.f10825p;
    }

    public final C0408jh n() {
        return (C0408jh) this.f10820k.a();
    }

    public final String o() {
        return this.f10812c.j();
    }

    public final PublicLogger p() {
        return this.f10822m;
    }

    public final Ye q() {
        return this.f10813d;
    }

    public final Ik r() {
        return this.f10830u;
    }

    public final Qk s() {
        return this.f10819j;
    }

    public final C0284em t() {
        C0284em c0284em;
        Pg pg = this.f10820k;
        synchronized (pg) {
            c0284em = pg.f11825c.a;
        }
        return c0284em;
    }

    public final wo u() {
        return this.f10829t;
    }

    public final void v() {
        C0450l9 c0450l9 = this.f10823n;
        int i4 = c0450l9.f11611j;
        c0450l9.f11613l = i4;
        c0450l9.a.a(i4).b();
    }

    public final void w() {
        int optInt;
        int libraryApiLevel = AppMetrica.getLibraryApiLevel();
        wo woVar = this.f10829t;
        synchronized (woVar) {
            optInt = woVar.a.a().optInt(Application.s("\uf727"), 0);
        }
        if (optInt < libraryApiLevel) {
            this.f10824o.getClass();
            Iterator it = a7.r.e(new V4(this)).iterator();
            while (it.hasNext()) {
                ((U4) it.next()).a(optInt);
            }
            this.f10829t.b(libraryApiLevel);
        }
    }

    public final boolean x() {
        C0408jh c0408jh = (C0408jh) this.f10820k.a();
        return c0408jh.f11512n && c0408jh.isIdentifiersValid() && this.f10827r.didTimePassSeconds(this.f10823n.f11612k, c0408jh.f11517s, Application.s("\uf728"));
    }

    public final boolean y() {
        C0450l9 c0450l9 = this.f10823n;
        return c0450l9.f11613l < c0450l9.f11611j && ((C0408jh) this.f10820k.a()).f11513o && ((C0408jh) this.f10820k.a()).isIdentifiersValid();
    }

    public final void z() {
        Pg pg = this.f10820k;
        synchronized (pg) {
            pg.a = null;
        }
    }
}
