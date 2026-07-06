package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;

/* loaded from: classes4.dex */
public final class P5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        EnumC0500n9 enumC0500n9;
        Bundle readBundle = parcel.readBundle(C6.class.getClassLoader());
        String s4 = Application.s("\uf8f9");
        if (readBundle.containsKey(s4)) {
            int i4 = readBundle.getInt(s4);
            EnumC0500n9[] values = EnumC0500n9.values();
            int length = values.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    enumC0500n9 = EnumC0500n9.f11713b;
                    break;
                }
                enumC0500n9 = values[i5];
                if (enumC0500n9.a == i4) {
                    break;
                }
                i5++;
            }
        } else {
            enumC0500n9 = null;
        }
        Q5 q5 = new Q5("", "", 0);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = readBundle.getInt(Application.s("\uf8fa"), -1);
        q5.f10492e = readBundle.getInt(Application.s("\uf8fb"));
        q5.f10489b = StringUtils.ifIsNullToDef(readBundle.getString(Application.s("\uf8fc")), "");
        q5.f10490c = readBundle.getString(Application.s("\uf8fd"));
        q5.a = readBundle.getString(Application.s("\uf8fe"));
        q5.f10493f = Q5.a(readBundle);
        q5.f10494g = readBundle.getInt(Application.s("\uf8ff"));
        q5.f10495h = readBundle.getString(Application.s("豈"));
        q5.f10496i = readBundle.getLong(Application.s("更"));
        q5.f10497j = readBundle.getLong(Application.s("車"));
        q5.f10498k = EnumC0272ea.a(Integer.valueOf(readBundle.getInt(Application.s("賈"))));
        q5.f10499l = enumC0500n9;
        q5.f10500m = readBundle.getBundle(Application.s("滑"));
        String s5 = Application.s("串");
        q5.f10501n = readBundle.containsKey(s5) ? Boolean.valueOf(readBundle.getBoolean(s5)) : null;
        String s6 = Application.s("句");
        q5.f10502o = readBundle.containsKey(s6) ? Integer.valueOf(readBundle.getInt(s6)) : null;
        q5.f10503p = CollectionUtils.bundleToMap(readBundle.getBundle(Application.s("龜")));
        return q5;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new Q5[i4];
    }
}
