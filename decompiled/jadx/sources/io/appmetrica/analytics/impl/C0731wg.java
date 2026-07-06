package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceReferrer;

/* renamed from: io.appmetrica.analytics.impl.wg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0731wg {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12140b;

    /* renamed from: c, reason: collision with root package name */
    public final C0204bj f12141c;

    public C0731wg(ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new C0204bj(eCommerceReferrer.getScreen()));
    }

    public C0731wg(String str, String str2, C0204bj c0204bj) {
        this.a = str;
        this.f12140b = str2;
        this.f12141c = c0204bj;
    }

    public final String toString() {
        return Application.s("ﶭ") + this.a + Application.s("ﶮ") + this.f12140b + Application.s("ﶯ") + this.f12141c + '}';
    }
}
