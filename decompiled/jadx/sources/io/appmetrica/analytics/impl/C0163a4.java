package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.a4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0163a4 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f10901b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10902c;

    public C0163a4(String str, Integer num, String str2) {
        this.a = str;
        this.f10901b = num;
        this.f10902c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0163a4.class != obj.getClass()) {
            return false;
        }
        C0163a4 c0163a4 = (C0163a4) obj;
        if (!this.a.equals(c0163a4.a)) {
            return false;
        }
        Integer num = this.f10901b;
        if (num == null ? c0163a4.f10901b != null : !num.equals(c0163a4.f10901b)) {
            return false;
        }
        String str = this.f10902c;
        String str2 = c0163a4.f10902c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Integer num = this.f10901b;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f10902c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }
}
