package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.tn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0663tn implements TempCacheStorage.Entry {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12013b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12014c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f12015d;

    public C0663tn(long j2, String str, long j4, byte[] bArr) {
        this.a = j2;
        this.f12013b = str;
        this.f12014c = j4;
        this.f12015d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(C0663tn.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("ﴺ"));
        }
        C0663tn c0663tn = (C0663tn) obj;
        if (this.a == c0663tn.a && kotlin.jvm.internal.p.e(this.f12013b, c0663tn.f12013b) && this.f12014c == c0663tn.f12014c) {
            return Arrays.equals(this.f12015d, c0663tn.f12015d);
        }
        return false;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    public final byte[] getData() {
        return this.f12015d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    public final long getId() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    public final String getScope() {
        return this.f12013b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    public final long getTimestamp() {
        return this.f12014c;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12015d) + ((androidx.privacysandbox.ads.adservices.topics.d.a(this.f12014c) + ((this.f12013b.hashCode() + (androidx.privacysandbox.ads.adservices.topics.d.a(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return Application.s("ﴻ") + this.a + Application.s("ﴼ") + this.f12013b + Application.s("ﴽ") + this.f12014c + Application.s("﴾") + this.f12015d.length + Application.s("﴿");
    }
}
