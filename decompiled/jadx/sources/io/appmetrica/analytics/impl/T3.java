package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* loaded from: classes4.dex */
public final class T3 {
    public final IdentifiersResult a;

    /* renamed from: b, reason: collision with root package name */
    public final IdentifiersResult f10575b;

    /* renamed from: c, reason: collision with root package name */
    public final IdentifiersResult f10576c;

    /* renamed from: d, reason: collision with root package name */
    public final IdentifiersResult f10577d;

    /* renamed from: e, reason: collision with root package name */
    public final IdentifiersResult f10578e;

    /* renamed from: f, reason: collision with root package name */
    public final IdentifiersResult f10579f;

    /* renamed from: g, reason: collision with root package name */
    public final IdentifiersResult f10580g;

    /* renamed from: h, reason: collision with root package name */
    public final IdentifiersResult f10581h;

    /* renamed from: i, reason: collision with root package name */
    public final IdentifiersResult f10582i;

    /* renamed from: j, reason: collision with root package name */
    public final IdentifiersResult f10583j;

    /* renamed from: k, reason: collision with root package name */
    public final IdentifiersResult f10584k;

    /* renamed from: l, reason: collision with root package name */
    public final long f10585l;

    /* renamed from: m, reason: collision with root package name */
    public final long f10586m;

    /* renamed from: n, reason: collision with root package name */
    public final W9 f10587n;

    /* renamed from: o, reason: collision with root package name */
    public final Bundle f10588o;

    public T3(IdentifiersResult identifiersResult, IdentifiersResult identifiersResult2, IdentifiersResult identifiersResult3, IdentifiersResult identifiersResult4, IdentifiersResult identifiersResult5, IdentifiersResult identifiersResult6, IdentifiersResult identifiersResult7, IdentifiersResult identifiersResult8, IdentifiersResult identifiersResult9, IdentifiersResult identifiersResult10, IdentifiersResult identifiersResult11, long j2, long j4, W9 w9, Bundle bundle) {
        this.a = identifiersResult;
        this.f10575b = identifiersResult2;
        this.f10576c = identifiersResult3;
        this.f10577d = identifiersResult4;
        this.f10578e = identifiersResult5;
        this.f10579f = identifiersResult6;
        this.f10580g = identifiersResult7;
        this.f10581h = identifiersResult8;
        this.f10582i = identifiersResult9;
        this.f10583j = identifiersResult10;
        this.f10584k = identifiersResult11;
        this.f10585l = j2;
        this.f10586m = j4;
        this.f10587n = w9;
        this.f10588o = bundle;
    }

    public static W9 a(Bundle bundle) {
        Parcelable parcelable;
        Bundle bundle2 = bundle.getBundle(Application.s("廬"));
        ClassLoader classLoader = W9.class.getClassLoader();
        if (bundle2 == null) {
            parcelable = null;
        } else {
            bundle2.setClassLoader(classLoader);
            parcelable = bundle2.getParcelable(Application.s("旅"));
        }
        W9 w9 = (W9) parcelable;
        return w9 == null ? new W9(null, IdentifierStatus.UNKNOWN, Application.s("濾")) : w9;
    }

    public static W9 a(Boolean bool) {
        boolean z4 = bool != null;
        return new W9(bool, z4 ? IdentifierStatus.OK : IdentifierStatus.UNKNOWN, z4 ? null : Application.s("礪"));
    }

    public static IdentifiersResult a(Bundle bundle, String str) {
        Parcelable parcelable;
        Bundle bundle2 = bundle.getBundle(str);
        ClassLoader classLoader = IdentifiersResult.class.getClassLoader();
        if (bundle2 == null) {
            parcelable = null;
        } else {
            bundle2.setClassLoader(classLoader);
            parcelable = bundle2.getParcelable(Application.s("旅"));
        }
        IdentifiersResult identifiersResult = (IdentifiersResult) parcelable;
        return identifiersResult == null ? new IdentifiersResult(null, IdentifierStatus.UNKNOWN, Application.s("濾")) : identifiersResult;
    }

    public static IdentifiersResult a(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        return new IdentifiersResult(str, isEmpty ? IdentifierStatus.UNKNOWN : IdentifierStatus.OK, isEmpty ? Application.s("礪") : null);
    }

    public final void b(Bundle bundle) {
        IdentifiersResult identifiersResult = this.a;
        Bundle bundle2 = new Bundle();
        String s4 = Application.s("旅");
        bundle2.putParcelable(s4, identifiersResult);
        bundle.putBundle(Application.s("閭"), bundle2);
        IdentifiersResult identifiersResult2 = this.f10575b;
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable(s4, identifiersResult2);
        bundle.putBundle(Application.s("驪"), bundle3);
        IdentifiersResult identifiersResult3 = this.f10576c;
        Bundle bundle4 = new Bundle();
        bundle4.putParcelable(s4, identifiersResult3);
        bundle.putBundle(Application.s("麗"), bundle4);
        IdentifiersResult identifiersResult4 = this.f10577d;
        Bundle bundle5 = new Bundle();
        bundle5.putParcelable(s4, identifiersResult4);
        bundle.putBundle(Application.s("黎"), bundle5);
        IdentifiersResult identifiersResult5 = this.f10578e;
        Bundle bundle6 = new Bundle();
        bundle6.putParcelable(s4, identifiersResult5);
        bundle.putBundle(Application.s("力"), bundle6);
        IdentifiersResult identifiersResult6 = this.f10579f;
        Bundle bundle7 = new Bundle();
        bundle7.putParcelable(s4, identifiersResult6);
        bundle.putBundle(Application.s("曆"), bundle7);
        IdentifiersResult identifiersResult7 = this.f10580g;
        Bundle bundle8 = new Bundle();
        bundle8.putParcelable(s4, identifiersResult7);
        bundle.putBundle(Application.s("歷"), bundle8);
        IdentifiersResult identifiersResult8 = this.f10581h;
        Bundle bundle9 = new Bundle();
        bundle9.putParcelable(s4, identifiersResult8);
        bundle.putBundle(Application.s("轢"), bundle9);
        IdentifiersResult identifiersResult9 = this.f10582i;
        Bundle bundle10 = new Bundle();
        bundle10.putParcelable(s4, identifiersResult9);
        bundle.putBundle(Application.s("年"), bundle10);
        IdentifiersResult identifiersResult10 = this.f10583j;
        Bundle bundle11 = new Bundle();
        bundle11.putParcelable(s4, identifiersResult10);
        bundle.putBundle(Application.s("憐"), bundle11);
        IdentifiersResult identifiersResult11 = this.f10584k;
        Bundle bundle12 = new Bundle();
        bundle12.putParcelable(s4, identifiersResult11);
        bundle.putBundle(Application.s("戀"), bundle12);
        bundle.putLong(Application.s("撚"), this.f10585l);
        bundle.putLong(Application.s("漣"), this.f10586m);
        W9 w9 = this.f10587n;
        Bundle bundle13 = new Bundle();
        bundle13.putParcelable(s4, w9);
        bundle.putBundle(Application.s("廬"), bundle13);
        bundle.putBundle(Application.s("煉"), C0526oa.I.p().i());
    }

    public final String toString() {
        return Application.s("璉") + this.a + Application.s("秊") + this.f10575b + Application.s("練") + this.f10576c + Application.s("聯") + this.f10577d + Application.s("輦") + this.f10578e + Application.s("蓮") + this.f10579f + Application.s("連") + this.f10580g + Application.s("鍊") + this.f10581h + Application.s("列") + this.f10582i + Application.s("劣") + this.f10583j + Application.s("咽") + this.f10584k + Application.s("烈") + this.f10585l + Application.s("裂") + this.f10586m + Application.s("說") + this.f10587n + Application.s("廉") + this.f10588o + '}';
    }
}
