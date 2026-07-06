package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.internal.Lambda;
import z6.q;

/* loaded from: classes4.dex */
public final class k extends Lambda implements l7.a {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentName f9757b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9758c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, ComponentName componentName, int i4, int i5) {
        super(0);
        this.a = context;
        this.f9757b = componentName;
        this.f9758c = i4;
        this.f9759d = i5;
    }

    public final Object invoke() {
        this.a.getPackageManager().setComponentEnabledSetting(this.f9757b, this.f9758c, this.f9759d);
        return q.a;
    }
}
