package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class e extends Lambda implements l7.a {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9747b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9748c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, String str, int i4) {
        super(0);
        this.a = context;
        this.f9747b = str;
        this.f9748c = i4;
    }

    public final Object invoke() {
        return this.a.getPackageManager().getPackageInfo(this.f9747b, this.f9748c);
    }
}
