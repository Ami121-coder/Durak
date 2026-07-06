package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.play.core.common.Application;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Ya implements Parcelable {
    public static final Parcelable.Creator<Ya> CREATOR = new Xa();
    public final ResultReceiver a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10849b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f10850c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10851d;

    public Ya(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(C6.class.getClassLoader());
        if (readBundle == null) {
            this.f10850c = new HashMap();
            return;
        }
        this.a = (ResultReceiver) readBundle.getParcelable(Application.s("惘"));
        this.f10849b = readBundle.getStringArrayList(Application.s("慎"));
        this.f10850c = Em.a(readBundle.getString(Application.s("愈")));
        this.f10851d = readBundle.getBoolean(Application.s("憎"));
    }

    public Ya(C6 c6, List list, Map map, boolean z4) {
        this.f10849b = list;
        this.a = c6;
        this.f10850c = map == null ? new HashMap() : new HashMap(map);
        this.f10851d = z4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(Application.s("惘"), this.a);
        if (this.f10849b != null) {
            bundle.putStringArrayList(Application.s("慎"), new ArrayList<>(this.f10849b));
        }
        HashMap hashMap = this.f10850c;
        if (hashMap != null) {
            bundle.putString(Application.s("愈"), Em.a((Map) hashMap));
        }
        bundle.putBoolean(Application.s("憎"), this.f10851d);
        parcel.writeBundle(bundle);
    }
}
