package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;

/* loaded from: classes4.dex */
public final class On implements so {
    public final I8 a;

    public On() {
        this(new I8());
    }

    public On(I8 i8) {
        this.a = i8;
    }

    public final I8 a() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final byte[] a(O8 o8, C0408jh c0408jh) {
        byte[] bArr = new byte[0];
        try {
            bArr = Base64Utils.decompressBase64GzipAsBytes(o8.f10429b);
        } catch (Throwable unused) {
        }
        byte[] a = ((H8) this.a.a.a(o8.f10442o)).a(bArr);
        return a == null ? new byte[0] : a;
    }
}
