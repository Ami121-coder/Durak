package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.ka, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0426ka implements Wb {
    @Override // io.appmetrica.analytics.impl.Wb
    public final C0168a9 a(C0398j7 c0398j7) {
        C0168a9 c0168a9 = null;
        if ((c0398j7 != null ? c0398j7.f11484b : null) != null && c0398j7.f11485c != null) {
            c0168a9 = new C0168a9();
            c0168a9.f10915b = c0398j7.f11484b.doubleValue();
            c0168a9.a = c0398j7.f11485c.doubleValue();
            Integer num = c0398j7.f11486d;
            if (num != null) {
                c0168a9.f10920g = num.intValue();
            }
            Integer num2 = c0398j7.f11487e;
            if (num2 != null) {
                c0168a9.f10918e = num2.intValue();
            }
            Integer num3 = c0398j7.f11488f;
            if (num3 != null) {
                c0168a9.f10917d = num3.intValue();
            }
            Integer num4 = c0398j7.f11489g;
            if (num4 != null) {
                c0168a9.f10919f = num4.intValue();
            }
            Long l4 = c0398j7.f11490h;
            if (l4 != null) {
                c0168a9.f10916c = TimeUnit.MILLISECONDS.toSeconds(l4.longValue());
            }
            String str = c0398j7.f11491i;
            if (str != null) {
                if (kotlin.jvm.internal.p.e(str, Application.s("ﰹ"))) {
                    c0168a9.f10921h = 1;
                } else if (kotlin.jvm.internal.p.e(str, Application.s("ﰺ"))) {
                    c0168a9.f10921h = 2;
                }
            }
            String str2 = c0398j7.f11492j;
            if (str2 != null) {
                c0168a9.f10922i = str2;
            }
        }
        return c0168a9;
    }
}
