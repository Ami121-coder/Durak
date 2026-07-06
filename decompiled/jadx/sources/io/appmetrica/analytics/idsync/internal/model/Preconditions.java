package io.appmetrica.analytics.idsync.internal.model;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class Preconditions {
    private final NetworkType a;

    public Preconditions(NetworkType networkType) {
        this.a = networkType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p.e(Preconditions.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            return this.a == ((Preconditions) obj).a;
        }
        throw new NullPointerException(Application.s("\uf6aa"));
    }

    public final NetworkType getNetworkType() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return Application.s("\uf6ab") + this.a + ')';
    }
}
