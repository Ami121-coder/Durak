package io.appmetrica.analytics.screenshot.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;
import java.util.List;

/* loaded from: classes4.dex */
public final class B implements Parcelable {
    public static final A CREATOR = new A();
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12433b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12434c;

    public B(i0 i0Var) {
        this(i0Var.b(), i0Var.c(), i0Var.a());
    }

    public B(boolean z4, List list, long j2) {
        this.a = z4;
        this.f12433b = list;
        this.f12434c = j2;
    }

    public final long a() {
        return this.f12434c;
    }

    public final boolean b() {
        return this.a;
    }

    public final List c() {
        return this.f12433b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return Application.s("ｱ") + this.a + Application.s("ｲ") + this.f12433b + Application.s("ｳ") + this.f12434c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.f12433b);
        parcel.writeLong(this.f12434c);
    }
}
