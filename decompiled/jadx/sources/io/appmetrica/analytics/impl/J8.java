package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public enum J8 {
    f10251b(0),
    f10252c(1),
    f10253d(2);

    public final int a;

    J8(int i4) {
        this.a = i4;
    }

    public static J8 a(Integer num) {
        if (num != null) {
            for (J8 j8 : values()) {
                if (j8.a == num.intValue()) {
                    return j8;
                }
            }
        }
        return f10251b;
    }
}
