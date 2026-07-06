package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.mg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0482mg {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11673b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11674c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC0457lg f11675d;

    public C0482mg(String str, long j2, long j4, EnumC0457lg enumC0457lg) {
        this.a = str;
        this.f11673b = j2;
        this.f11674c = j4;
        this.f11675d = enumC0457lg;
    }

    public C0482mg(byte[] bArr) {
        C0507ng a = C0507ng.a(bArr);
        this.a = a.a;
        this.f11673b = a.f11729c;
        this.f11674c = a.f11728b;
        this.f11675d = a(a.f11730d);
    }

    public static EnumC0457lg a(int i4) {
        return i4 != 1 ? i4 != 2 ? EnumC0457lg.f11623b : EnumC0457lg.f11625d : EnumC0457lg.f11624c;
    }

    public final byte[] a() {
        C0507ng c0507ng = new C0507ng();
        c0507ng.a = this.a;
        c0507ng.f11729c = this.f11673b;
        c0507ng.f11728b = this.f11674c;
        int ordinal = this.f11675d.ordinal();
        int i4 = 1;
        if (ordinal != 1) {
            i4 = 2;
            if (ordinal != 2) {
                i4 = 0;
            }
        }
        c0507ng.f11730d = i4;
        return MessageNano.toByteArray(c0507ng);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0482mg.class != obj.getClass()) {
            return false;
        }
        C0482mg c0482mg = (C0482mg) obj;
        return this.f11673b == c0482mg.f11673b && this.f11674c == c0482mg.f11674c && this.a.equals(c0482mg.a) && this.f11675d == c0482mg.f11675d;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        long j2 = this.f11673b;
        int i4 = (hashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j4 = this.f11674c;
        return this.f11675d.hashCode() + ((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31);
    }

    public final String toString() {
        return Application.s("ﲃ") + this.a + Application.s("ﲄ") + this.f11673b + Application.s("ﲅ") + this.f11674c + Application.s("ﲆ") + this.f11675d + '}';
    }
}
