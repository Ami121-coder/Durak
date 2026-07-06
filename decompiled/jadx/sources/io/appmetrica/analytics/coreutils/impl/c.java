package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class c extends Lambda implements l7.a {
    public final /* synthetic */ SafePackageManager a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f9745b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SafePackageManager safePackageManager, Context context) {
        super(0);
        this.a = safePackageManager;
        this.f9745b = context;
    }

    public final Object invoke() {
        SafePackageManager safePackageManager = this.a;
        Context context = this.f9745b;
        ApplicationInfo applicationInfo = safePackageManager.getApplicationInfo(context, context.getPackageName(), 128);
        if (applicationInfo != null) {
            return applicationInfo.metaData;
        }
        return null;
    }
}
