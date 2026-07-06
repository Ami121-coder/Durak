package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class V8 {

    /* renamed from: h */
    public static final Map f10683h;

    /* renamed from: i */
    public static final V8 f10684i;
    public final InterfaceC0753xd a;

    /* renamed from: b */
    public final so f10685b;

    /* renamed from: c */
    public final InterfaceC0798z8 f10686c;

    /* renamed from: d */
    public final InterfaceC0674u9 f10687d;

    /* renamed from: e */
    public final Wb f10688e;

    /* renamed from: f */
    public final Ud f10689f;

    /* renamed from: g */
    public final O9 f10690g;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(EnumC0272ea.f11188c, 1);
        hashMap.put(EnumC0272ea.f11189d, 0);
        hashMap.put(EnumC0272ea.f11187b, -1);
        f10683h = Collections.unmodifiableMap(hashMap);
        f10684i = new V8(new Qi(), new Ym(), new C0225ce(), new Pi(), new C0426ka(), new C0451la(), new C0401ja());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V8(io.appmetrica.analytics.impl.U8 r9) {
        /*
            r8 = this;
            io.appmetrica.analytics.impl.xd r1 = io.appmetrica.analytics.impl.U8.f(r9)
            io.appmetrica.analytics.impl.so r2 = io.appmetrica.analytics.impl.U8.g(r9)
            io.appmetrica.analytics.impl.z8 r3 = io.appmetrica.analytics.impl.U8.a(r9)
            io.appmetrica.analytics.impl.u9 r4 = io.appmetrica.analytics.impl.U8.b(r9)
            io.appmetrica.analytics.impl.Wb r5 = io.appmetrica.analytics.impl.U8.c(r9)
            io.appmetrica.analytics.impl.Ud r6 = io.appmetrica.analytics.impl.U8.d(r9)
            io.appmetrica.analytics.impl.O9 r7 = io.appmetrica.analytics.impl.U8.e(r9)
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.V8.<init>(io.appmetrica.analytics.impl.U8):void");
    }

    public V8(InterfaceC0753xd interfaceC0753xd, so soVar, InterfaceC0798z8 interfaceC0798z8, InterfaceC0674u9 interfaceC0674u9, Wb wb, Ud ud, O9 o9) {
        this.a = interfaceC0753xd;
        this.f10685b = soVar;
        this.f10686c = interfaceC0798z8;
        this.f10687d = interfaceC0674u9;
        this.f10688e = wb;
        this.f10689f = ud;
        this.f10690g = o9;
    }

    public static U8 a() {
        return new U8(f10684i);
    }

    public final C0297f9 a(O8 o8, C0408jh c0408jh) {
        C0297f9 c0297f9 = new C0297f9();
        C0271e9 a = this.f10689f.a(o8.f10439l, o8.f10440m);
        C0168a9 a3 = this.f10688e.a(o8.f10434g);
        if (a != null) {
            c0297f9.f11275g = a;
        }
        if (a3 != null) {
            c0297f9.f11274f = a3;
        }
        String a5 = this.a.a(o8.a);
        if (a5 != null) {
            c0297f9.f11272d = a5;
        }
        c0297f9.f11273e = this.f10685b.a(o8, c0408jh);
        String str = o8.f10437j;
        if (str != null) {
            c0297f9.f11276h = str;
        }
        Integer a6 = this.f10687d.a(o8);
        if (a6 != null) {
            c0297f9.f11271c = a6.intValue();
        }
        Long l4 = o8.f10430c;
        if (l4 != null) {
            c0297f9.a = l4.longValue();
        }
        Long l5 = o8.f10431d;
        if (l5 != null) {
            c0297f9.f11282n = l5.longValue();
        }
        Long l6 = o8.f10432e;
        if (l6 != null) {
            c0297f9.f11283o = l6.longValue();
        }
        Long l7 = o8.f10433f;
        if (l7 != null) {
            c0297f9.f11270b = l7.longValue();
        }
        Integer num = o8.f10438k;
        if (num != null) {
            c0297f9.f11277i = num.intValue();
        }
        c0297f9.f11278j = this.f10686c.a(o8.f10442o);
        C0398j7 c0398j7 = o8.f10434g;
        c0297f9.f11279k = c0398j7 != null ? new C0372i6().a(c0398j7.a) : -1;
        String str2 = o8.f10441n;
        if (str2 != null) {
            c0297f9.f11280l = str2.getBytes();
        }
        EnumC0272ea enumC0272ea = o8.f10443p;
        Integer num2 = enumC0272ea != null ? (Integer) f10683h.get(enumC0272ea) : null;
        if (num2 != null) {
            c0297f9.f11281m = num2.intValue();
        }
        EnumC0500n9 enumC0500n9 = o8.f10444q;
        if (enumC0500n9 != null) {
            int ordinal = enumC0500n9.ordinal();
            if (ordinal == 0) {
                c0297f9.f11284p = 0;
            } else if (ordinal == 1) {
                c0297f9.f11284p = 1;
            } else if (ordinal == 2) {
                c0297f9.f11284p = 2;
            }
        }
        Boolean bool = o8.f10445r;
        if (bool != null) {
            c0297f9.f11285q = bool.booleanValue();
        }
        if (o8.f10446s != null) {
            c0297f9.f11286r = r6.intValue();
        }
        c0297f9.f11287s = ((C0401ja) this.f10690g).a(o8.f10447t);
        return c0297f9;
    }
}
