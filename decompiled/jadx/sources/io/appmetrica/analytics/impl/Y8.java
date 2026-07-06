package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class Y8 extends Ef {
    public final C0584qi a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f10847b;

    /* renamed from: c, reason: collision with root package name */
    public final C0594r4 f10848c;

    public Y8(Y4 y4) {
        C0584qi c0584qi = new C0584qi(y4);
        this.a = c0584qi;
        this.f10848c = new C0594r4(c0584qi);
        this.f10847b = a();
    }

    @Override // io.appmetrica.analytics.impl.Ef
    public final X8 a(int i4) {
        LinkedList linkedList = new LinkedList();
        EnumC0222cb a = EnumC0222cb.a(i4);
        C0594r4 c0594r4 = this.f10848c;
        if (c0594r4 != null) {
            c0594r4.a(a, linkedList);
        }
        AbstractC0551pa abstractC0551pa = (AbstractC0551pa) this.f10847b.get(a);
        if (abstractC0551pa != null) {
            abstractC0551pa.a(linkedList);
        }
        return new W8(linkedList);
    }

    public final AbstractC0551pa a(EnumC0222cb enumC0222cb) {
        return (AbstractC0551pa) this.f10847b.get(enumC0222cb);
    }

    public final HashMap a() {
        HashMap hashMap = new HashMap();
        hashMap.put(EnumC0222cb.f11067z, new C0339h(this.a));
        hashMap.put(EnumC0222cb.B, new Dl(this.a));
        hashMap.put(EnumC0222cb.f11046e, new Fg(this.a));
        C0402jb c0402jb = new C0402jb(this.a);
        hashMap.put(EnumC0222cb.f11062u, c0402jb);
        hashMap.put(EnumC0222cb.f11063v, c0402jb);
        hashMap.put(EnumC0222cb.f11056o, c0402jb);
        hashMap.put(EnumC0222cb.C, c0402jb);
        EnumC0222cb enumC0222cb = EnumC0222cb.D;
        C0584qi c0584qi = this.a;
        hashMap.put(enumC0222cb, new C0786yl(c0584qi, c0584qi.f11889t));
        hashMap.put(EnumC0222cb.E, new Mg(this.a));
        hashMap.put(EnumC0222cb.f11055n, new Qf(this.a));
        hashMap.put(EnumC0222cb.f11064w, new C0646t6(this.a));
        hashMap.put(EnumC0222cb.f11065x, new C0680uf(this.a));
        hashMap.put(EnumC0222cb.f11059r, new Un(this.a));
        hashMap.put(EnumC0222cb.f11060s, new C0705vf(this.a));
        hashMap.put(EnumC0222cb.f11061t, new Tn(this.a));
        hashMap.put(EnumC0222cb.f11066y, c0402jb);
        EnumC0222cb enumC0222cb2 = EnumC0222cb.f11057p;
        C0584qi c0584qi2 = this.a;
        hashMap.put(enumC0222cb2, new C0786yl(c0584qi2, c0584qi2.f11874e));
        EnumC0222cb enumC0222cb3 = EnumC0222cb.f11058q;
        C0584qi c0584qi3 = this.a;
        hashMap.put(enumC0222cb3, new C0786yl(c0584qi3, c0584qi3.f11875f));
        hashMap.put(EnumC0222cb.f11050i, c0402jb);
        EnumC0222cb enumC0222cb4 = EnumC0222cb.f11051j;
        C0584qi c0584qi4 = this.a;
        hashMap.put(enumC0222cb4, new C0786yl(c0584qi4, c0584qi4.f11880k));
        hashMap.put(EnumC0222cb.f11052k, c0402jb);
        hashMap.put(EnumC0222cb.f11053l, c0402jb);
        hashMap.put(EnumC0222cb.I, c0402jb);
        hashMap.put(EnumC0222cb.f11054m, c0402jb);
        hashMap.put(EnumC0222cb.J, c0402jb);
        hashMap.put(EnumC0222cb.f11049h, new F9(this.a));
        return hashMap;
    }

    public final void a(EnumC0222cb enumC0222cb, AbstractC0551pa abstractC0551pa) {
        this.f10847b.put(enumC0222cb, abstractC0551pa);
    }

    public final C0584qi b() {
        return this.a;
    }
}
