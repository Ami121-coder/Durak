package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;

/* loaded from: classes4.dex */
public final class Kf implements so, InterfaceC0798z8 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0798z8
    public final int a(J8 j8) {
        return 2;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final byte[] a(O8 o8, C0408jh c0408jh) {
        return TextUtils.isEmpty(o8.f10429b) ? new byte[0] : Base64.decode(o8.f10429b, 0);
    }
}
