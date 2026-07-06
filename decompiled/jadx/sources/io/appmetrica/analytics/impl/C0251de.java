package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: io.appmetrica.analytics.impl.de, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0251de {
    public static final B9 a(C0251de c0251de, K9 k9) {
        int i4;
        c0251de.getClass();
        B9 b9 = new B9();
        switch (k9) {
            case EF0:
                i4 = 0;
                break;
            case a:
                i4 = 1;
                break;
            case f10278b:
                i4 = 2;
                break;
            case f10279c:
                i4 = 3;
                break;
            case f10280d:
                i4 = 4;
                break;
            case f10281e:
                i4 = 5;
                break;
            case f10282f:
                i4 = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        b9.a = i4;
        return b9;
    }
}
