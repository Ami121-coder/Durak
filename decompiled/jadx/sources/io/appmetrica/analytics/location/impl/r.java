package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class r extends u implements LocationReceiver {

    /* renamed from: e, reason: collision with root package name */
    public final Looper f12279e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12280f;

    public r(Context context, Looper looper, PermissionResolutionStrategy permissionResolutionStrategy, LocationListener locationListener) {
        super(context, permissionResolutionStrategy, locationListener, Application.s("﹢"));
        this.f12279e = looper;
        this.f12280f = TimeUnit.SECONDS.toMillis(1L);
    }

    public static final z6.q a(r rVar, LocationManager locationManager) {
        locationManager.requestLocationUpdates(rVar.f12287d, rVar.f12280f, 0.0f, rVar.f12286c, rVar.f12279e);
        return z6.q.a;
    }

    public static final z6.q b(r rVar, LocationManager locationManager) {
        locationManager.removeUpdates(rVar.f12286c);
        return z6.q.a;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiver
    public final void startLocationUpdates() {
        if (this.f12285b.hasNecessaryPermissions(this.a)) {
            SystemServiceUtils.accessSystemServiceByNameSafely(this.a, Application.s("﹦"), Application.s("﹣") + this.f12287d + Application.s("﹤"), Application.s("﹥"), new w6.b(this));
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiver
    public final void stopLocationUpdates() {
        Context context = this.a;
        w6.a aVar = new w6.a(this);
        SystemServiceUtils.accessSystemServiceByNameSafely(context, Application.s("﹦"), Application.s("\ufe67"), Application.s("﹥"), aVar);
    }
}
