package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: io.appmetrica.analytics.impl.cd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0224cd {
    public final Executor a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0661tl f11069b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11070c;

    /* renamed from: d, reason: collision with root package name */
    public final SystemTimeProvider f11071d;

    public C0224cd(IHandlerExecutor iHandlerExecutor, AbstractC0778yd abstractC0778yd, String str, SystemTimeProvider systemTimeProvider) {
        this.a = iHandlerExecutor;
        this.f11069b = abstractC0778yd;
        this.f11070c = str;
        this.f11071d = systemTimeProvider;
    }

    public static final void a(C0224cd c0224cd, List list) {
        Pj pj = AbstractC0510nj.a;
        C0275ed c0275ed = new C0275ed(c0224cd.f11069b, c0224cd.f11070c, c0224cd.f11071d, list);
        pj.getClass();
        pj.a(new Dj(c0275ed));
    }

    public final void a(final ArrayList arrayList) {
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.eq
            @Override // java.lang.Runnable
            public final void run() {
                C0224cd.a(C0224cd.this, arrayList);
            }
        });
    }
}
