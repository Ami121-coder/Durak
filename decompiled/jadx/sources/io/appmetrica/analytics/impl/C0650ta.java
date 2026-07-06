package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.ta, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0650ta extends D2 {
    public C0650ta(int i4) {
        super(i4);
    }

    @Override // io.appmetrica.analytics.impl.D2, io.appmetrica.analytics.impl.InterfaceC0675ua
    public final Ln a(String str) {
        int i4 = 0;
        if (str != null) {
            int length = str.length();
            int i5 = this.a;
            if (length > i5) {
                String substring = str.substring(0, i5);
                i4 = str.getBytes().length - substring.getBytes().length;
                str = substring;
            }
        }
        return new Ln(str, new C0188b3(i4));
    }
}
