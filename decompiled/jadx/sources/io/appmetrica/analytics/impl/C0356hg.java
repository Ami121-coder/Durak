package io.appmetrica.analytics.impl;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.hg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0356hg implements Pa {
    public final ICommonExecutor a;

    /* renamed from: b, reason: collision with root package name */
    public final InstallReferrerClient f11369b;

    public C0356hg(Context context, ICommonExecutor iCommonExecutor) {
        this.a = iCommonExecutor;
        this.f11369b = InstallReferrerClient.newBuilder(context).build();
    }

    public static final void b(InterfaceC0606rg interfaceC0606rg, Throwable th) {
        interfaceC0606rg.a(th);
    }

    @Override // io.appmetrica.analytics.impl.Pa
    public final void a(InterfaceC0606rg interfaceC0606rg) {
        this.f11369b.startConnection(new C0330gg(this, interfaceC0606rg));
    }

    public final void a(final InterfaceC0606rg interfaceC0606rg, final Throwable th) {
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.kq
            @Override // java.lang.Runnable
            public final void run() {
                C0356hg.b(InterfaceC0606rg.this, th);
            }
        });
    }
}
