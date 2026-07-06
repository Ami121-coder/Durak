package io.appmetrica.analytics.impl;

import android.content.ContentValues;

/* loaded from: classes4.dex */
public final class O8 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public String f10429b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f10430c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f10431d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f10432e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f10433f;

    /* renamed from: g, reason: collision with root package name */
    public final C0398j7 f10434g;

    /* renamed from: h, reason: collision with root package name */
    public final EnumC0222cb f10435h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f10436i;

    /* renamed from: j, reason: collision with root package name */
    public final String f10437j;

    /* renamed from: k, reason: collision with root package name */
    public final Integer f10438k;

    /* renamed from: l, reason: collision with root package name */
    public final Integer f10439l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10440m;

    /* renamed from: n, reason: collision with root package name */
    public final String f10441n;

    /* renamed from: o, reason: collision with root package name */
    public final J8 f10442o;

    /* renamed from: p, reason: collision with root package name */
    public final EnumC0272ea f10443p;

    /* renamed from: q, reason: collision with root package name */
    public final EnumC0500n9 f10444q;

    /* renamed from: r, reason: collision with root package name */
    public final Boolean f10445r;

    /* renamed from: s, reason: collision with root package name */
    public final Integer f10446s;

    /* renamed from: t, reason: collision with root package name */
    public final byte[] f10447t;

    public O8(ContentValues contentValues) {
        C0244d7 c0244d7 = null;
        C0295f7 model = new C0321g7(c0244d7, 1, c0244d7).toModel(contentValues);
        this.a = model.a().j();
        this.f10429b = model.a().p();
        this.f10430c = model.c();
        this.f10431d = model.b();
        this.f10432e = model.a().k();
        this.f10433f = model.d();
        this.f10434g = model.a().i();
        this.f10435h = model.e();
        this.f10436i = model.a().d();
        this.f10437j = model.a().f();
        this.f10438k = model.a().o();
        this.f10439l = model.a().c();
        this.f10440m = model.a().b();
        this.f10441n = model.a().m();
        J8 e4 = model.a().e();
        this.f10442o = e4 == null ? J8.a(null) : e4;
        EnumC0272ea h4 = model.a().h();
        this.f10443p = h4 == null ? EnumC0272ea.a(null) : h4;
        this.f10444q = model.a().n();
        this.f10445r = model.a().a();
        this.f10446s = model.a().l();
        this.f10447t = model.a().g();
    }
}
