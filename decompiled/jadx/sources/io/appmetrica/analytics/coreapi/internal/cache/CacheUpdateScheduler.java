package io.appmetrica.analytics.coreapi.internal.cache;

/* loaded from: classes4.dex */
public interface CacheUpdateScheduler {
    void onStateUpdated();

    void scheduleUpdateIfNeededNow();
}
