package io.appmetrica.analytics.screenshot.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class F implements Parcelable {
    public static final E CREATOR = new E();
    public final C0838z a;

    /* renamed from: b, reason: collision with root package name */
    public final H f12436b;

    /* renamed from: c, reason: collision with root package name */
    public final B f12437c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public F(io.appmetrica.analytics.screenshot.impl.k0 r5) {
        /*
            r4 = this;
            io.appmetrica.analytics.screenshot.impl.h0 r0 = r5.a()
            r1 = 0
            if (r0 == 0) goto Ld
            io.appmetrica.analytics.screenshot.impl.z r2 = new io.appmetrica.analytics.screenshot.impl.z
            r2.<init>(r0)
            goto Le
        Ld:
            r2 = r1
        Le:
            io.appmetrica.analytics.screenshot.impl.l0 r0 = r5.c()
            if (r0 == 0) goto L1a
            io.appmetrica.analytics.screenshot.impl.H r3 = new io.appmetrica.analytics.screenshot.impl.H
            r3.<init>(r0)
            goto L1b
        L1a:
            r3 = r1
        L1b:
            io.appmetrica.analytics.screenshot.impl.i0 r5 = r5.b()
            if (r5 == 0) goto L26
            io.appmetrica.analytics.screenshot.impl.B r1 = new io.appmetrica.analytics.screenshot.impl.B
            r1.<init>(r5)
        L26:
            r4.<init>(r2, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.screenshot.impl.F.<init>(io.appmetrica.analytics.screenshot.impl.k0):void");
    }

    public F(C0838z c0838z, H h4, B b2) {
        this.a = c0838z;
        this.f12436b = h4;
        this.f12437c = b2;
    }

    public final C0838z a() {
        return this.a;
    }

    public final B b() {
        return this.f12437c;
    }

    public final H c() {
        return this.f12436b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return Application.s("ｶ") + this.a + Application.s("ｷ") + this.f12436b + Application.s("ｸ") + this.f12437c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.a, i4);
        parcel.writeParcelable(this.f12436b, i4);
        parcel.writeParcelable(this.f12437c, i4);
    }
}
