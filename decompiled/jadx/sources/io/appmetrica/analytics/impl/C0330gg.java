package io.appmetrica.analytics.impl;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.gg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0330gg implements InstallReferrerStateListener {
    public final /* synthetic */ C0356hg a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0606rg f11336b;

    public C0330gg(C0356hg c0356hg, InterfaceC0606rg interfaceC0606rg) {
        this.a = c0356hg;
        this.f11336b = interfaceC0606rg;
    }

    public static final void a(C0356hg c0356hg, InterfaceC0606rg interfaceC0606rg) {
        InstallReferrerClient installReferrerClient;
        try {
            try {
                ReferrerDetails installReferrer = c0356hg.f11369b.getInstallReferrer();
                interfaceC0606rg.a(new C0482mg(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), EnumC0457lg.f11624c));
                installReferrerClient = c0356hg.f11369b;
            } catch (Throwable th) {
                try {
                    interfaceC0606rg.a(th);
                    installReferrerClient = c0356hg.f11369b;
                } catch (Throwable th2) {
                    try {
                        c0356hg.f11369b.endConnection();
                    } catch (Throwable unused) {
                    }
                    throw th2;
                }
            }
            installReferrerClient.endConnection();
        } catch (Throwable unused2) {
        }
    }

    public final void onInstallReferrerServiceDisconnected() {
    }

    public final void onInstallReferrerSetupFinished(int i4) {
        if (i4 == 0) {
            final C0356hg c0356hg = this.a;
            ICommonExecutor iCommonExecutor = c0356hg.a;
            final InterfaceC0606rg interfaceC0606rg = this.f11336b;
            iCommonExecutor.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.jq
                @Override // java.lang.Runnable
                public final void run() {
                    C0330gg.a(C0356hg.this, interfaceC0606rg);
                }
            });
            return;
        }
        this.a.a(this.f11336b, new IllegalStateException(Application.s("﮲") + i4));
    }
}
