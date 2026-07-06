package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.y4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0769y4 implements Fa, Pl, Ha {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final R4 f12208b;

    /* renamed from: c, reason: collision with root package name */
    public final C0812zm f12209c;

    /* renamed from: d, reason: collision with root package name */
    public final C0782yh f12210d;

    /* renamed from: e, reason: collision with root package name */
    public final F4 f12211e;

    /* renamed from: f, reason: collision with root package name */
    public final C0439kn f12212f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f12213g;

    /* renamed from: h, reason: collision with root package name */
    public final S4 f12214h;

    /* renamed from: i, reason: collision with root package name */
    public final C0432kg f12215i;

    /* renamed from: j, reason: collision with root package name */
    public final U3 f12216j;

    /* renamed from: k, reason: collision with root package name */
    public final C0557pg f12217k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f12218l;

    public C0769y4(Context context, Gl gl, R4 r4, C0570q4 c0570q4, C0432kg c0432kg) {
        this(context, gl, r4, c0570q4, new C0782yh(c0570q4.f11856b), c0432kg, new S4(), new A4(), new C0557pg());
    }

    public C0769y4(Context context, Gl gl, R4 r4, C0570q4 c0570q4, C0782yh c0782yh, C0432kg c0432kg, S4 s4, A4 a42, C0557pg c0557pg) {
        this.f12213g = new ArrayList();
        this.f12218l = new Object();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f12208b = r4;
        this.f12210d = c0782yh;
        this.f12214h = s4;
        this.f12211e = A4.a(this);
        b(c0570q4);
        C0812zm a = gl.a(applicationContext, r4, c0570q4.a);
        this.f12209c = a;
        this.f12216j = V3.a(a, C0526oa.k().c());
        this.f12212f = a42.a(this, a);
        this.f12215i = c0432kg;
        this.f12217k = c0557pg;
        gl.a(r4, this);
    }

    public static void b(C0570q4 c0570q4) {
        C0526oa.I.c().b(!Boolean.FALSE.equals(c0570q4.f11856b.f11822n));
    }

    public final U3 a() {
        return this.f12216j;
    }

    public final void a(ResultReceiver resultReceiver) {
        this.f12217k.a(new C0744x4(resultReceiver));
    }

    @Override // io.appmetrica.analytics.impl.Pl
    public final void a(Il il, C0284em c0284em) {
        synchronized (this.f12218l) {
            try {
                Iterator it = this.f12213g.iterator();
                while (it.hasNext()) {
                    Ya ya = (Ya) it.next();
                    C6.a(ya.a, il, this.f12216j.a(ya.f10850c));
                }
                this.f12213g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Q5 q5, C0694v4 c0694v4) {
        F4 f4 = this.f12211e;
        f4.getClass();
        f4.a(q5, new E4(c0694v4));
    }

    public final void a(Ya ya) {
        ResultReceiver resultReceiver;
        HashMap hashMap;
        List<String> list;
        HashMap hashMap2 = new HashMap();
        if (ya != null) {
            list = ya.f10849b;
            resultReceiver = ya.a;
            hashMap = ya.f10850c;
        } else {
            resultReceiver = null;
            hashMap = hashMap2;
            list = null;
        }
        boolean a = this.f12209c.a(list, hashMap);
        if (!a) {
            C6.a(resultReceiver, this.f12216j.a(hashMap));
        }
        if (!this.f12209c.g()) {
            if (a) {
                C6.a(resultReceiver, this.f12216j.a(hashMap));
                return;
            }
            return;
        }
        synchronized (this.f12218l) {
            if (a && ya != null) {
                try {
                    this.f12213g.add(ya);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f12212f.c();
    }

    @Override // io.appmetrica.analytics.impl.Pl
    public final void a(C0284em c0284em) {
        synchronized (this.f12218l) {
            try {
                Iterator it = this.f12214h.a.iterator();
                while (it.hasNext()) {
                    C0694v4 c0694v4 = (C0694v4) it.next();
                    C6.a(c0694v4.f12051c, this.f12216j.a(Em.a(c0284em.f11221l)));
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = this.f12213g.iterator();
                while (it2.hasNext()) {
                    Ya ya = (Ya) it2.next();
                    if (AbstractC0207bm.a(c0284em, ya.f10849b, ya.f10850c, new Wa())) {
                        C6.a(ya.a, this.f12216j.a(ya.f10850c));
                    } else {
                        arrayList.add(ya);
                    }
                }
                this.f12213g = new ArrayList(arrayList);
                if (!arrayList.isEmpty()) {
                    this.f12212f.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final void a(C0545p4 c0545p4) {
        C0782yh c0782yh = this.f12210d;
        c0782yh.a = c0782yh.a.mergeFrom(c0545p4);
    }

    @Override // io.appmetrica.analytics.impl.Ha
    public final void a(C0570q4 c0570q4) {
        this.f12209c.a(c0570q4.a);
        a(c0570q4.f11856b);
    }

    public final synchronized void a(C0694v4 c0694v4) {
        this.f12214h.a.add(c0694v4);
        C6.a(c0694v4.f12051c, this.f12216j.a(Em.a(this.f12209c.e().f11221l)));
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final R4 b() {
        return this.f12208b;
    }

    public final synchronized void b(C0694v4 c0694v4) {
        this.f12214h.a.remove(c0694v4);
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.COMMUTATION;
    }

    public final C0545p4 d() {
        return this.f12210d.a;
    }

    public final C0432kg e() {
        return this.f12215i;
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final Context getContext() {
        return this.a;
    }
}
