package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Tk {

    /* renamed from: d, reason: collision with root package name */
    public static final String f10611d = Application.s("零");

    /* renamed from: e, reason: collision with root package name */
    public static final String f10612e = Application.s("羚");

    /* renamed from: f, reason: collision with root package name */
    public static final String f10613f = Application.s("鈴");

    /* renamed from: g, reason: collision with root package name */
    public static final String f10614g = Application.s("聆");

    /* renamed from: h, reason: collision with root package name */
    public static final String f10615h = Application.s("玲");

    /* renamed from: i, reason: collision with root package name */
    public static final String f10616i = Application.s("瑩");
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    protected final Ve f10617b;

    /* renamed from: c, reason: collision with root package name */
    public C0325gb f10618c;

    public Tk(Ve ve, String str) {
        this.f10617b = ve;
        this.a = str;
        C0325gb c0325gb = new C0325gb();
        try {
            String h4 = ve.h(str);
            if (!TextUtils.isEmpty(h4)) {
                c0325gb = new C0325gb(h4);
            }
        } catch (Throwable unused) {
        }
        this.f10618c = c0325gb;
    }

    public final Tk a(long j2) {
        a(Application.s("玲"), Long.valueOf(j2));
        return this;
    }

    public final Tk a(boolean z4) {
        a(Application.s("瑩"), Boolean.valueOf(z4));
        return this;
    }

    public final void a() {
        this.f10618c = new C0325gb();
        b();
    }

    public final void a(String str, Object obj) {
        try {
            this.f10618c.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    public final Tk b(long j2) {
        a(Application.s("羚"), Long.valueOf(j2));
        return this;
    }

    public final void b() {
        this.f10617b.e(this.a, this.f10618c.toString());
        this.f10617b.b();
    }

    public final Tk c(long j2) {
        a(Application.s("聆"), Long.valueOf(j2));
        return this;
    }

    public final Long c() {
        return this.f10618c.a(Application.s("玲"));
    }

    public final Tk d(long j2) {
        a(Application.s("鈴"), Long.valueOf(j2));
        return this;
    }

    public final Long d() {
        return this.f10618c.a(Application.s("羚"));
    }

    public final Tk e(long j2) {
        a(Application.s("零"), Long.valueOf(j2));
        return this;
    }

    public final Long e() {
        return this.f10618c.a(Application.s("聆"));
    }

    public final Long f() {
        return this.f10618c.a(Application.s("鈴"));
    }

    public final Long g() {
        return this.f10618c.a(Application.s("零"));
    }

    public final boolean h() {
        return this.f10618c.length() > 0;
    }

    public final Boolean i() {
        C0325gb c0325gb = this.f10618c;
        String s4 = Application.s("瑩");
        c0325gb.getClass();
        try {
            return Boolean.valueOf(c0325gb.getBoolean(s4));
        } catch (Throwable unused) {
            return null;
        }
    }
}
