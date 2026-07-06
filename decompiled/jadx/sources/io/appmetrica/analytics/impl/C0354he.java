package io.appmetrica.analytics.impl;

import java.lang.reflect.Field;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.he, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0354he {
    public static final B9 a(C0354he c0354he, K9 k9, Object obj) {
        int i4;
        c0354he.getClass();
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
        C0380ie.f11434b.getClass();
        JSONObject jSONObject = new JSONObject();
        for (Field field : obj.getClass().getFields()) {
            try {
                jSONObject.put(field.getName(), field.get(obj));
            } catch (Throwable unused) {
            }
        }
        b9.f9990b = jSONObject.toString().getBytes(t7.a.b);
        return b9;
    }
}
