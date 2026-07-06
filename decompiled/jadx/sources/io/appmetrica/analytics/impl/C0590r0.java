package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* renamed from: io.appmetrica.analytics.impl.r0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0590r0 {
    public final Xn a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Boolean f11900b;

    /* renamed from: c, reason: collision with root package name */
    public Ca f11901c;

    /* renamed from: d, reason: collision with root package name */
    public Da f11902d;

    public C0590r0() {
        this(new Xn());
    }

    public C0590r0(Xn xn) {
        this.a = xn;
    }

    public final synchronized Ca a(Context context, S3 s32) {
        try {
            if (this.f11901c == null) {
                if (a(context)) {
                    this.f11901c = new C0690v0();
                } else {
                    this.f11901c = new C0566q0(context, s32);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11901c;
    }

    public final boolean a(Context context) {
        Boolean bool = this.f11900b;
        if (bool == null) {
            synchronized (this) {
                try {
                    bool = this.f11900b;
                    if (bool == null) {
                        this.a.getClass();
                        boolean a = Xn.a(context);
                        bool = Boolean.valueOf(!a);
                        this.f11900b = bool;
                        if (!a) {
                            ImportantLogger.INSTANCE.info(Application.s("ﳴ"), Application.s("ﳵ"), new Object[0]);
                        }
                    }
                } finally {
                }
            }
        }
        return bool.booleanValue();
    }
}
