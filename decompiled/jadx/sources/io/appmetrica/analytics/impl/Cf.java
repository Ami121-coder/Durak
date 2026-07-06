package io.appmetrica.analytics.impl;

import android.annotation.SuppressLint;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;

@DoNotInline
/* loaded from: classes4.dex */
public final class Cf implements Bf {
    private volatile String a;

    @SuppressLint({"PrivateApi"})
    private final String b() {
        try {
            Class<?> cls = Class.forName(Application.s("\uf71e"));
            Object invoke = cls.getMethod(Application.s("\uf720"), new Class[0]).invoke(cls.getMethod(Application.s("\uf71f"), new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (invoke != null) {
                return (String) invoke;
            }
            throw new NullPointerException(Application.s("\uf721"));
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    @Override // io.appmetrica.analytics.impl.Bf
    public String a() {
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = b();
                }
                z6.q qVar = z6.q.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.a;
    }
}
