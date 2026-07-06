package io.appmetrica.analytics.locationapi.internal;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class LocationFilter {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final float f12294b;

    public LocationFilter() {
        this(0L, 0.0f, 3, null);
    }

    public LocationFilter(long j2, float f4) {
        this.a = j2;
        this.f12294b = f4;
    }

    public /* synthetic */ LocationFilter(long j2, float f4, int i4, i iVar) {
        this((i4 & 1) != 0 ? 5000L : j2, (i4 & 2) != 0 ? 10.0f : f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p.e(LocationFilter.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("\ufe6d"));
        }
        LocationFilter locationFilter = (LocationFilter) obj;
        return this.a == locationFilter.a && this.f12294b == locationFilter.f12294b;
    }

    public final float getUpdateDistanceInterval() {
        return this.f12294b;
    }

    public final long getUpdateTimeInterval() {
        return this.a;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f12294b) + (d.a(this.a) * 31);
    }

    public String toString() {
        return Application.s("\ufe6e") + this.a + Application.s("\ufe6f") + this.f12294b + ')';
    }
}
