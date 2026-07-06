package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* loaded from: classes4.dex */
public abstract class H4 extends AbstractC0546p5 {
    public H4(BaseRequestConfig.ComponentLoader<Object, Object, M5> componentLoader, C0284em c0284em, BaseRequestConfig.BaseRequestArguments<C0545p4, Object> baseRequestArguments) {
        super(componentLoader, c0284em, baseRequestArguments);
    }

    public final synchronized void a(C0545p4 c0545p4) {
        super.a((Object) c0545p4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0546p5
    public final void a(Object obj) {
        C0545p4 c0545p4 = (C0545p4) obj;
        synchronized (this) {
            super.a((Object) c0545p4);
        }
    }
}
