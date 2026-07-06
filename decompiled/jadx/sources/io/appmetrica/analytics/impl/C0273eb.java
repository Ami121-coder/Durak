package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.eb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0273eb {
    public static final B9 a(C0273eb c0273eb, K9 k9, JSONObject jSONObject) {
        int i4;
        c0273eb.getClass();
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
        b9.f9990b = jSONObject.toString().getBytes(t7.a.b);
        return b9;
    }
}
