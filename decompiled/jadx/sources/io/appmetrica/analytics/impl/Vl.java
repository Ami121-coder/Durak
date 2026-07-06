package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes4.dex */
public final class Vl {
    public final HashSet a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f10723b;

    /* renamed from: c, reason: collision with root package name */
    public final Sl f10724c;

    /* renamed from: d, reason: collision with root package name */
    public List f10725d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f10726e;

    /* renamed from: f, reason: collision with root package name */
    public long f10727f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10728g;

    /* renamed from: h, reason: collision with root package name */
    public long f10729h;

    /* renamed from: i, reason: collision with root package name */
    public final Ue f10730i;

    /* renamed from: j, reason: collision with root package name */
    public final P f10731j;

    /* renamed from: k, reason: collision with root package name */
    public final D3 f10732k;

    /* renamed from: l, reason: collision with root package name */
    public final C0771y6 f10733l;

    /* renamed from: m, reason: collision with root package name */
    public final U9 f10734m;

    /* renamed from: n, reason: collision with root package name */
    public final T9 f10735n;

    /* renamed from: o, reason: collision with root package name */
    public final oo f10736o;

    public Vl(Context context, Ue ue) {
        this(ue, new P(), new D3(), C0215c4.l().a(context), new C0771y6(), new U9(), new T9(), new oo());
    }

    public Vl(Ue ue, P p4, D3 d3, C0703vd c0703vd, C0771y6 c0771y6, U9 u9, T9 t9, oo ooVar) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.f10723b = new HashMap();
        this.f10724c = new Sl();
        String s4 = Application.s("宅");
        hashSet.add(s4);
        String s5 = Application.s("洞");
        hashSet.add(s5);
        String s6 = Application.s("暴");
        hashSet.add(s6);
        this.f10730i = ue;
        this.f10731j = p4;
        this.f10732k = d3;
        this.f10733l = c0771y6;
        this.f10734m = u9;
        this.f10735n = t9;
        this.f10736o = ooVar;
        c(c0703vd.a());
        a(Application.s("輻"), ue.j());
        a(Application.s("行"), ue.i());
        a(Application.s("降"), ue.d());
        a(Application.s("見"), ue.e());
        b(ue.o());
        a(s4, ue.l());
        a(s5, ue.m());
        a(s6, ue.r());
        c0771y6.a(ue.h());
        u9.a(ue.k());
        this.f10725d = ue.g();
        String i4 = ue.i((String) null);
        this.f10726e = i4 != null ? Em.a(i4) : null;
        this.f10728g = ue.a(true);
        this.f10727f = ue.b(0L);
        this.f10729h = ue.n();
        c();
    }

    public static boolean a(IdentifiersResult identifiersResult) {
        return identifiersResult == null || identifiersResult.id == null;
    }

    public final void a(String str, IdentifiersResult identifiersResult) {
        if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.id)) {
            return;
        }
        this.f10723b.put(str, identifiersResult);
    }

    public final boolean a() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f10723b.get(Application.s("廓"));
        if (!a(identifiersResult) && identifiersResult.id.isEmpty()) {
            return ko.a((Map) this.f10726e);
        }
        return true;
    }

    public final synchronized boolean a(Collection collection) {
        Boolean bool;
        String s4;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                IdentifiersResult identifiersResult = (IdentifiersResult) this.f10723b.get(str);
                if (identifiersResult == null) {
                    identifiersResult = (IdentifiersResult) this.f10733l.f12222c.get(str);
                }
                if (identifiersResult == null) {
                    W9 w9 = this.f10734m.f10644b;
                    if (!kotlin.jvm.internal.p.e(str, Application.s("兀")) || (bool = w9.a) == null) {
                        identifiersResult = null;
                    } else {
                        boolean booleanValue = bool.booleanValue();
                        IdentifierStatus identifierStatus = w9.f10764b;
                        String str2 = w9.f10765c;
                        if (booleanValue) {
                            s4 = Application.s("嗀");
                        } else {
                            if (booleanValue) {
                                throw new NoWhenBranchMatchedException();
                            }
                            s4 = Application.s("﨎");
                        }
                        identifiersResult = new IdentifiersResult(s4, identifierStatus, str2);
                    }
                }
                if (Application.s("廓").equals(str)) {
                    if (this.f10728g || a(identifiersResult) || (identifiersResult.id.isEmpty() && !ko.a((Map) this.f10726e))) {
                        return false;
                    }
                } else if (Application.s("兀").equals(str)) {
                    if (identifiersResult == null) {
                        return false;
                    }
                } else if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.id)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r8.f10728g != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean a(java.util.List r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.util.Set r0 = io.appmetrica.analytics.impl.AbstractC0207bm.a     // Catch: java.lang.Throwable -> L27
            java.util.Set r0 = a7.r.f0(r9, r0)     // Catch: java.lang.Throwable -> L27
            boolean r0 = r8.a(r0)     // Catch: java.lang.Throwable -> L27
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L27
        Lf:
            boolean r1 = r9.hasNext()     // Catch: java.lang.Throwable -> L27
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L29
            java.lang.Object r1 = r9.next()     // Catch: java.lang.Throwable -> L27
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L27
            java.util.HashSet r4 = r8.a     // Catch: java.lang.Throwable -> L27
            boolean r1 = r4.contains(r1)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto Lf
            r9 = r3
            goto L2a
        L27:
            r9 = move-exception
            goto L46
        L29:
            r9 = r2
        L2a:
            long r4 = r8.f10729h     // Catch: java.lang.Throwable -> L27
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r1 = io.appmetrica.analytics.impl.AbstractC0207bm.f10992b     // Catch: java.lang.Throwable -> L27
            long r6 = r1.currentTimeSeconds()     // Catch: java.lang.Throwable -> L27
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 <= 0) goto L38
            r1 = r3
            goto L39
        L38:
            r1 = r2
        L39:
            if (r0 == 0) goto L43
            if (r9 != 0) goto L43
            if (r1 != 0) goto L43
            boolean r9 = r8.f10728g     // Catch: java.lang.Throwable -> L27
            if (r9 == 0) goto L44
        L43:
            r2 = r3
        L44:
            monitor-exit(r8)
            return r2
        L46:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L27
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Vl.a(java.util.List):boolean");
    }

    public final void b(IdentifiersResult identifiersResult) {
        if (a(identifiersResult)) {
            return;
        }
        this.f10723b.put(Application.s("廓"), identifiersResult);
    }

    public final synchronized boolean b() {
        return a(Arrays.asList(Application.s("廓"), Application.s("行"), Application.s("輻"), Application.s("降"), Application.s("見"), Application.s("﨏")));
    }

    public final void c() {
        W9 w9;
        Ue d3 = this.f10730i.i((IdentifiersResult) this.f10723b.get(Application.s("﨏"))).e((IdentifiersResult) this.f10723b.get(Application.s("輻"))).d((IdentifiersResult) this.f10723b.get(Application.s("行"))).a((IdentifiersResult) this.f10723b.get(Application.s("降"))).b((IdentifiersResult) this.f10723b.get(Application.s("見"))).e(this.f10727f).h((IdentifiersResult) this.f10723b.get(Application.s("廓"))).j(Em.a((Map) this.f10726e)).f((IdentifiersResult) this.f10723b.get(Application.s("宅"))).g((IdentifiersResult) this.f10723b.get(Application.s("洞"))).j((IdentifiersResult) this.f10723b.get(Application.s("暴"))).b(this.f10728g).c(this.f10733l.f12223d).d(this.f10729h);
        U9 u9 = this.f10734m;
        synchronized (u9) {
            w9 = u9.f10644b;
        }
        d3.a(w9).b();
    }

    public final void c(IdentifiersResult identifiersResult) {
        if (identifiersResult != null) {
            oo ooVar = this.f10736o;
            String str = identifiersResult.id;
            ooVar.getClass();
            if (oo.a(str)) {
                this.f10723b.put(Application.s("﨏"), identifiersResult);
            }
        }
    }
}
