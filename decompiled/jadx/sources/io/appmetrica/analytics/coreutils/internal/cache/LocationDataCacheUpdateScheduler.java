package io.appmetrica.analytics.coreutils.internal.cache;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler;
import io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class LocationDataCacheUpdateScheduler implements CacheUpdateScheduler {
    private final ICommonExecutor a;

    /* renamed from: b, reason: collision with root package name */
    private final ILastKnownUpdater f9764b;

    /* renamed from: c, reason: collision with root package name */
    private final UpdateConditionsChecker f9765c;

    /* renamed from: d, reason: collision with root package name */
    private final a f9766d = new a(this);

    /* renamed from: e, reason: collision with root package name */
    private final b f9767e = new b(this);

    public LocationDataCacheUpdateScheduler(ICommonExecutor iCommonExecutor, ILastKnownUpdater iLastKnownUpdater, UpdateConditionsChecker updateConditionsChecker, String str) {
        this.a = iCommonExecutor;
        this.f9764b = iLastKnownUpdater;
        this.f9765c = updateConditionsChecker;
        String.format(Application.s("\uf5cd"), str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler
    public void onStateUpdated() {
        this.a.remove(this.f9766d);
        this.a.executeDelayed(this.f9766d, 90L, TimeUnit.SECONDS);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler
    public void scheduleUpdateIfNeededNow() {
        this.a.execute(this.f9767e);
    }

    public void startUpdates() {
        onStateUpdated();
    }

    public void stopUpdates() {
        this.a.remove(this.f9766d);
        this.a.remove(this.f9767e);
    }
}
