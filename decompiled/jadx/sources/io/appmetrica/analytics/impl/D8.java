package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* loaded from: classes4.dex */
public final class D8 implements so {
    public final I8 a;

    public D8() {
        this(new I8());
    }

    public D8(I8 i8) {
        this.a = i8;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final byte[] a(O8 o8, C0408jh c0408jh) {
        String str = o8.f10429b;
        return ((H8) this.a.a.a(o8.f10442o)).a(str != null ? StringUtils.getUTF8Bytes(str) : new byte[0]);
    }
}
