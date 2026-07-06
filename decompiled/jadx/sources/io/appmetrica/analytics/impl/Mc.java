package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.permission.AlwaysAllowPermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class Mc implements InterfaceC0589qn {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final PermissionResolutionStrategy f10365b;

    /* renamed from: c, reason: collision with root package name */
    public final CellularNetworkTypeExtractor f10366c;

    /* renamed from: d, reason: collision with root package name */
    public final CachedDataProvider.CachedData f10367d;

    public Mc(Context context) {
        this.a = context;
        this.f10365b = AndroidUtils.isApiAchieved(29) ? new SinglePermissionStrategy(C0526oa.k().j(), Application.s("\uf87b")) : new AlwaysAllowPermissionStrategy();
        this.f10366c = new CellularNetworkTypeExtractor(context);
        long millis = TimeUnit.SECONDS.toMillis(20L);
        this.f10367d = new CachedDataProvider.CachedData(millis, millis * 2, Application.s("\uf87c"));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0589qn
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized Lc a() {
        Lc lc;
        try {
            lc = (Lc) this.f10367d.getData();
            if (lc != null) {
                if (this.f10367d.shouldUpdateData()) {
                }
            }
            lc = new Lc(this.f10365b.hasNecessaryPermissions(this.a) ? this.f10366c.getNetworkType() : Application.s("\uf87d"));
            this.f10367d.setData(lc);
        } catch (Throwable th) {
            throw th;
        }
        return lc;
    }
}
