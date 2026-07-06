package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.screenshot.impl.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0823j {
    public final boolean a;

    public C0823j(C0838z c0838z) {
        this(c0838z.a());
    }

    public C0823j(boolean z4) {
        this.a = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(C0823j.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            return this.a == ((C0823j) obj).a;
        }
        throw new NullPointerException(Application.s("ﾟ"));
    }

    public final int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.a.a(this.a);
    }

    public final String toString() {
        return Application.s("ﾠ") + this.a + ')';
    }
}
