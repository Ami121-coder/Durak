package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper;
import io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class b implements LastKnownLocationExtractor {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final PermissionResolutionStrategy f12251b;

    /* renamed from: c, reason: collision with root package name */
    public final LocationListener f12252c;

    /* renamed from: d, reason: collision with root package name */
    public final IHandlerExecutor f12253d;

    /* renamed from: e, reason: collision with root package name */
    public final d f12254e = new d();

    public b(Context context, PermissionResolutionStrategy permissionResolutionStrategy, LocationListener locationListener, IHandlerExecutor iHandlerExecutor) {
        this.a = context;
        this.f12251b = permissionResolutionStrategy;
        this.f12252c = locationListener;
        this.f12253d = iHandlerExecutor;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor
    public final void updateLastKnownLocation() {
        IGplLibraryWrapper gplLibraryWrapper;
        if (this.f12251b.hasNecessaryPermissions(this.a)) {
            try {
                d dVar = this.f12254e;
                Context context = this.a;
                LocationListener locationListener = this.f12252c;
                IHandlerExecutor iHandlerExecutor = this.f12253d;
                dVar.getClass();
                if (ReflectionUtils.detectClassExists(Application.s("﹋"))) {
                    try {
                        gplLibraryWrapper = new GplLibraryWrapper(context, locationListener, iHandlerExecutor.getLooper(), iHandlerExecutor, TimeUnit.SECONDS.toMillis(1L));
                    } catch (Throwable unused) {
                    }
                    gplLibraryWrapper.updateLastKnownLocation();
                }
                gplLibraryWrapper = new a();
                gplLibraryWrapper.updateLastKnownLocation();
            } catch (Throwable unused2) {
            }
        }
    }
}
