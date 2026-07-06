package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.s3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0618s3 implements U7 {
    public final Map a;

    /* renamed from: b, reason: collision with root package name */
    public final T7 f11943b;

    public C0618s3(Map<String, String> map, T7 t7) {
        this.a = map;
        this.f11943b = t7;
    }

    public static C0618s3 a(C0618s3 c0618s3, Map map, T7 t7, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            map = c0618s3.a;
        }
        if ((i4 & 2) != 0) {
            t7 = c0618s3.f11943b;
        }
        c0618s3.getClass();
        return new C0618s3(map, t7);
    }

    @Override // io.appmetrica.analytics.impl.U7
    public final T7 a() {
        return this.f11943b;
    }

    public final C0618s3 a(Map<String, String> map, T7 t7) {
        return new C0618s3(map, t7);
    }

    public final Map<String, String> b() {
        return this.a;
    }

    public final T7 c() {
        return this.f11943b;
    }

    public final Map<String, String> d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0618s3)) {
            return false;
        }
        C0618s3 c0618s3 = (C0618s3) obj;
        return kotlin.jvm.internal.p.e(this.a, c0618s3.a) && this.f11943b == c0618s3.f11943b;
    }

    public final int hashCode() {
        Map map = this.a;
        return this.f11943b.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public final String toString() {
        return Application.s("ﴆ") + this.a + Application.s("ﴇ") + this.f11943b + ')';
    }
}
