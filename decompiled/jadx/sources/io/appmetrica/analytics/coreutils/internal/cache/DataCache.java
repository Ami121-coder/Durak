package io.appmetrica.analytics.coreutils.internal.cache;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler;
import io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;

/* loaded from: classes4.dex */
public abstract class DataCache<T> implements UpdateConditionsChecker {
    private CacheUpdateScheduler a;
    protected final CachedDataProvider.CachedData<T> mCachedData;

    public DataCache(long j2, long j4, String str) {
        String.format(Application.s("\uf5cc"), str);
        this.mCachedData = new CachedDataProvider.CachedData<>(j2, j4, str);
    }

    public CachedDataProvider.CachedData<T> getCachedData() {
        return this.mCachedData;
    }

    public T getData() {
        CacheUpdateScheduler cacheUpdateScheduler;
        if (shouldUpdate() && (cacheUpdateScheduler = this.a) != null) {
            cacheUpdateScheduler.scheduleUpdateIfNeededNow();
        }
        if (this.mCachedData.shouldClearData()) {
            this.mCachedData.setData(null);
        }
        return this.mCachedData.getData();
    }

    public void setUpdateScheduler(CacheUpdateScheduler cacheUpdateScheduler) {
        this.a = cacheUpdateScheduler;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker
    public boolean shouldUpdate() {
        return this.mCachedData.isEmpty() || this.mCachedData.shouldUpdateData();
    }

    protected abstract boolean shouldUpdate(T t4);

    public void updateCacheControl(long j2, long j4) {
        this.mCachedData.setExpirationPolicy(j2, j4);
    }

    public void updateData(T t4) {
        if (shouldUpdate(t4)) {
            this.mCachedData.setData(t4);
            CacheUpdateScheduler cacheUpdateScheduler = this.a;
            if (cacheUpdateScheduler != null) {
                cacheUpdateScheduler.onStateUpdated();
            }
        }
    }
}
