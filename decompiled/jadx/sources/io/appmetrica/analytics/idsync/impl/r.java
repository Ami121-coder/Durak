package io.appmetrica.analytics.idsync.impl;

import android.net.Uri;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class r implements s {
    public final ServiceContext a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9896b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9897c = Application.s("\uf68c");

    /* renamed from: d, reason: collision with root package name */
    public final String f9898d = Application.s("\uf68d");

    /* renamed from: e, reason: collision with root package name */
    public final String f9899e = Application.s("\uf68e");

    /* renamed from: f, reason: collision with root package name */
    public final String f9900f = Application.s("\uf68f");

    /* renamed from: g, reason: collision with root package name */
    public final String f9901g = Application.s("\uf690");

    /* renamed from: h, reason: collision with root package name */
    public final String f9902h = Application.s("\uf691");

    /* renamed from: i, reason: collision with root package name */
    public final long f9903i = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: j, reason: collision with root package name */
    public final long f9904j = 1000;

    /* renamed from: k, reason: collision with root package name */
    public final SystemTimeProvider f9905k = new SystemTimeProvider();

    /* renamed from: l, reason: collision with root package name */
    public final u f9906l;

    public r(ServiceContext serviceContext, String str) {
        this.a = serviceContext;
        this.f9896b = str;
        this.f9906l = new u(serviceContext);
    }

    public static final void a(r rVar, String str, String str2, IHandlerExecutor iHandlerExecutor, long j2) {
        long j4 = rVar.f9904j;
        if (rVar.f9906l.a(str, str2)) {
            return;
        }
        rVar.a(str, str2, iHandlerExecutor, j2, 0, j4);
    }

    public static final void a(r rVar, String str, String str2, IHandlerExecutor iHandlerExecutor, long j2, int i4, long j4) {
        int i5 = i4 + 1;
        if (rVar.f9906l.a(str, str2)) {
            return;
        }
        rVar.a(str, str2, iHandlerExecutor, j2, i5, j4);
    }

    @Override // io.appmetrica.analytics.idsync.impl.s
    public final void a(String str, SdkIdentifiers sdkIdentifiers) {
        PlatformIdentifiers platformIdentifiers = this.a.getPlatformIdentifiers();
        AdvertisingIdsHolder identifiers = platformIdentifiers.getAdvIdentifiersProvider().getIdentifiers(this.a.getContext());
        Uri.Builder buildUpon = Uri.parse(this.f9896b).buildUpon();
        AdTrackingInfo adTrackingInfo = identifiers.getGoogle().mAdTrackingInfo;
        if (adTrackingInfo != null) {
            buildUpon.appendQueryParameter(this.f9897c, adTrackingInfo.advId);
        }
        AdTrackingInfo adTrackingInfo2 = identifiers.getHuawei().mAdTrackingInfo;
        if (adTrackingInfo2 != null) {
            buildUpon.appendQueryParameter(this.f9898d, adTrackingInfo2.advId);
        }
        AdTrackingInfo adTrackingInfo3 = identifiers.getYandex().mAdTrackingInfo;
        if (adTrackingInfo3 != null) {
            buildUpon.appendQueryParameter(this.f9899e, adTrackingInfo3.advId);
        }
        buildUpon.appendQueryParameter(this.f9900f, sdkIdentifiers.getUuid());
        buildUpon.appendQueryParameter(this.f9901g, sdkIdentifiers.getDeviceId());
        String id = platformIdentifiers.getAppSetIdProvider().getAppSetId().getId();
        if (id != null) {
            buildUpon.appendQueryParameter(this.f9902h, id);
        }
        String uri = buildUpon.build().toString();
        IHandlerExecutor supportIOExecutor = this.a.getExecutorProvider().getSupportIOExecutor();
        supportIOExecutor.execute(new v6.c(this, uri, str, supportIOExecutor, this.f9905k.currentTimeMillis()));
    }

    public final void a(String str, String str2, IHandlerExecutor iHandlerExecutor, long j2, int i4, long j4) {
        long j5 = j4 * 2;
        if ((this.f9905k.currentTimeMillis() - j2) + j5 <= this.f9903i) {
            iHandlerExecutor.executeDelayed(new v6.d(this, str, str2, iHandlerExecutor, j2, i4, j5), j4);
        }
    }
}
