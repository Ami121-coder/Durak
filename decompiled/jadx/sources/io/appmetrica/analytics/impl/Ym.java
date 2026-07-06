package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* loaded from: classes4.dex */
public final class Ym implements so {
    @Override // io.appmetrica.analytics.impl.so
    public final byte[] a(O8 o8, C0408jh c0408jh) {
        return !TextUtils.isEmpty(o8.f10429b) ? StringUtils.getUTF8Bytes(o8.f10429b) : new byte[0];
    }
}
