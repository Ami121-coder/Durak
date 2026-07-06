package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.i0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0366i0 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11405b;

    public C0366i0(String str, long j2) {
        this.a = str;
        this.f11405b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0366i0.class != obj.getClass()) {
            return false;
        }
        C0366i0 c0366i0 = (C0366i0) obj;
        if (this.f11405b != c0366i0.f11405b) {
            return false;
        }
        String str = this.a;
        String str2 = c0366i0.a;
        if (str != null) {
            if (str.equals(str2)) {
                return true;
            }
        } else if (str2 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.hashCode() : 0;
        long j2 = this.f11405b;
        return (hashCode * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }
}
