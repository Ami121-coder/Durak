package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;

/* loaded from: classes4.dex */
public final class Jg implements RemoteConfigMetaInfo {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10258b;

    public Jg(long j2, long j4) {
        this.a = j2;
        this.f10258b = j4;
    }

    public static Jg a(Jg jg, long j2, long j4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j2 = jg.a;
        }
        if ((i4 & 2) != 0) {
            j4 = jg.f10258b;
        }
        jg.getClass();
        return new Jg(j2, j4);
    }

    public final long a() {
        return this.a;
    }

    public final Jg a(long j2, long j4) {
        return new Jg(j2, j4);
    }

    public final long b() {
        return this.f10258b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg)) {
            return false;
        }
        Jg jg = (Jg) obj;
        return this.a == jg.a && this.f10258b == jg.f10258b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getFirstSendTime() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getLastUpdateTime() {
        return this.f10258b;
    }

    public final int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.d.a(this.f10258b) + (androidx.privacysandbox.ads.adservices.topics.d.a(this.a) * 31);
    }

    public final String toString() {
        return Application.s("\uf820") + this.a + Application.s("\uf821") + this.f10258b + ')';
    }
}
