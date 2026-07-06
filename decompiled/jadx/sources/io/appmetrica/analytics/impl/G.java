package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class G {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10139b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10140c;

    public G(int i4, int i5, int i6) {
        this.a = i4;
        this.f10139b = i5;
        this.f10140c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(G.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("\uf75f"));
        }
        G g4 = (G) obj;
        return this.a == g4.a && this.f10139b == g4.f10139b && this.f10140c == g4.f10140c;
    }

    public final int hashCode() {
        return L7.a(this.f10140c) + ((L7.a(this.f10139b) + (L7.a(this.a) * 31)) * 31);
    }

    public final String toString() {
        return Application.s("\uf760") + H.a(this.a) + Application.s("\uf761") + H.a(this.f10139b) + Application.s("\uf762") + H.a(this.f10140c) + ')';
    }
}
