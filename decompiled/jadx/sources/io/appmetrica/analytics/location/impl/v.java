package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;

/* loaded from: classes4.dex */
public final class v implements LastKnownLocationExtractorProvider {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final s f12288b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12289c;

    public v(String str, s sVar, String str2) {
        this.a = str;
        this.f12288b = sVar;
        this.f12289c = str2;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final u getExtractor(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        return new u(context, this.f12288b.a(permissionExtractor), locationListener, this.a);
    }

    @Override // io.appmetrica.analytics.locationapi.internal.Identifiable
    public final String getIdentifier() {
        return this.f12289c;
    }
}
