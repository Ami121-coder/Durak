package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Set;

/* loaded from: classes4.dex */
public final class Ye extends AbstractC0778yd implements Ao {

    /* renamed from: d, reason: collision with root package name */
    public static final Xe f10854d = new Xe(Application.s("戴"), null);

    /* renamed from: e, reason: collision with root package name */
    public static final Xe f10855e = new Xe(Application.s("揄"), null);

    /* renamed from: f, reason: collision with root package name */
    public static final Xe f10856f = new Xe(Application.s("搜"), null);

    /* renamed from: g, reason: collision with root package name */
    public static final Xe f10857g = new Xe(Application.s("摒"), null);

    /* renamed from: h, reason: collision with root package name */
    public static final Xe f10858h = new Xe(Application.s("敖"), null);

    /* renamed from: i, reason: collision with root package name */
    public static final Xe f10859i = new Xe(Application.s("晴"), null);

    /* renamed from: j, reason: collision with root package name */
    public static final Xe f10860j = new Xe(Application.s("朗"), null);

    /* renamed from: k, reason: collision with root package name */
    public static final Xe f10861k = new Xe(Application.s("望"), null);

    /* renamed from: l, reason: collision with root package name */
    public static final Xe f10862l = new Xe(Application.s("杖"), null);

    /* renamed from: m, reason: collision with root package name */
    public static final Xe f10863m = new Xe(Application.s("歹"), null);

    /* renamed from: n, reason: collision with root package name */
    public static final Xe f10864n = new Xe(Application.s("殺"), null);

    /* renamed from: o, reason: collision with root package name */
    public static final Xe f10865o = new Xe(Application.s("流"), null);

    /* renamed from: p, reason: collision with root package name */
    public static final Xe f10866p = new Xe(Application.s("滛"), null);

    /* renamed from: q, reason: collision with root package name */
    public static final Xe f10867q = new Xe(Application.s("滋"), null);

    /* renamed from: r, reason: collision with root package name */
    public static final Xe f10868r = new Xe(Application.s("漢"), null);

    /* renamed from: s, reason: collision with root package name */
    public static final Xe f10869s = new Xe(Application.s("瀞"), null);

    public Ye(Ia ia) {
        super(ia);
    }

    public final int a(Td td, int i4) {
        int ordinal = td.ordinal();
        Xe xe = ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? null : f10861k : f10860j : f10859i;
        if (xe == null) {
            return i4;
        }
        return this.a.getInt(xe.f10788b, i4);
    }

    public final long a(int i4) {
        return this.a.getLong(f10855e.f10788b, i4);
    }

    public final long a(long j2) {
        return this.a.getLong(f10858h.f10788b, j2);
    }

    public final long a(Td td, long j2) {
        int ordinal = td.ordinal();
        Xe xe = ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? null : f10864n : f10863m : f10862l;
        if (xe == null) {
            return j2;
        }
        return this.a.getLong(xe.f10788b, j2);
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final String a() {
        return this.a.getString(f10867q.f10788b, null);
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final void a(String str) {
        b(f10867q.f10788b, str).b();
    }

    public final boolean a(boolean z4) {
        return this.a.getBoolean(f10869s.f10788b, z4);
    }

    public final Ye b(long j2) {
        return (Ye) b(f10858h.f10788b, j2);
    }

    public final Ye b(Td td, int i4) {
        int ordinal = td.ordinal();
        Xe xe = ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? null : f10861k : f10860j : f10859i;
        return xe != null ? (Ye) b(xe.f10788b, i4) : this;
    }

    public final Ye b(Td td, long j2) {
        int ordinal = td.ordinal();
        Xe xe = ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? null : f10864n : f10863m : f10862l;
        return xe != null ? (Ye) b(xe.f10788b, j2) : this;
    }

    public final boolean b(boolean z4) {
        return this.a.getBoolean(f10856f.f10788b, z4);
    }

    public final Ye c(long j2) {
        return (Ye) b(f10868r.f10788b, j2);
    }

    public final Ye c(boolean z4) {
        return (Ye) b(f10857g.f10788b, z4);
    }

    @Override // io.appmetrica.analytics.impl.We
    public final Set<String> c() {
        return this.a.a();
    }

    public final Ye d(long j2) {
        return (Ye) b(f10855e.f10788b, j2);
    }

    public final Ye d(boolean z4) {
        return (Ye) b(f10856f.f10788b, z4);
    }

    public final Boolean d() {
        Xe xe = f10857g;
        if (!this.a.a(xe.f10788b)) {
            return null;
        }
        return Boolean.valueOf(this.a.getBoolean(xe.f10788b, true));
    }

    public final void e(boolean z4) {
        b(f10869s.f10788b, z4).b();
    }

    public final boolean e() {
        return this.a.getBoolean(f10854d.f10788b, false);
    }

    public final long f() {
        return this.a.getLong(f10868r.f10788b, 0L);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0778yd
    public final String f(String str) {
        return new Xe(str, null).f10788b;
    }

    public final void f(boolean z4) {
        b(f10854d.f10788b, z4).b();
    }

    public final Ye g() {
        return (Ye) b(f10866p.f10788b, true);
    }

    public final Ye h() {
        return (Ye) b(f10865o.f10788b, true);
    }

    public final boolean i() {
        return this.a.getBoolean(f10865o.f10788b, false);
    }

    public final boolean j() {
        return this.a.getBoolean(f10866p.f10788b, false);
    }
}
