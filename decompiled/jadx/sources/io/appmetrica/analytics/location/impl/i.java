package io.appmetrica.analytics.location.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;

/* loaded from: classes4.dex */
public final class i {
    public final LocationFilter a;

    /* renamed from: b, reason: collision with root package name */
    public final CacheArguments f12258b;

    public /* synthetic */ i() {
        this(new LocationFilter(0L, 0.0f, 3, null), new CacheArguments(0L, 0L, 3, null));
    }

    public i(LocationFilter locationFilter, CacheArguments cacheArguments) {
        this.a = locationFilter;
        this.f12258b = cacheArguments;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("﹔"));
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.p.e(this.a, iVar.a) && kotlin.jvm.internal.p.e(this.f12258b, iVar.f12258b);
    }

    public final int hashCode() {
        return this.f12258b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return Application.s("﹕") + this.a + Application.s("﹖") + this.f12258b + ')';
    }
}
