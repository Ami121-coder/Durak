package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.am, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0181am extends O5 {

    /* renamed from: d, reason: collision with root package name */
    public List f10941d;

    /* renamed from: e, reason: collision with root package name */
    public List f10942e;

    /* renamed from: f, reason: collision with root package name */
    public String f10943f;

    /* renamed from: g, reason: collision with root package name */
    public String f10944g;

    /* renamed from: h, reason: collision with root package name */
    public Map f10945h;

    /* renamed from: i, reason: collision with root package name */
    public C0618s3 f10946i;

    /* renamed from: j, reason: collision with root package name */
    public List f10947j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10948k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10949l;

    /* renamed from: m, reason: collision with root package name */
    public String f10950m;

    /* renamed from: n, reason: collision with root package name */
    public long f10951n;

    /* renamed from: o, reason: collision with root package name */
    public final C0432kg f10952o;

    /* renamed from: p, reason: collision with root package name */
    public final I7 f10953p;

    public C0181am() {
        this(C0526oa.k().u(), new I7());
    }

    public C0181am(C0432kg c0432kg, I7 i7) {
        this.f10946i = new C0618s3(null, T7.f10593c);
        this.f10951n = 0L;
        this.f10952o = c0432kg;
        this.f10953p = i7;
    }

    public final long a(long j2) {
        if (this.f10951n == 0) {
            this.f10951n = j2;
        }
        return this.f10951n;
    }

    public final void a(String str) {
        this.f10950m = str;
    }

    public final void a(List<String> list) {
        this.f10947j = list;
    }

    public final void a(boolean z4) {
        this.f10948k = z4;
    }

    public final C0618s3 c() {
        return this.f10946i;
    }

    public final Map<String, String> d() {
        return this.f10945h;
    }

    public final String e() {
        return this.f10950m;
    }

    public final String f() {
        return this.f10943f;
    }

    public final long g() {
        return this.f10951n;
    }

    public final String h() {
        return this.f10944g;
    }

    public final List<String> i() {
        return this.f10947j;
    }

    public final C0432kg j() {
        return this.f10952o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r4 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> k() {
        /*
            r9 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.List r1 = r9.f10941d
            boolean r1 = io.appmetrica.analytics.impl.ko.a(r1)
            if (r1 != 0) goto L12
            java.util.List r1 = r9.f10941d
            r0.addAll(r1)
        L12:
            java.util.List r1 = r9.f10942e
            boolean r1 = io.appmetrica.analytics.impl.ko.a(r1)
            if (r1 != 0) goto L1f
            java.util.List r1 = r9.f10942e
            r0.addAll(r1)
        L1f:
            io.appmetrica.analytics.impl.I7 r1 = r9.f10953p
            io.appmetrica.analytics.impl.Sm r1 = r1.a
            java.lang.Object r1 = r1.a()
            java.lang.String[] r1 = (java.lang.String[]) r1
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L55
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r1.length
            r6 = r2
        L34:
            if (r6 >= r5) goto L4a
            r7 = r1[r6]
            if (r7 == 0) goto L41
            boolean r8 = kotlin.text.g.f0(r7)
            if (r8 != 0) goto L41
            goto L42
        L41:
            r7 = r3
        L42:
            if (r7 == 0) goto L47
            r4.add(r7)
        L47:
            int r6 = r6 + 1
            goto L34
        L4a:
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L51
            goto L52
        L51:
            r4 = r3
        L52:
            if (r4 == 0) goto L55
            goto L73
        L55:
            java.lang.String[] r1 = io.appmetrica.analytics.BuildConfig.DEFAULT_HOSTS
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r1.length
        L5d:
            if (r2 >= r5) goto L73
            r6 = r1[r2]
            if (r6 == 0) goto L6a
            boolean r7 = kotlin.text.g.f0(r6)
            if (r7 != 0) goto L6a
            goto L6b
        L6a:
            r6 = r3
        L6b:
            if (r6 == 0) goto L70
            r4.add(r6)
        L70:
            int r2 = r2 + 1
            goto L5d
        L73:
            r0.addAll(r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0181am.k():java.util.List");
    }

    public final List<String> l() {
        return this.f10942e;
    }

    public final List<String> m() {
        return this.f10941d;
    }

    public final boolean n() {
        return this.f10948k;
    }

    public final boolean o() {
        return this.f10949l;
    }

    @Override // io.appmetrica.analytics.impl.O5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return Application.s("\ufadb") + this.f10941d + Application.s("\ufadc") + this.f10942e + Application.s("\ufadd") + this.f10943f + Application.s("\ufade") + this.f10944g + Application.s("\ufadf") + this.f10945h + Application.s("\ufae0") + this.f10947j + Application.s("\ufae1") + this.f10948k + Application.s("\ufae2") + this.f10949l + Application.s("\ufae3") + this.f10950m + Application.s("\ufae4") + this.f10951n + Application.s("\ufae5") + super.toString();
    }
}
