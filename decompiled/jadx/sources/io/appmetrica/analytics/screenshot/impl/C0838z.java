package io.appmetrica.analytics.screenshot.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.screenshot.impl.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0838z implements Parcelable {
    public static final C0837y CREATOR = new C0837y();
    public final boolean a;

    public C0838z(h0 h0Var) {
        this(h0Var.a());
    }

    public C0838z(boolean z4) {
        this.a = z4;
    }

    public final boolean a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return Application.s("ﾾ") + this.a + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
    }
}
