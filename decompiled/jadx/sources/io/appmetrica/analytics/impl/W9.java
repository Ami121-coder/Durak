package io.appmetrica.analytics.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* loaded from: classes4.dex */
public final class W9 implements Parcelable {
    public static final V9 CREATOR = new V9();
    public final Boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final IdentifierStatus f10764b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10765c;

    public W9() {
        this(null, IdentifierStatus.UNKNOWN, null);
    }

    public W9(Boolean bool, IdentifierStatus identifierStatus, String str) {
        this.a = bool;
        this.f10764b = identifierStatus;
        this.f10765c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W9)) {
            return false;
        }
        W9 w9 = (W9) obj;
        return kotlin.jvm.internal.p.e(this.a, w9.a) && this.f10764b == w9.f10764b && kotlin.jvm.internal.p.e(this.f10765c, w9.f10765c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int hashCode = (this.f10764b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31)) * 31;
        String str = this.f10765c;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("猪") + this.a + Application.s("益") + this.f10764b + Application.s("礼") + this.f10765c + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeValue(this.a);
        parcel.writeString(this.f10764b.getValue());
        parcel.writeString(this.f10765c);
    }
}
