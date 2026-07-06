package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class h extends Lambda implements l7.a {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f9752b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9753c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, Intent intent, int i4) {
        super(0);
        this.a = context;
        this.f9752b = intent;
        this.f9753c = i4;
    }

    public final Object invoke() {
        return this.a.getPackageManager().resolveActivity(this.f9752b, this.f9753c);
    }
}
