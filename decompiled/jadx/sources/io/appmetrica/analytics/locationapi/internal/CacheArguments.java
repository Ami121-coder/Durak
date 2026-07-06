package io.appmetrica.analytics.locationapi.internal;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.android.play.core.common.Application;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class CacheArguments {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final long f12293b;

    public CacheArguments() {
        this(0L, 0L, 3, null);
    }

    public CacheArguments(long j2, long j4) {
        this.a = j2;
        this.f12293b = j4;
    }

    public /* synthetic */ CacheArguments(long j2, long j4, int i4, i iVar) {
        this((i4 & 1) != 0 ? TimeUnit.SECONDS.toMillis(10L) : j2, (i4 & 2) != 0 ? TimeUnit.MINUTES.toMillis(2L) : j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p.e(CacheArguments.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("﹪"));
        }
        CacheArguments cacheArguments = (CacheArguments) obj;
        return this.a == cacheArguments.a && this.f12293b == cacheArguments.f12293b;
    }

    public final long getOutdatedTimeInterval() {
        return this.f12293b;
    }

    public final long getRefreshPeriod() {
        return this.a;
    }

    public int hashCode() {
        return d.a(this.f12293b) + (d.a(this.a) * 31);
    }

    public String toString() {
        return Application.s("﹫") + this.a + Application.s("\ufe6c") + this.f12293b + ')';
    }
}
