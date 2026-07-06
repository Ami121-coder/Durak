package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.zf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0805zf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(C6.class.getClassLoader());
        return new Af((ContentValues) readBundle.getParcelable(Application.s("︀")), (ResultReceiver) readBundle.getParcelable(Application.s("︁")));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new Af[i4];
    }
}
