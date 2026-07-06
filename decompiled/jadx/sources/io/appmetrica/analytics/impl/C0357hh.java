package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.hh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0357hh extends N5 {

    /* renamed from: b, reason: collision with root package name */
    public final Y4 f11370b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0331gh f11371c;

    /* renamed from: d, reason: collision with root package name */
    public final D3 f11372d;

    public C0357hh(Y4 y4, InterfaceC0331gh interfaceC0331gh) {
        this(y4, interfaceC0331gh, new D3());
    }

    public C0357hh(Y4 y4, InterfaceC0331gh interfaceC0331gh, D3 d3) {
        super(y4.getContext(), y4.b().c());
        this.f11370b = y4;
        this.f11371c = interfaceC0331gh;
        this.f11372d = d3;
    }

    public final C0408jh a() {
        return new C0408jh(this.f11370b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.N5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C0408jh load(M5 m5) {
        C0408jh c0408jh = (C0408jh) super.load(m5);
        c0408jh.f11511m = ((C0279eh) m5.componentArguments).a;
        c0408jh.f11516r = this.f11370b.f10829t.a();
        c0408jh.f11521w = this.f11370b.f10826q.a();
        C0279eh c0279eh = (C0279eh) m5.componentArguments;
        c0408jh.f11502d = c0279eh.f11198b;
        c0408jh.f11503e = c0279eh.f11199c;
        c0408jh.f11504f = c0279eh.f11200d;
        c0408jh.f11507i = c0279eh.f11201e;
        c0408jh.f11505g = c0279eh.f11202f;
        c0408jh.f11506h = c0279eh.f11203g;
        Boolean valueOf = Boolean.valueOf(c0279eh.f11204h);
        InterfaceC0331gh interfaceC0331gh = this.f11371c;
        c0408jh.f11508j = valueOf;
        c0408jh.f11509k = interfaceC0331gh;
        C0279eh c0279eh2 = (C0279eh) m5.componentArguments;
        c0408jh.f11520v = c0279eh2.f11206j;
        C0284em c0284em = m5.a;
        C0470m4 c0470m4 = c0284em.f11223n;
        c0408jh.f11512n = c0470m4.a;
        C0754xe c0754xe = c0284em.f11228s;
        if (c0754xe != null) {
            c0408jh.f11517s = c0754xe.a;
            c0408jh.f11518t = c0754xe.f12168b;
        }
        c0408jh.f11513o = c0470m4.f11641b;
        c0408jh.f11515q = c0284em.f11214e;
        c0408jh.f11514p = c0284em.f11220k;
        D3 d3 = this.f11372d;
        Map<String, String> map = c0279eh2.f11205i;
        A3 f4 = C0526oa.I.f();
        d3.getClass();
        c0408jh.f11519u = D3.a(map, c0284em, f4);
        c0408jh.f11522x = this.f11370b.f10831v.f11855e.keySet();
        return c0408jh;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    public final BaseRequestConfig createBlankConfig() {
        return new C0408jh(this.f11370b);
    }
}
