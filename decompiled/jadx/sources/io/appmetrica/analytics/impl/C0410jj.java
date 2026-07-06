package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* renamed from: io.appmetrica.analytics.impl.jj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0410jj {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f11523b;

    /* renamed from: c, reason: collision with root package name */
    public final CounterConfigurationReporterType f11524c;

    /* renamed from: d, reason: collision with root package name */
    public final C0485mj f11525d;

    public C0410jj(String str, Context context, CounterConfigurationReporterType counterConfigurationReporterType, C0485mj c0485mj) {
        this.a = str;
        this.f11523b = context;
        int i4 = AbstractC0384ij.a[counterConfigurationReporterType.ordinal()];
        if (i4 == 1) {
            this.f11524c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MAIN;
        } else if (i4 != 2) {
            this.f11524c = null;
        } else {
            this.f11524c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MANUAL;
        }
        this.f11525d = c0485mj;
    }
}
