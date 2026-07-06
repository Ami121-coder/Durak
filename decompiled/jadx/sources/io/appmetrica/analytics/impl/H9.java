package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public abstract class H9 {
    public static final B9 a(int i4, String str) {
        byte[] bArr;
        B9 b9 = new B9();
        b9.a = i4;
        if (str == null || (bArr = str.getBytes(t7.a.b)) == null) {
            bArr = b9.f9990b;
        }
        b9.f9990b = bArr;
        return b9;
    }
}
