package io.appmetrica.analytics.billingv6.internal;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.billinginterface.internal.update.UpdatePolicy;
import io.appmetrica.analytics.billingv6.impl.b;
import io.appmetrica.analytics.billingv6.impl.c;
import io.appmetrica.analytics.billingv6.impl.d;
import io.appmetrica.analytics.billingv6.impl.l;
import io.appmetrica.analytics.billingv6.impl.n;
import io.appmetrica.analytics.billingv6.impl.o;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class BillingLibraryMonitor implements BillingMonitor, n {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f9668b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f9669c;

    /* renamed from: d, reason: collision with root package name */
    private final BillingInfoSender f9670d;

    /* renamed from: e, reason: collision with root package name */
    private final BillingInfoManager f9671e;

    /* renamed from: f, reason: collision with root package name */
    private final UpdatePolicy f9672f;

    /* renamed from: g, reason: collision with root package name */
    private BillingConfig f9673g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9674h;

    public BillingLibraryMonitor(Context context, Executor executor, Executor executor2, BillingInfoStorage billingInfoStorage, BillingInfoSender billingInfoSender, BillingInfoManager billingInfoManager, UpdatePolicy updatePolicy) {
        this.a = context;
        this.f9668b = executor;
        this.f9669c = executor2;
        this.f9670d = billingInfoSender;
        this.f9671e = billingInfoManager;
        this.f9672f = updatePolicy;
    }

    public /* synthetic */ BillingLibraryMonitor(Context context, Executor executor, Executor executor2, BillingInfoStorage billingInfoStorage, BillingInfoSender billingInfoSender, BillingInfoManager billingInfoManager, UpdatePolicy updatePolicy, int i4, i iVar) {
        this(context, executor, executor2, billingInfoStorage, billingInfoSender, (i4 & 32) != 0 ? new c(billingInfoStorage) : billingInfoManager, (i4 & 64) != 0 ? new o(null, 1, null) : updatePolicy);
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.config.BillingConfigChangedListener
    public synchronized void onBillingConfigChanged(BillingConfig billingConfig) {
        if (p.e(this.f9673g, billingConfig)) {
            return;
        }
        this.f9673g = billingConfig;
        if (billingConfig != null && !this.f9674h) {
            this.f9674h = true;
            BillingClient build = BillingClient.newBuilder(this.a).setListener(new l()).enablePendingPurchases().build();
            build.startConnection(new b(billingConfig, build, new BillingLibraryMonitor$updateBilling$1(this), new d(build), this));
        }
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor
    public void onSessionResumed() {
        try {
            BillingConfig billingConfig = this.f9673g;
            if (billingConfig != null && !this.f9674h) {
                this.f9674h = true;
                BillingClient build = BillingClient.newBuilder(this.a).setListener(new l()).enablePendingPurchases().build();
                build.startConnection(new b(billingConfig, build, new BillingLibraryMonitor$updateBilling$1(this), new d(build), this));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // io.appmetrica.analytics.billingv6.impl.n
    public synchronized void onUpdateFinished() {
        this.f9674h = false;
    }
}
