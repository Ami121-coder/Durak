package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class Of {
    public static final Map a;

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f10452b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f10453c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f10454d;

    static {
        HashMap hashMap = new HashMap();
        Uk uk = Uk.f10675b;
        hashMap.put(uk, 0);
        Uk uk2 = Uk.f10676c;
        hashMap.put(uk2, 1);
        a = Collections.unmodifiableMap(hashMap);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, uk);
        sparseArray.put(1, uk2);
        f10452b = sparseArray;
        HashMap hashMap2 = new HashMap();
        EnumC0222cb enumC0222cb = EnumC0222cb.f11045d;
        hashMap2.put(enumC0222cb, 1);
        EnumC0222cb enumC0222cb2 = EnumC0222cb.f11046e;
        hashMap2.put(enumC0222cb2, 4);
        EnumC0222cb enumC0222cb3 = EnumC0222cb.f11056o;
        hashMap2.put(enumC0222cb3, 5);
        EnumC0222cb enumC0222cb4 = EnumC0222cb.f11048g;
        hashMap2.put(enumC0222cb4, 7);
        EnumC0222cb enumC0222cb5 = EnumC0222cb.f11061t;
        hashMap2.put(enumC0222cb5, 26);
        EnumC0222cb enumC0222cb6 = EnumC0222cb.f11060s;
        hashMap2.put(enumC0222cb6, 26);
        EnumC0222cb enumC0222cb7 = EnumC0222cb.f11059r;
        hashMap2.put(enumC0222cb7, 26);
        EnumC0222cb enumC0222cb8 = EnumC0222cb.f11066y;
        hashMap2.put(enumC0222cb8, 25);
        EnumC0222cb enumC0222cb9 = EnumC0222cb.f11065x;
        hashMap2.put(enumC0222cb9, 26);
        EnumC0222cb enumC0222cb10 = EnumC0222cb.f11064w;
        hashMap2.put(enumC0222cb10, 26);
        EnumC0222cb enumC0222cb11 = EnumC0222cb.f11062u;
        hashMap2.put(enumC0222cb11, 27);
        EnumC0222cb enumC0222cb12 = EnumC0222cb.f11063v;
        hashMap2.put(enumC0222cb12, 27);
        EnumC0222cb enumC0222cb13 = EnumC0222cb.A;
        hashMap2.put(enumC0222cb13, 13);
        EnumC0222cb enumC0222cb14 = EnumC0222cb.B;
        hashMap2.put(enumC0222cb14, 2);
        EnumC0222cb enumC0222cb15 = EnumC0222cb.E;
        hashMap2.put(enumC0222cb15, 16);
        EnumC0222cb enumC0222cb16 = EnumC0222cb.F;
        hashMap2.put(enumC0222cb16, 17);
        EnumC0222cb enumC0222cb17 = EnumC0222cb.G;
        hashMap2.put(enumC0222cb17, 18);
        EnumC0222cb enumC0222cb18 = EnumC0222cb.H;
        hashMap2.put(enumC0222cb18, 19);
        EnumC0222cb enumC0222cb19 = EnumC0222cb.f11050i;
        hashMap2.put(enumC0222cb19, 20);
        EnumC0222cb enumC0222cb20 = EnumC0222cb.f11052k;
        hashMap2.put(enumC0222cb20, 21);
        EnumC0222cb enumC0222cb21 = EnumC0222cb.f11053l;
        hashMap2.put(enumC0222cb21, 40);
        EnumC0222cb enumC0222cb22 = EnumC0222cb.f11054m;
        hashMap2.put(enumC0222cb22, 35);
        hashMap2.put(EnumC0222cb.I, 29);
        EnumC0222cb enumC0222cb23 = EnumC0222cb.J;
        hashMap2.put(enumC0222cb23, 38);
        EnumC0222cb enumC0222cb24 = EnumC0222cb.f11049h;
        hashMap2.put(enumC0222cb24, 42);
        f10453c = Collections.unmodifiableMap(hashMap2);
        HashMap hashMap3 = new HashMap();
        C0748x8 c0748x8 = new C0748x8();
        D8 d8 = new D8(new I8());
        C0773y8 c0773y8 = new C0773y8();
        C0240d3 c0240d3 = new C0240d3(new I8());
        On on = new On(new I8());
        Kf kf = new Kf();
        U8 a3 = V8.a();
        a3.f10638b = kf;
        a3.f10639c = kf;
        V8 v8 = new V8(a3);
        U8 a5 = V8.a();
        a5.f10638b = d8;
        V8 v82 = new V8(a5);
        U8 a6 = V8.a();
        a6.f10638b = c0240d3;
        V8 v83 = new V8(a6);
        U8 a7 = V8.a();
        a7.f10638b = on;
        V8 v84 = new V8(a7);
        U8 a8 = V8.a();
        a8.a = c0748x8;
        V8 v85 = new V8(a8);
        U8 a9 = V8.a();
        a9.f10638b = new to(new D8());
        V8 v86 = new V8(a9);
        hashMap3.put(enumC0222cb2, v82);
        U8 a10 = V8.a();
        a10.f10638b = new Mf();
        hashMap3.put(enumC0222cb3, new V8(a10));
        U8 a11 = V8.a();
        a11.a = c0748x8;
        a11.f10638b = c0773y8;
        a11.f10641e = new X7();
        a11.f10642f = new Y7();
        hashMap3.put(enumC0222cb4, new V8(a11));
        hashMap3.put(enumC0222cb9, v8);
        hashMap3.put(enumC0222cb10, v8);
        hashMap3.put(enumC0222cb11, v83);
        hashMap3.put(enumC0222cb12, v83);
        hashMap3.put(enumC0222cb5, v83);
        hashMap3.put(enumC0222cb6, v83);
        hashMap3.put(enumC0222cb7, v83);
        hashMap3.put(enumC0222cb8, v83);
        U8 a12 = V8.a();
        a12.a = new C0748x8();
        a12.f10638b = c0240d3;
        hashMap3.put(enumC0222cb14, new V8(a12));
        EnumC0222cb enumC0222cb25 = EnumC0222cb.C;
        U8 a13 = V8.a();
        a13.f10640d = new Nf();
        hashMap3.put(enumC0222cb25, new V8(a13));
        hashMap3.put(enumC0222cb15, v82);
        hashMap3.put(enumC0222cb17, v85);
        hashMap3.put(enumC0222cb18, v85);
        hashMap3.put(enumC0222cb19, v83);
        hashMap3.put(enumC0222cb20, v83);
        hashMap3.put(enumC0222cb21, v83);
        hashMap3.put(enumC0222cb22, v84);
        hashMap3.put(enumC0222cb, v86);
        hashMap3.put(enumC0222cb16, v86);
        hashMap3.put(enumC0222cb13, v82);
        hashMap3.put(enumC0222cb23, v82);
        hashMap3.put(enumC0222cb24, v83);
        f10454d = Collections.unmodifiableMap(hashMap3);
    }

    public static C0400j9 a(Long l4, Long l5, Boolean bool) {
        C0400j9 c0400j9 = new C0400j9();
        if (l4 != null) {
            c0400j9.a = l4.longValue();
            c0400j9.f11496b = ((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(l4.longValue() * 1000) / AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
        }
        if (l5 != null) {
            c0400j9.f11497c = l5.longValue();
        }
        if (bool != null) {
            c0400j9.f11498d = bool.booleanValue();
        }
        return c0400j9;
    }

    public static void a(C0349h9 c0349h9) {
        C0297f9[] c0297f9Arr = c0349h9.f11366c;
        if (c0297f9Arr != null) {
            for (C0297f9 c0297f9 : c0297f9Arr) {
            }
        }
    }
}
