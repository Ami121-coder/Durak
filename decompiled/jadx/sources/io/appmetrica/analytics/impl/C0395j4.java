package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: io.appmetrica.analytics.impl.j4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0395j4 {
    public static InterfaceC0344h4 a(Q3 q32) {
        switch (AbstractC0370i4.a[q32.f10488e.ordinal()]) {
            case 1:
                return new C0197bc();
            case 2:
                return new C0359hj();
            case 3:
                return new C0435kj();
            case 4:
                return new Bh(new Dh());
            case 5:
                return new Bh(new Tj());
            case 6:
                return new C0478mc();
            case 7:
                return new C0478mc();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
