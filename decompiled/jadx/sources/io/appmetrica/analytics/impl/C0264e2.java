package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* renamed from: io.appmetrica.analytics.impl.e2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0264e2 {
    public final C0352hc a;

    /* renamed from: b, reason: collision with root package name */
    public final ICommonExecutor f11161b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11162c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11163d = true;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f11164e = new Runnable() { // from class: io.appmetrica.analytics.impl.gq
        @Override // java.lang.Runnable
        public final void run() {
            C0264e2.a(C0264e2.this);
        }
    };

    public C0264e2(C0352hc c0352hc, IHandlerExecutor iHandlerExecutor, long j2) {
        this.a = c0352hc;
        this.f11161b = iHandlerExecutor;
        this.f11162c = j2;
    }

    public static final void a(C0264e2 c0264e2) {
        C0378ic c0378ic = c0264e2.a.a;
        C0708vi c0708vi = c0378ic.f10219h;
        c0708vi.f12085c.a(c0378ic.f10213b.a);
    }
}
