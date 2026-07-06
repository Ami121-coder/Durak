package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.t3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0643t3 implements R7 {
    public final C0618s3 a;

    /* renamed from: b, reason: collision with root package name */
    public final List f11963b;

    public C0643t3(C0618s3 c0618s3, List<C0618s3> list) {
        this.a = c0618s3;
        this.f11963b = list;
    }

    public static C0643t3 a(C0643t3 c0643t3, C0618s3 c0618s3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            c0618s3 = c0643t3.a;
        }
        if ((i4 & 2) != 0) {
            list = c0643t3.f11963b;
        }
        c0643t3.getClass();
        return new C0643t3(c0618s3, list);
    }

    public final C0643t3 a(C0618s3 c0618s3, List<C0618s3> list) {
        return new C0643t3(c0618s3, list);
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final List<C0618s3> a() {
        return this.f11963b;
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final Object b() {
        return this.a;
    }

    public final C0618s3 c() {
        return this.a;
    }

    public final List<C0618s3> d() {
        return this.f11963b;
    }

    public final C0618s3 e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0643t3)) {
            return false;
        }
        C0643t3 c0643t3 = (C0643t3) obj;
        return kotlin.jvm.internal.p.e(this.a, c0643t3.a) && kotlin.jvm.internal.p.e(this.f11963b, c0643t3.f11963b);
    }

    public final int hashCode() {
        return this.f11963b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return Application.s("ﴏ") + this.a + Application.s("ﴐ") + this.f11963b + ')';
    }
}
