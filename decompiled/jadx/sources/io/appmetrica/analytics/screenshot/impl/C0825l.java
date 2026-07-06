package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.screenshot.impl.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0825l {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final C0826m f12478b;

    public C0825l(boolean z4, C0826m c0826m) {
        this.a = z4;
        this.f12478b = c0826m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(C0825l.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("ﾪ"));
        }
        C0825l c0825l = (C0825l) obj;
        return this.a == c0825l.a && kotlin.jvm.internal.p.e(this.f12478b, c0825l.f12478b);
    }

    public final int hashCode() {
        int a = androidx.privacysandbox.ads.adservices.topics.a.a(this.a) * 31;
        C0826m c0826m = this.f12478b;
        return a + (c0826m != null ? c0826m.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("ﾫ") + this.a + Application.s("ﾬ") + this.f12478b + ')';
    }
}
