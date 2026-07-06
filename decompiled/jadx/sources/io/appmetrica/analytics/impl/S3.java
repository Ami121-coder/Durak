package io.appmetrica.analytics.impl;

import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* loaded from: classes4.dex */
public final class S3 {
    public final R3 a;

    /* renamed from: b, reason: collision with root package name */
    public volatile A9 f10547b;

    /* renamed from: c, reason: collision with root package name */
    public volatile A9 f10548c;

    public S3() {
        this(new R3());
    }

    public S3(R3 r32) {
        this.a = r32;
    }

    public final IHandlerExecutor a() {
        if (this.f10547b == null) {
            synchronized (this) {
                try {
                    if (this.f10547b == null) {
                        this.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("不"));
                        this.f10547b = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f10547b;
    }

    public final ICommonExecutor b() {
        if (this.f10548c == null) {
            synchronized (this) {
                try {
                    if (this.f10548c == null) {
                        this.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("泌"));
                        this.f10548c = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f10548c;
    }
}
