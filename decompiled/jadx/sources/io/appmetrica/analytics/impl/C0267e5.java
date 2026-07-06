package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.e5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0267e5 {
    public final HashMap a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f11165b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Context f11166c;

    public C0267e5(Context context) {
        this.f11166c = context.getApplicationContext();
    }

    public final Ha a(R4 r4, C0570q4 c0570q4, P7 p7, HashMap hashMap) {
        Ha ha = (Ha) hashMap.get(r4.toString());
        if (ha != null) {
            ha.a(c0570q4);
            return ha;
        }
        Ha a = p7.a(this.f11166c, r4, c0570q4);
        hashMap.put(r4.toString(), a);
        return a;
    }
}
