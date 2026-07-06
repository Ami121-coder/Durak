package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.executors.SynchronizedBlockingExecutor;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.FinalConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.zm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0812zm {
    public final Am a;

    /* renamed from: b, reason: collision with root package name */
    public volatile NetworkTask f12244b;

    public C0812zm(Am am) {
        this.a = am;
    }

    public final R4 a() {
        return this.a.f9945f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r5 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0284em a(io.appmetrica.analytics.impl.C0233cm r9, io.appmetrica.analytics.impl.C0181am r10, long r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0812zm.a(io.appmetrica.analytics.impl.cm, io.appmetrica.analytics.impl.am, long):io.appmetrica.analytics.impl.em");
    }

    public final void a(Il il) {
        synchronized (this) {
            this.f12244b = null;
        }
        Am am = this.a;
        am.f9943d.a(am.f9945f.a, il, e());
    }

    public final synchronized void a(Yl yl) {
        try {
            this.a.f9951l.a(yl);
            C0181am d3 = d();
            if (d3.f10948k) {
                List list = d3.f10947j;
                if (list != null && !list.isEmpty()) {
                    if (!ko.a(list, d3.f10942e)) {
                        C0284em e4 = e();
                        C0387im c0387im = e4.f11212c;
                        C0362hm a = c0387im.a(c0387im.f11464m);
                        String str = e4.a;
                        String str2 = e4.f11211b;
                        a.f11381g = list;
                        C0284em c0284em = new C0284em(str, str2, new C0387im(a));
                        b(c0284em);
                        a(c0284em);
                    }
                }
                if (d3.f10942e != null && (!r5.isEmpty())) {
                    C0284em e5 = e();
                    C0387im c0387im2 = e5.f11212c;
                    C0362hm a3 = c0387im2.a(c0387im2.f11464m);
                    String str3 = e5.a;
                    String str4 = e5.f11211b;
                    a3.f11381g = null;
                    C0284em c0284em2 = new C0284em(str3, str4, new C0387im(a3));
                    b(c0284em2);
                    a(c0284em2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x003f, B:12:0x0046), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.C0233cm r4, io.appmetrica.analytics.impl.C0181am r5, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r6) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = io.appmetrica.analytics.impl.ko.a(r6)     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L3c
            java.lang.String r0 = "︌"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r6 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.getFromMapIgnoreCase(r6, r0)     // Catch: java.lang.Throwable -> L3a
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L3a
            boolean r0 = io.appmetrica.analytics.impl.ko.a(r6)     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L3c
            r0 = 0
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L3c
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "︍"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)     // Catch: java.lang.Throwable -> L3c
            java.util.Locale r2 = java.util.Locale.US     // Catch: java.lang.Throwable -> L3c
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3c
            java.util.Date r6 = r0.parse(r6)     // Catch: java.lang.Throwable -> L3c
            long r0 = r6.getTime()     // Catch: java.lang.Throwable -> L3c
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L3c
            goto L3d
        L3a:
            r4 = move-exception
            goto L5e
        L3c:
            r6 = 0
        L3d:
            if (r6 == 0) goto L44
            long r0 = r6.longValue()     // Catch: java.lang.Throwable -> L3a
            goto L46
        L44:
            r0 = 0
        L46:
            java.lang.Long r6 = r4.f11085l     // Catch: java.lang.Throwable -> L3a
            io.appmetrica.analytics.impl.Wj r2 = io.appmetrica.analytics.impl.Vj.a     // Catch: java.lang.Throwable -> L3a
            r2.a(r0, r6)     // Catch: java.lang.Throwable -> L3a
            io.appmetrica.analytics.impl.em r4 = r3.a(r4, r5, r0)     // Catch: java.lang.Throwable -> L3a
            r3.h()     // Catch: java.lang.Throwable -> L3a
            r3.b(r4)     // Catch: java.lang.Throwable -> L3a
            z6.q r5 = z6.q.a     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r3)
            r3.a(r4)
            return
        L5e:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0812zm.a(io.appmetrica.analytics.impl.cm, io.appmetrica.analytics.impl.am, java.util.Map):void");
    }

    public final void a(C0284em c0284em) {
        ArrayList arrayList;
        Am am = this.a;
        El el = am.f9943d;
        String str = am.f9941b;
        synchronized (el.a.f10164b) {
            try {
                Gl gl = el.a;
                gl.f10165c = c0284em;
                Collection collection = (Collection) gl.a.a.get(str);
                arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Pl) it.next()).a(c0284em);
        }
    }

    public final synchronized boolean a(List<String> list, Map<String, String> map) {
        return !AbstractC0207bm.a(e(), list, map, new C0787ym(this));
    }

    public final Context b() {
        return this.a.a;
    }

    public final synchronized void b(C0284em c0284em) {
        this.a.f9951l.a(c0284em);
        C0259dm c0259dm = this.a.f9946g;
        c0259dm.f11148b.a(c0284em.a);
        c0259dm.f11148b.b(c0284em.f11211b);
        c0259dm.a.save(c0284em.f11212c);
        this.a.f9944e.a(c0284em);
    }

    public final synchronized NetworkTask c() {
        NetworkTask networkTask;
        try {
            if (g()) {
                networkTask = this.f12244b;
                if (networkTask != null) {
                    if (networkTask.isRemoved()) {
                    }
                }
                C0181am d3 = d();
                Vd vd = Vd.a;
                Wl wl = new Wl(new C0328ge(), C0526oa.I.p());
                FinalConfigProvider finalConfigProvider = new FinalConfigProvider(d3);
                networkTask = new NetworkTask(new SynchronizedBlockingExecutor(), new C0571q5(this.a.a), new AllHostsExponentialBackoffPolicy(Vd.a.a(Td.f10603b)), new C0762xm(this, new Ql(), new FullUrlFormer(wl, finalConfigProvider), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), finalConfigProvider), a7.r.j(), Vd.f10696c);
                this.f12244b = networkTask;
            } else {
                networkTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return networkTask;
    }

    public final C0181am d() {
        return (C0181am) this.a.f9951l.a();
    }

    public final C0284em e() {
        C0284em c0284em;
        Hl hl = this.a.f9951l;
        synchronized (hl) {
            c0284em = hl.f11825c.a;
        }
        return c0284em;
    }

    public final void f() {
        C0284em c0284em;
        Hl hl = this.a.f9951l;
        synchronized (hl) {
            c0284em = hl.f11825c.a;
        }
        C0387im c0387im = c0284em.f11212c;
        C0362hm a = c0387im.a(c0387im.f11464m);
        String str = c0284em.a;
        String str2 = c0284em.f11211b;
        oo ooVar = this.a.f9953n;
        String str3 = c0284em.f11213d;
        ooVar.getClass();
        if (!oo.a(str3)) {
            a.a = this.a.f9952m.a().id;
        }
        String str4 = c0284em.a;
        if (str4 == null || str4.length() == 0) {
            str = this.a.f9947h.a();
            str2 = "";
        }
        List<String> list = this.a.f9942c.f10878e;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        a.f11381g = list;
        C0284em c0284em2 = new C0284em(str, str2, new C0387im(a));
        b(c0284em2);
        a(c0284em2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r1 == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:4:0x0002, B:10:0x0011, B:12:0x001b, B:17:0x0035, B:19:0x003d, B:21:0x0045, B:24:0x004e), top: B:3:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean g() {
        /*
            r7 = this;
            r0 = 1
            monitor-enter(r7)
            io.appmetrica.analytics.impl.oa r1 = io.appmetrica.analytics.impl.C0526oa.I     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.F6 r1 = r1.h()     // Catch: java.lang.Throwable -> L30
            boolean r1 = r1.isRestrictedForSdk()     // Catch: java.lang.Throwable -> L30
            r2 = 0
            if (r1 == 0) goto L11
            monitor-exit(r7)
            return r2
        L11:
            io.appmetrica.analytics.impl.em r1 = r7.e()     // Catch: java.lang.Throwable -> L30
            java.util.Set r3 = io.appmetrica.analytics.impl.AbstractC0207bm.a     // Catch: java.lang.Throwable -> L30
            boolean r3 = r1.f11232w     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L32
            long r3 = r1.f11224o     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.Bm r5 = r1.f11235z     // Catch: java.lang.Throwable -> L30
            int r5 = r5.a     // Catch: java.lang.Throwable -> L30
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L30
            long r3 = r3 + r5
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r5 = io.appmetrica.analytics.impl.AbstractC0207bm.f10992b     // Catch: java.lang.Throwable -> L30
            long r5 = r5.currentTimeSeconds()     // Catch: java.lang.Throwable -> L30
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L32
        L2e:
            r3 = r2
            goto L33
        L30:
            r0 = move-exception
            goto L6d
        L32:
            r3 = r0
        L33:
            if (r3 != 0) goto L6a
            java.lang.String r3 = r1.f11213d     // Catch: java.lang.Throwable -> L30
            boolean r3 = io.appmetrica.analytics.impl.AbstractC0207bm.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L4e
            java.lang.String r3 = r1.a     // Catch: java.lang.Throwable -> L30
            boolean r3 = io.appmetrica.analytics.impl.AbstractC0207bm.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L4e
            java.lang.String r3 = r1.f11211b     // Catch: java.lang.Throwable -> L30
            boolean r3 = io.appmetrica.analytics.impl.AbstractC0207bm.a(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L4e
            r2 = r0
        L4e:
            r3 = r2 ^ 1
            io.appmetrica.analytics.impl.Am r4 = r7.a     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.D3 r4 = r4.f9950k     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.am r5 = r7.d()     // Catch: java.lang.Throwable -> L30
            java.util.Map r5 = r5.f10945h     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.Am r6 = r7.a     // Catch: java.lang.Throwable -> L30
            io.appmetrica.analytics.impl.A3 r6 = r6.f9949j     // Catch: java.lang.Throwable -> L30
            r4.getClass()     // Catch: java.lang.Throwable -> L30
            boolean r1 = io.appmetrica.analytics.impl.D3.a(r5, r1, r6)     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L6a
            if (r1 != 0) goto L6a
            goto L6b
        L6a:
            r0 = r3
        L6b:
            monitor-exit(r7)
            return r0
        L6d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L30
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0812zm.g():boolean");
    }

    public final synchronized void h() {
        this.f12244b = null;
    }
}
