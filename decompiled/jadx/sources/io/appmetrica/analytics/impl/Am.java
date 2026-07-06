package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* loaded from: classes4.dex */
public final class Am {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9941b;

    /* renamed from: c, reason: collision with root package name */
    public final Yl f9942c;

    /* renamed from: d, reason: collision with root package name */
    public final El f9943d;

    /* renamed from: e, reason: collision with root package name */
    public final C0336gm f9944e;

    /* renamed from: f, reason: collision with root package name */
    public final C0719w4 f9945f;

    /* renamed from: g, reason: collision with root package name */
    public final C0259dm f9946g;

    /* renamed from: h, reason: collision with root package name */
    public final N7 f9947h;

    /* renamed from: i, reason: collision with root package name */
    public final SystemTimeProvider f9948i;

    /* renamed from: j, reason: collision with root package name */
    public final A3 f9949j;

    /* renamed from: k, reason: collision with root package name */
    public final D3 f9950k;

    /* renamed from: l, reason: collision with root package name */
    public final Hl f9951l;

    /* renamed from: m, reason: collision with root package name */
    public final C0703vd f9952m;

    /* renamed from: n, reason: collision with root package name */
    public final oo f9953n;

    public Am(Context context, String str, Yl yl, El el) {
        this.a = context;
        this.f9941b = str;
        this.f9942c = yl;
        this.f9943d = el;
        C0336gm A = C0526oa.k().A();
        this.f9944e = A;
        C0284em b2 = A.b();
        this.f9945f = new C0719w4(str);
        this.f9946g = new C0259dm(context);
        this.f9947h = new N7();
        this.f9948i = new SystemTimeProvider();
        this.f9949j = C0526oa.k().f();
        this.f9950k = new D3();
        this.f9951l = new Hl(new Zl(context, str), b2, yl);
        this.f9952m = C0526oa.k().q();
        this.f9953n = new oo();
    }
}
