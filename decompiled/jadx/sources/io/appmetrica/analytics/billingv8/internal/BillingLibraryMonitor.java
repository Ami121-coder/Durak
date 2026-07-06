package io.appmetrica.analytics.billingv8.internal;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.PendingPurchasesParams;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.billinginterface.internal.update.UpdatePolicy;
import io.appmetrica.analytics.billingv8.impl.b;
import io.appmetrica.analytics.billingv8.impl.c;
import io.appmetrica.analytics.billingv8.impl.d;
import io.appmetrica.analytics.billingv8.impl.l;
import io.appmetrica.analytics.billingv8.impl.n;
import io.appmetrica.analytics.billingv8.impl.o;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class BillingLibraryMonitor implements BillingMonitor, n {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f9707b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f9708c;

    /* renamed from: d, reason: collision with root package name */
    private final BillingInfoSender f9709d;

    /* renamed from: e, reason: collision with root package name */
    private final BillingInfoManager f9710e;

    /* renamed from: f, reason: collision with root package name */
    private final UpdatePolicy f9711f;

    /* renamed from: g, reason: collision with root package name */
    private BillingConfig f9712g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9713h;

    public BillingLibraryMonitor(Context context, Executor executor, Executor executor2, BillingInfoStorage billingInfoStorage, BillingInfoSender billingInfoSender, BillingInfoManager billingInfoManager, UpdatePolicy updatePolicy) {
        this.a = context;
        this.f9707b = executor;
        this.f9708c = executor2;
        this.f9709d = billingInfoSender;
        this.f9710e = billingInfoManager;
        this.f9711f = updatePolicy;
    }

    public /* synthetic */ BillingLibraryMonitor(Context context, Executor executor, Executor executor2, BillingInfoStorage billingInfoStorage, BillingInfoSender billingInfoSender, BillingInfoManager billingInfoManager, UpdatePolicy updatePolicy, int i4, i iVar) {
        this(context, executor, executor2, billingInfoStorage, billingInfoSender, (i4 & 32) != 0 ? new c(billingInfoStorage) : billingInfoManager, (i4 & 64) != 0 ? new o(null, 1, null) : updatePolicy);
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.config.BillingConfigChangedListener
    public synchronized void onBillingConfigChanged(BillingConfig billingConfig) {
        if (p.e(this.f9712g, billingConfig)) {
            return;
        }
        this.f9712g = billingConfig;
        if (billingConfig != null && !this.f9713h) {
            this.f9713h = true;
            BillingClient build = BillingClient.newBuilder(this.a).setListener(new l()).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
            build.startConnection(new b(billingConfig, build, new BillingLibraryMonitor$updateBilling$1(this), new d(build), this));
        }
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor
    public void onSessionResumed() {
        try {
            BillingConfig billingConfig = this.f9712g;
            if (billingConfig != null && !this.f9713h) {
                this.f9713h = true;
                BillingClient build = BillingClient.newBuilder(this.a).setListener(new l()).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
                build.startConnection(new b(billingConfig, build, new BillingLibraryMonitor$updateBilling$1(this), new d(build), this));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // io.appmetrica.analytics.billingv8.impl.n
    public synchronized void onUpdateFinished() {
        this.f9713h = false;
    }
}
