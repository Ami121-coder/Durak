package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* renamed from: io.appmetrica.analytics.impl.p5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0546p5 implements InterfaceC0230cj {
    public BaseRequestConfig a;

    /* renamed from: b, reason: collision with root package name */
    public final BaseRequestConfig.RequestConfigLoader f11824b;

    /* renamed from: c, reason: collision with root package name */
    public M5 f11825c;

    public AbstractC0546p5(BaseRequestConfig.RequestConfigLoader<Object, M5> requestConfigLoader, C0284em c0284em, ArgumentsMerger<Object, Object> argumentsMerger) {
        this.f11824b = requestConfigLoader;
        C0526oa.k().v().a(this);
        a(new M5(c0284em, C0526oa.k().v(), C0526oa.k().s(), argumentsMerger));
    }

    public final synchronized BaseRequestConfig a() {
        try {
            if (this.a == null) {
                this.a = this.f11824b.load(this.f11825c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    public final synchronized void a(M5 m5) {
        this.f11825c = m5;
    }

    public final synchronized void a(C0284em c0284em) {
        a(new M5(c0284em, C0526oa.I.v(), C0526oa.I.s(), b()));
        e();
    }

    public synchronized void a(Object obj) {
        if (!((ArgumentsMerger) this.f11825c.componentArguments).compareWithOtherArguments(obj)) {
            a(new M5(c(), C0526oa.I.v(), C0526oa.I.s(), (ArgumentsMerger) ((ArgumentsMerger) this.f11825c.componentArguments).mergeFrom(obj)));
            e();
        }
    }

    public final synchronized ArgumentsMerger<Object, Object> b() {
        return (ArgumentsMerger) this.f11825c.componentArguments;
    }

    public final synchronized C0284em c() {
        return this.f11825c.a;
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }

    public final synchronized void e() {
        this.a = null;
    }
}
