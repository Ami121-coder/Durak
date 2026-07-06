package io.appmetrica.analytics.location.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;

/* loaded from: classes4.dex */
public class u implements LastKnownLocationExtractor {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final PermissionResolutionStrategy f12285b;

    /* renamed from: c, reason: collision with root package name */
    public final LocationListener f12286c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12287d;

    public u(Context context, PermissionResolutionStrategy permissionResolutionStrategy, LocationListener locationListener, String str) {
        this.a = context;
        this.f12285b = permissionResolutionStrategy;
        this.f12286c = locationListener;
        this.f12287d = str;
    }

    public static final Location a(u uVar, LocationManager locationManager) {
        return locationManager.getLastKnownLocation(uVar.f12287d);
    }

    public final Context a() {
        return this.a;
    }

    public final LocationListener b() {
        return this.f12286c;
    }

    public final PermissionResolutionStrategy c() {
        return this.f12285b;
    }

    public final String d() {
        return this.f12287d;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor
    @SuppressLint({"MissingPermission"})
    public final void updateLastKnownLocation() {
        if (this.f12285b.hasNecessaryPermissions(this.a)) {
            Location location = (Location) SystemServiceUtils.accessSystemServiceByNameSafely(this.a, Application.s("﹠"), Application.s("﹟") + this.f12287d, Application.s("﹡"), new w6.c(this));
            if (location != null) {
                this.f12286c.onLocationChanged(location);
            }
        }
    }
}
