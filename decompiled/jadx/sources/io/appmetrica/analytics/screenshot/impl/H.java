package io.appmetrica.analytics.screenshot.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class H implements Parcelable {
    public static final G CREATOR = new G();
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12438b;

    public H(l0 l0Var) {
        this(l0Var.b(), l0Var.a());
    }

    public H(boolean z4, long j2) {
        this.a = z4;
        this.f12438b = j2;
    }

    public final long a() {
        return this.f12438b;
    }

    public final boolean b() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return Application.s("ｹ") + this.a + Application.s("ｺ") + this.f12438b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f12438b);
    }
}
