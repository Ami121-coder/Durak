package io.appmetrica.analytics.screenshot.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class D implements Parcelable {
    public static final C CREATOR = new C();
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final F f12435b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public D(io.appmetrica.analytics.screenshot.impl.j0 r3) {
        /*
            r2 = this;
            boolean r0 = r3.b()
            io.appmetrica.analytics.screenshot.impl.k0 r3 = r3.a()
            if (r3 == 0) goto L10
            io.appmetrica.analytics.screenshot.impl.F r1 = new io.appmetrica.analytics.screenshot.impl.F
            r1.<init>(r3)
            goto L11
        L10:
            r1 = 0
        L11:
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.screenshot.impl.D.<init>(io.appmetrica.analytics.screenshot.impl.j0):void");
    }

    public D(boolean z4, F f4) {
        this.a = z4;
        this.f12435b = f4;
    }

    public final F a() {
        return this.f12435b;
    }

    public final boolean b() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return Application.s("ｴ") + this.a + Application.s("ｵ") + this.f12435b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f12435b, i4);
    }
}
