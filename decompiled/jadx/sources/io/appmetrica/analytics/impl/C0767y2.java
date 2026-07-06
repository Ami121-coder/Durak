package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.y2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0767y2 {
    public final EnumC0742x2 a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f12201b;

    public C0767y2(EnumC0742x2 enumC0742x2, Boolean bool) {
        this.a = enumC0742x2;
        this.f12201b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0767y2.class != obj.getClass()) {
            return false;
        }
        C0767y2 c0767y2 = (C0767y2) obj;
        if (this.a != c0767y2.a) {
            return false;
        }
        Boolean bool = this.f12201b;
        return bool != null ? bool.equals(c0767y2.f12201b) : c0767y2.f12201b == null;
    }

    public final int hashCode() {
        EnumC0742x2 enumC0742x2 = this.a;
        int hashCode = (enumC0742x2 != null ? enumC0742x2.hashCode() : 0) * 31;
        Boolean bool = this.f12201b;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("\ufdde") + this.a + Application.s("\ufddf") + this.f12201b + '}';
    }
}
