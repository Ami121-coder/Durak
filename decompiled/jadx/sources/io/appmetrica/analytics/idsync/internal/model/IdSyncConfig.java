package io.appmetrica.analytics.idsync.internal.model;

import androidx.privacysandbox.ads.adservices.topics.a;
import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.android.play.core.common.Application;
import java.util.List;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class IdSyncConfig {
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private final long f9911b;

    /* renamed from: c, reason: collision with root package name */
    private final List f9912c;

    public IdSyncConfig(boolean z4, long j2, List<RequestConfig> list) {
        this.a = z4;
        this.f9911b = j2;
        this.f9912c = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p.e(IdSyncConfig.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("\uf6a4"));
        }
        IdSyncConfig idSyncConfig = (IdSyncConfig) obj;
        return this.a == idSyncConfig.a && this.f9911b == idSyncConfig.f9911b && p.e(this.f9912c, idSyncConfig.f9912c);
    }

    public final boolean getEnabled() {
        return this.a;
    }

    public final long getLaunchDelay() {
        return this.f9911b;
    }

    public final List<RequestConfig> getRequests() {
        return this.f9912c;
    }

    public int hashCode() {
        return this.f9912c.hashCode() + ((d.a(this.f9911b) + (a.a(this.a) * 31)) * 31);
    }

    public String toString() {
        return Application.s("\uf6a5") + this.a + Application.s("\uf6a6") + this.f9911b + Application.s("\uf6a7") + this.f9912c + ')';
    }
}
