package io.appmetrica.analytics.impl;

import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.jk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0411jk {
    public final C0385ik a;

    /* renamed from: b, reason: collision with root package name */
    public volatile A9 f11526b;

    /* renamed from: c, reason: collision with root package name */
    public volatile A9 f11527c;

    /* renamed from: d, reason: collision with root package name */
    public volatile A9 f11528d;

    /* renamed from: e, reason: collision with root package name */
    public volatile A9 f11529e;

    /* renamed from: f, reason: collision with root package name */
    public volatile A9 f11530f;

    /* renamed from: g, reason: collision with root package name */
    public volatile A9 f11531g;

    /* renamed from: h, reason: collision with root package name */
    public volatile ExecutorC0360hk f11532h;

    public C0411jk() {
        this(new C0385ik());
    }

    public C0411jk(C0385ik c0385ik) {
        new HashMap();
        this.a = c0385ik;
    }

    public final IHandlerExecutor a() {
        if (this.f11531g == null) {
            synchronized (this) {
                try {
                    if (this.f11531g == null) {
                        this.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("ﰳ"));
                        this.f11531g = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f11531g;
    }

    public final IHandlerExecutor b() {
        if (this.f11528d == null) {
            synchronized (this) {
                try {
                    if (this.f11528d == null) {
                        this.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("ﰴ"));
                        this.f11528d = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f11528d;
    }

    public final IHandlerExecutor c() {
        if (this.f11529e == null) {
            synchronized (this) {
                try {
                    if (this.f11529e == null) {
                        this.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("ﰵ"));
                        this.f11529e = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f11529e;
    }

    public final IHandlerExecutor d() {
        if (this.f11527c == null) {
            synchronized (this) {
                try {
                    if (this.f11527c == null) {
                        this.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("ﰶ"));
                        this.f11527c = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f11527c;
    }
}
