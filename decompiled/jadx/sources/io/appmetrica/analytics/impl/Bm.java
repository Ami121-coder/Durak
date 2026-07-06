package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Bm {
    public final int a;

    public Bm(int i4) {
        this.a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bm) && this.a == ((Bm) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return Application.s("\uf6f6") + this.a + ')';
    }
}
