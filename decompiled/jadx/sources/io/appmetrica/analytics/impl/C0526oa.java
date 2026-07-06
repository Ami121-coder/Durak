package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.ReferenceHolder;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.oa, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0526oa {
    public static volatile C0526oa I;
    public volatile N9 C;
    public C0760xk H;
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public volatile C0432kg f11761b;

    /* renamed from: c, reason: collision with root package name */
    public volatile F6 f11762c;

    /* renamed from: e, reason: collision with root package name */
    public volatile S2 f11764e;

    /* renamed from: f, reason: collision with root package name */
    public volatile C0460lj f11765f;

    /* renamed from: g, reason: collision with root package name */
    public volatile U f11766g;

    /* renamed from: h, reason: collision with root package name */
    public volatile C0187b2 f11767h;

    /* renamed from: i, reason: collision with root package name */
    public volatile PlatformIdentifiers f11768i;

    /* renamed from: j, reason: collision with root package name */
    public volatile C0630sf f11769j;

    /* renamed from: k, reason: collision with root package name */
    public volatile A3 f11770k;

    /* renamed from: l, reason: collision with root package name */
    public volatile Ye f11771l;

    /* renamed from: m, reason: collision with root package name */
    public volatile zo f11772m;

    /* renamed from: n, reason: collision with root package name */
    public volatile C0256dj f11773n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Gb f11774o;

    /* renamed from: p, reason: collision with root package name */
    public C0811zl f11775p;

    /* renamed from: r, reason: collision with root package name */
    public volatile C0735wk f11777r;

    /* renamed from: w, reason: collision with root package name */
    public volatile Lb f11782w;

    /* renamed from: x, reason: collision with root package name */
    public volatile C0514nn f11783x;

    /* renamed from: y, reason: collision with root package name */
    public volatile C0636sl f11784y;

    /* renamed from: z, reason: collision with root package name */
    public volatile C0703vd f11785z;

    /* renamed from: q, reason: collision with root package name */
    public final C0501na f11776q = new C0501na();

    /* renamed from: s, reason: collision with root package name */
    public final Sc f11778s = new Sc();

    /* renamed from: t, reason: collision with root package name */
    public final Uc f11779t = new Uc();

    /* renamed from: u, reason: collision with root package name */
    public final C0336gm f11780u = new C0336gm();

    /* renamed from: v, reason: collision with root package name */
    public final C0257dk f11781v = new C0257dk();
    public final Od A = new Od();
    public final UtilityServiceProvider B = new UtilityServiceProvider();
    public final C0461lk D = new C0461lk();
    public final ReferenceHolder E = new ReferenceHolder();
    public final C0710vk F = new C0710vk();
    public final C0390j G = new C0390j();

    /* renamed from: d, reason: collision with root package name */
    public final C0411jk f11763d = new C0411jk();

    public C0526oa(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        if (I == null) {
            synchronized (C0526oa.class) {
                try {
                    if (I == null) {
                        I = new C0526oa(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
    }

    public static C0526oa k() {
        return I;
    }

    public final C0336gm A() {
        return this.f11780u;
    }

    public final C0760xk B() {
        File file;
        C0760xk c0760xk = this.H;
        if (c0760xk == null) {
            synchronized (this) {
                c0760xk = this.H;
                if (c0760xk == null) {
                    Context context = this.a;
                    String readSystemProperty = SystemPropertiesHelper.readSystemProperty(Application.s("ﲱ"));
                    String readSystemProperty2 = SystemPropertiesHelper.readSystemProperty(Application.s("ﲲ"));
                    if (kotlin.text.g.f0(readSystemProperty)) {
                        readSystemProperty = readSystemProperty2;
                    }
                    if (!kotlin.text.g.f0(readSystemProperty)) {
                        file = new File(readSystemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                        }
                        c0760xk = new C0760xk(file);
                        this.H = c0760xk;
                    }
                    file = null;
                    c0760xk = new C0760xk(file);
                    this.H = c0760xk;
                }
            }
        }
        return c0760xk;
    }

    public final C0514nn C() {
        C0514nn c0514nn = this.f11783x;
        if (c0514nn == null) {
            synchronized (this) {
                try {
                    c0514nn = this.f11783x;
                    if (c0514nn == null) {
                        c0514nn = new C0514nn(this.a);
                        this.f11783x = c0514nn;
                    }
                } finally {
                }
            }
        }
        return c0514nn;
    }

    public final synchronized zo D() {
        try {
            if (this.f11772m == null) {
                this.f11772m = new zo(this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11772m;
    }

    public final void E() {
        if (this.f11769j == null) {
            synchronized (this) {
                try {
                    if (this.f11769j == null) {
                        Pm a = Om.a(C0226cf.class);
                        Context context = this.a;
                        Qm qm = (Qm) a;
                        ProtobufStateStorage<Object> a3 = qm.a(context, qm.a(context));
                        C0226cf c0226cf = (C0226cf) a3.read();
                        this.f11769j = new C0630sf(this.a, a3, new C0406jf(), new C0174af(c0226cf), new C0605rf(), new Cif(this.a), new C0506nf(k().y()), new C0252df(), c0226cf, Application.s("ﲳ"));
                    }
                } finally {
                }
            }
        }
    }

    public final WaitForActivationDelayBarrier a() {
        return this.B.getActivationBarrier();
    }

    public final C0390j b() {
        return this.G;
    }

    public final U c() {
        U u2 = this.f11766g;
        if (u2 == null) {
            synchronized (this) {
                try {
                    u2 = this.f11766g;
                    if (u2 == null) {
                        u2 = new U(this.a, this.f11763d.a(), this.f11780u.b());
                        this.f11780u.a(u2);
                        this.f11766g = u2;
                    }
                } finally {
                }
            }
        }
        return u2;
    }

    public final C0187b2 d() {
        C0187b2 c0187b2 = this.f11767h;
        if (c0187b2 == null) {
            synchronized (this) {
                try {
                    c0187b2 = this.f11767h;
                    if (c0187b2 == null) {
                        c0187b2 = new C0187b2(this.a, AbstractC0213c2.a());
                        this.f11767h = c0187b2;
                    }
                } finally {
                }
            }
        }
        return c0187b2;
    }

    public final C0342h2 e() {
        return l().f10149b;
    }

    public final A3 f() {
        if (this.f11770k == null) {
            synchronized (this) {
                try {
                    if (this.f11770k == null) {
                        Pm a = Om.a(C0643t3.class);
                        Context context = this.a;
                        Qm qm = (Qm) a;
                        ProtobufStateStorage<Object> a3 = qm.a(context, qm.a(context));
                        this.f11770k = new A3(this.a, a3, new B3(), new C0519o3(), new E3(), new Si(this.a), new C3(y()), new C0544p3(), (C0643t3) a3.read(), Application.s("ﲴ"));
                    }
                } finally {
                }
            }
        }
        return this.f11770k;
    }

    public final Context g() {
        return this.a;
    }

    public final F6 h() {
        if (this.f11762c == null) {
            synchronized (this) {
                try {
                    if (this.f11762c == null) {
                        this.f11762c = new F6(new E6(y()));
                    }
                } finally {
                }
            }
        }
        return this.f11762c;
    }

    public final N9 i() {
        N9 n9 = this.C;
        if (n9 == null) {
            synchronized (this) {
                try {
                    n9 = this.C;
                    if (n9 == null) {
                        n9 = new N9(this.a);
                        this.C = n9;
                    }
                } finally {
                }
            }
        }
        return n9;
    }

    public final PermissionExtractor j() {
        C0636sl c0636sl = this.f11784y;
        if (c0636sl != null) {
            return c0636sl;
        }
        synchronized (this) {
            try {
                C0636sl c0636sl2 = this.f11784y;
                if (c0636sl2 != null) {
                    return c0636sl2;
                }
                C0636sl c0636sl3 = new C0636sl(p().f12146c.getAskForPermissionStrategy());
                this.f11784y = c0636sl3;
                return c0636sl3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Gb l() {
        Gb gb = this.f11774o;
        if (gb == null) {
            synchronized (this) {
                try {
                    gb = this.f11774o;
                    if (gb == null) {
                        gb = new Gb(new P2(this.a, this.f11763d.a()), new C0342h2());
                        this.f11774o = gb;
                    }
                } finally {
                }
            }
        }
        return gb;
    }

    public final Lb m() {
        Lb lb = this.f11782w;
        if (lb == null) {
            synchronized (this) {
                try {
                    lb = this.f11782w;
                    if (lb == null) {
                        Context context = this.a;
                        LocationClient locationClient = (LocationClient) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(Application.s("ﲵ"), LocationClient.class);
                        lb = locationClient == null ? new Nb() : new Mb(context, new Tb(), locationClient);
                        this.f11782w = lb;
                    }
                } finally {
                }
            }
        }
        return lb;
    }

    public final Lb n() {
        return m();
    }

    public final Uc o() {
        return this.f11779t;
    }

    public final C0735wk p() {
        C0735wk c0735wk = this.f11777r;
        if (c0735wk == null) {
            synchronized (this) {
                try {
                    c0735wk = this.f11777r;
                    if (c0735wk == null) {
                        c0735wk = new C0735wk();
                        this.f11777r = c0735wk;
                    }
                } finally {
                }
            }
        }
        return c0735wk;
    }

    public final C0703vd q() {
        C0703vd c0703vd = this.f11785z;
        if (c0703vd == null) {
            synchronized (this) {
                try {
                    c0703vd = this.f11785z;
                    if (c0703vd == null) {
                        c0703vd = new C0703vd(this.a, new mo());
                        this.f11785z = c0703vd;
                    }
                } finally {
                }
            }
        }
        return c0703vd;
    }

    public final Od r() {
        return this.A;
    }

    public final PlatformIdentifiers s() {
        PlatformIdentifiers platformIdentifiers = this.f11768i;
        if (platformIdentifiers == null) {
            synchronized (this) {
                try {
                    platformIdentifiers = this.f11768i;
                    if (platformIdentifiers == null) {
                        platformIdentifiers = new PlatformIdentifiers(c(), d());
                        this.f11768i = platformIdentifiers;
                    }
                } finally {
                }
            }
        }
        return platformIdentifiers;
    }

    public final C0630sf t() {
        E();
        return this.f11769j;
    }

    public final C0432kg u() {
        if (this.f11761b == null) {
            synchronized (this) {
                try {
                    if (this.f11761b == null) {
                        this.f11761b = new C0432kg(this.a, I.D().f12246c);
                    }
                } finally {
                }
            }
        }
        return this.f11761b;
    }

    public final C0256dj v() {
        C0256dj c0256dj = this.f11773n;
        if (c0256dj == null) {
            synchronized (this) {
                try {
                    c0256dj = this.f11773n;
                    if (c0256dj == null) {
                        c0256dj = new C0256dj(this.a);
                        this.f11773n = c0256dj;
                    }
                } finally {
                }
            }
        }
        return c0256dj;
    }

    public final C0411jk w() {
        return this.f11763d;
    }

    public final C0710vk x() {
        return this.F;
    }

    public final Ye y() {
        if (this.f11771l == null) {
            synchronized (this) {
                try {
                    if (this.f11771l == null) {
                        this.f11771l = new Ye(B().d(this.a));
                    }
                } finally {
                }
            }
        }
        return this.f11771l;
    }

    public final synchronized L2 z() {
        try {
            if (this.f11775p == null) {
                C0811zl c0811zl = new C0811zl(this.a);
                this.f11775p = c0811zl;
                this.f11780u.a(c0811zl);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11775p;
    }
}
