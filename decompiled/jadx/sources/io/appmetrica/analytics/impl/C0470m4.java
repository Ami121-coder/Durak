package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.m4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0470m4 {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11641b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11642c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11643d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11644e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f11645f;

    public C0470m4(C0420k4 c0420k4) {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Boolean bool;
        z4 = c0420k4.a;
        this.a = z4;
        z5 = c0420k4.f11540b;
        this.f11641b = z5;
        z6 = c0420k4.f11541c;
        this.f11642c = z6;
        z7 = c0420k4.f11542d;
        this.f11643d = z7;
        z8 = c0420k4.f11543e;
        this.f11644e = z8;
        bool = c0420k4.f11544f;
        this.f11645f = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0470m4.class != obj.getClass()) {
            return false;
        }
        C0470m4 c0470m4 = (C0470m4) obj;
        if (this.a != c0470m4.a || this.f11641b != c0470m4.f11641b || this.f11642c != c0470m4.f11642c || this.f11643d != c0470m4.f11643d || this.f11644e != c0470m4.f11644e) {
            return false;
        }
        Boolean bool = this.f11645f;
        Boolean bool2 = c0470m4.f11645f;
        return bool != null ? bool.equals(bool2) : bool2 == null;
    }

    public final int hashCode() {
        int i4 = (((((((((this.a ? 1 : 0) * 31) + (this.f11641b ? 1 : 0)) * 31) + (this.f11642c ? 1 : 0)) * 31) + (this.f11643d ? 1 : 0)) * 31) + (this.f11644e ? 1 : 0)) * 31;
        Boolean bool = this.f11645f;
        return i4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("ﱞ") + this.a + Application.s("ﱟ") + this.f11641b + Application.s("ﱠ") + this.f11642c + Application.s("ﱡ") + this.f11643d + Application.s("ﱢ") + this.f11644e + Application.s("ﱣ") + this.f11645f + '}';
    }
}
