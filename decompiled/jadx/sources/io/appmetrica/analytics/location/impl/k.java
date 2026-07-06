package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.Location;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.cache.LocationDataCacheUpdateScheduler;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class k implements ILastKnownUpdater, LocationControllerObserver {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final PermissionExtractor f12260b;

    /* renamed from: c, reason: collision with root package name */
    public final p f12261c;

    /* renamed from: d, reason: collision with root package name */
    public final IHandlerExecutor f12262d;

    /* renamed from: e, reason: collision with root package name */
    public final n f12263e;

    /* renamed from: f, reason: collision with root package name */
    public final LocationDataCacheUpdateScheduler f12264f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12265g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f12266h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f12267i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public Location f12268j;

    public k(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, p pVar) {
        this.a = context;
        this.f12261c = pVar;
        this.f12260b = permissionExtractor;
        this.f12262d = iHandlerExecutor;
        this.f12263e = new n(pVar);
        LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler = new LocationDataCacheUpdateScheduler(iHandlerExecutor, this, pVar.a(), Application.s("﹗"));
        this.f12264f = locationDataCacheUpdateScheduler;
        pVar.a().setUpdateScheduler(locationDataCacheUpdateScheduler);
    }

    public final synchronized Location a() {
        return (Location) this.f12261c.f12274b.getData();
    }

    public final synchronized void a(Location location) {
        if (location != null) {
            this.f12268j = location;
        }
    }

    public final void a(i iVar) {
        this.f12262d.execute(new j(this, iVar));
    }

    public final synchronized void a(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        LastKnownLocationExtractor extractor = lastKnownLocationExtractorProvider.getExtractor(this.a, this.f12260b, this.f12262d, this.f12263e);
        this.f12266h.put(lastKnownLocationExtractorProvider.getIdentifier(), extractor);
        if (this.f12265g) {
            extractor.updateLastKnownLocation();
        }
    }

    public final synchronized void a(LocationReceiverProvider locationReceiverProvider) {
        try {
            LocationReceiver locationReceiver = locationReceiverProvider.getLocationReceiver(this.a, this.f12260b, this.f12262d, this.f12263e);
            LocationReceiver locationReceiver2 = (LocationReceiver) this.f12267i.put(locationReceiverProvider.getIdentifier(), locationReceiver);
            if (this.f12265g) {
                if (locationReceiver2 != null) {
                    locationReceiver2.stopLocationUpdates();
                }
                locationReceiver.startLocationUpdates();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Location b() {
        return this.f12268j;
    }

    public final synchronized void b(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f12266h.remove(lastKnownLocationExtractorProvider.getIdentifier());
    }

    public final synchronized void b(LocationReceiverProvider locationReceiverProvider) {
        LocationReceiver locationReceiver = (LocationReceiver) this.f12267i.remove(locationReceiverProvider.getIdentifier());
        if (locationReceiver != null && this.f12265g) {
            locationReceiver.stopLocationUpdates();
        }
    }

    public final synchronized Location c() {
        Location location;
        location = this.f12268j;
        if (location == null) {
            location = a();
        }
        return location;
    }

    public final synchronized void d() {
        try {
            this.f12264f.startUpdates();
            Iterator it = this.f12267i.values().iterator();
            while (it.hasNext()) {
                ((LocationReceiver) it.next()).startLocationUpdates();
            }
            updateLastKnown();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        this.f12264f.stopUpdates();
        Iterator it = this.f12267i.values().iterator();
        while (it.hasNext()) {
            ((LocationReceiver) it.next()).stopLocationUpdates();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final synchronized void startLocationTracking() {
        if (!this.f12265g) {
            this.f12265g = true;
            d();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final synchronized void stopLocationTracking() {
        if (this.f12265g) {
            this.f12265g = false;
            e();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater
    public final synchronized void updateLastKnown() {
        Iterator it = this.f12266h.values().iterator();
        while (it.hasNext()) {
            ((LastKnownLocationExtractor) it.next()).updateLastKnownLocation();
        }
    }
}
