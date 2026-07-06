package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;

/* loaded from: classes4.dex */
public final class N9 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Um f10398b;

    /* renamed from: c, reason: collision with root package name */
    public final X2 f10399c;

    /* renamed from: d, reason: collision with root package name */
    public final SafePackageManager f10400d;

    public N9(Context context) {
        this(context, new Um(context, Application.s("\uf8ad")), new X2(context, Application.s("\uf8ae")), new SafePackageManager());
    }

    public N9(Context context, Um um, X2 x22, SafePackageManager safePackageManager) {
        this.a = context;
        this.f10398b = um;
        this.f10399c = x22;
        this.f10400d = safePackageManager;
    }
}
