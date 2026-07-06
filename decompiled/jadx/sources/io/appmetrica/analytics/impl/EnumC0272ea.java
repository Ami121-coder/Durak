package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.ea, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC0272ea {
    f11187b(0),
    f11188c(1),
    f11189d(2);

    public final int a;

    EnumC0272ea(int i4) {
        this.a = i4;
    }

    public static EnumC0272ea a(Integer num) {
        if (num != null) {
            for (EnumC0272ea enumC0272ea : values()) {
                if (enumC0272ea.a == num.intValue()) {
                    return enumC0272ea;
                }
            }
        }
        return f11187b;
    }
}
