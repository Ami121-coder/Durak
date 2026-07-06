package io.appmetrica.analytics.impl;

import android.util.Base64;

/* renamed from: io.appmetrica.analytics.impl.d3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0240d3 implements so {
    public final I8 a;

    public C0240d3() {
        this(new I8());
    }

    public C0240d3(I8 i8) {
        this.a = i8;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final byte[] a(O8 o8, C0408jh c0408jh) {
        byte[] bArr = new byte[0];
        String str = o8.f10429b;
        if (str != null) {
            try {
                bArr = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        I8 i8 = this.a;
        return ((H8) i8.a.a(o8.f10442o)).a(bArr);
    }
}
