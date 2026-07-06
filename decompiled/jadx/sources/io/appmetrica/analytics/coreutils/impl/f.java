package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class f extends Lambda implements l7.a {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentName f9749b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9750c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, ComponentName componentName, int i4) {
        super(0);
        this.a = context;
        this.f9749b = componentName;
        this.f9750c = i4;
    }

    public final Object invoke() {
        return this.a.getPackageManager().getServiceInfo(this.f9749b, this.f9750c);
    }
}
