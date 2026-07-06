package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.im, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0387im {
    public final Map A;
    public final C9 B;
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final List f11453b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11454c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11455d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11456e;

    /* renamed from: f, reason: collision with root package name */
    public final List f11457f;

    /* renamed from: g, reason: collision with root package name */
    public final List f11458g;

    /* renamed from: h, reason: collision with root package name */
    public final List f11459h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f11460i;

    /* renamed from: j, reason: collision with root package name */
    public final String f11461j;

    /* renamed from: k, reason: collision with root package name */
    public final String f11462k;

    /* renamed from: l, reason: collision with root package name */
    public final String f11463l;

    /* renamed from: m, reason: collision with root package name */
    public final C0470m4 f11464m;

    /* renamed from: n, reason: collision with root package name */
    public final long f11465n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11466o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f11467p;

    /* renamed from: q, reason: collision with root package name */
    public final String f11468q;

    /* renamed from: r, reason: collision with root package name */
    public final Fm f11469r;

    /* renamed from: s, reason: collision with root package name */
    public final C0754xe f11470s;

    /* renamed from: t, reason: collision with root package name */
    public final RetryPolicyConfig f11471t;

    /* renamed from: u, reason: collision with root package name */
    public final long f11472u;

    /* renamed from: v, reason: collision with root package name */
    public final long f11473v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f11474w;

    /* renamed from: x, reason: collision with root package name */
    public final C0265e3 f11475x;

    /* renamed from: y, reason: collision with root package name */
    public final C0493n2 f11476y;

    /* renamed from: z, reason: collision with root package name */
    public final Bm f11477z;

    public C0387im(C0362hm c0362hm) {
        this.a = c0362hm.a;
        List list = c0362hm.f11376b;
        this.f11453b = list == null ? null : CollectionUtils.unmodifiableListCopy(list);
        this.f11454c = c0362hm.f11377c;
        this.f11455d = c0362hm.f11378d;
        this.f11456e = c0362hm.f11379e;
        List list2 = c0362hm.f11380f;
        this.f11457f = list2 == null ? null : CollectionUtils.unmodifiableListCopy(list2);
        List list3 = c0362hm.f11381g;
        this.f11458g = list3 == null ? null : CollectionUtils.unmodifiableListCopy(list3);
        List list4 = c0362hm.f11382h;
        this.f11459h = list4 == null ? null : CollectionUtils.unmodifiableListCopy(list4);
        Map map = c0362hm.f11383i;
        this.f11460i = map != null ? CollectionUtils.unmodifiableMapCopy(map) : null;
        this.f11461j = c0362hm.f11384j;
        this.f11462k = c0362hm.f11385k;
        this.f11464m = c0362hm.f11387m;
        this.f11470s = c0362hm.f11388n;
        this.f11465n = c0362hm.f11389o;
        this.f11466o = c0362hm.f11390p;
        this.f11463l = c0362hm.f11386l;
        this.f11467p = c0362hm.f11391q;
        this.f11468q = C0362hm.a(c0362hm);
        this.f11469r = c0362hm.f11393s;
        this.f11472u = C0362hm.b(c0362hm);
        this.f11473v = C0362hm.c(c0362hm);
        this.f11474w = c0362hm.f11396v;
        RetryPolicyConfig retryPolicyConfig = c0362hm.f11397w;
        if (retryPolicyConfig == null) {
            C0712vm c0712vm = new C0712vm();
            this.f11471t = new RetryPolicyConfig(c0712vm.f12110w, c0712vm.f12111x);
        } else {
            this.f11471t = retryPolicyConfig;
        }
        this.f11475x = c0362hm.f11398x;
        this.f11476y = c0362hm.f11399y;
        this.f11477z = C0362hm.d(c0362hm) == null ? new Bm(J7.f10250b.a) : C0362hm.d(c0362hm);
        this.A = C0362hm.e(c0362hm) == null ? Collections.emptyMap() : C0362hm.e(c0362hm);
        this.B = C0362hm.f(c0362hm);
    }

    public final C0362hm a(C0470m4 c0470m4) {
        C0362hm c0362hm = new C0362hm(c0470m4);
        c0362hm.a = this.a;
        c0362hm.f11380f = this.f11457f;
        c0362hm.f11381g = this.f11458g;
        c0362hm.f11384j = this.f11461j;
        c0362hm.f11376b = this.f11453b;
        c0362hm.f11377c = this.f11454c;
        c0362hm.f11378d = this.f11455d;
        c0362hm.f11379e = this.f11456e;
        c0362hm.f11382h = this.f11459h;
        c0362hm.f11383i = this.f11460i;
        c0362hm.f11385k = this.f11462k;
        c0362hm.f11386l = this.f11463l;
        c0362hm.f11391q = this.f11467p;
        c0362hm.f11389o = this.f11465n;
        c0362hm.f11390p = this.f11466o;
        c0362hm.f11392r = this.f11468q;
        c0362hm.f11388n = this.f11470s;
        c0362hm.f11394t = this.f11472u;
        c0362hm.f11395u = this.f11473v;
        c0362hm.f11393s = this.f11469r;
        c0362hm.f11396v = this.f11474w;
        c0362hm.f11397w = this.f11471t;
        c0362hm.f11398x = this.f11475x;
        c0362hm.f11399y = this.f11476y;
        c0362hm.f11400z = this.f11477z;
        c0362hm.A = this.A;
        c0362hm.B = this.B;
        return c0362hm;
    }

    public final String toString() {
        return Application.s("ﯴ") + this.a + Application.s("ﯵ") + this.f11453b + Application.s("ﯶ") + this.f11454c + Application.s("ﯷ") + this.f11455d + Application.s("ﯸ") + this.f11456e + Application.s("ﯹ") + this.f11457f + Application.s("ﯺ") + this.f11458g + Application.s("ﯻ") + this.f11459h + Application.s("ﯼ") + this.f11460i + Application.s("ﯽ") + this.f11461j + Application.s("ﯾ") + this.f11462k + Application.s("ﯿ") + this.f11463l + Application.s("ﰀ") + this.f11464m + Application.s("ﰁ") + this.f11465n + Application.s("ﰂ") + this.f11466o + Application.s("ﰃ") + this.f11467p + Application.s("ﰄ") + this.f11468q + Application.s("ﰅ") + this.f11469r + Application.s("ﰆ") + this.f11470s + Application.s("ﰇ") + this.f11471t + Application.s("ﰈ") + this.f11472u + Application.s("ﰉ") + this.f11473v + Application.s("ﰊ") + this.f11474w + Application.s("ﰋ") + this.f11475x + Application.s("ﰌ") + this.f11476y + Application.s("ﰍ") + this.f11477z + Application.s("ﰎ") + this.A + Application.s("ﰏ") + this.B + '}';
    }
}
