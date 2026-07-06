package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Pn {
    public final Fn a;

    /* renamed from: b, reason: collision with root package name */
    public final V f10475b;

    /* renamed from: c, reason: collision with root package name */
    public final List f10476c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10477d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10478e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f10479f;

    /* renamed from: g, reason: collision with root package name */
    public final String f10480g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f10481h;

    public Pn(Fn fn, V v4, ArrayList arrayList, String str, String str2, Map map, String str3, Boolean bool) {
        this.a = fn;
        this.f10475b = v4;
        this.f10476c = arrayList;
        this.f10477d = str;
        this.f10478e = str2;
        this.f10479f = map;
        this.f10480g = str3;
        this.f10481h = bool;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Fn fn = this.a;
        if (fn != null) {
            for (Cl cl : fn.f10135c) {
                StringBuilder sb2 = new StringBuilder(Application.s("拉"));
                sb2.append(cl.a);
                sb2.append(Application.s("臘"));
                sb2.append(cl.f10062e);
                sb2.append(Application.s("蠟"));
                sb2.append(cl.f10059b);
                String s4 = Application.s("廊");
                sb2.append(s4);
                sb2.append(cl.f10060c);
                sb2.append(s4);
                sb2.append(cl.f10061d);
                sb2.append(Application.s("朗"));
                sb.append(sb2.toString());
            }
        }
        return Application.s("浪") + this.a + Application.s("狼") + sb.toString() + '}';
    }
}
