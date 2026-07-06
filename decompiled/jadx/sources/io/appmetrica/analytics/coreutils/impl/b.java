package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class b extends Lambda implements l7.a {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9743b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9744c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, String str, int i4) {
        super(0);
        this.a = context;
        this.f9743b = str;
        this.f9744c = i4;
    }

    public final Object invoke() {
        return this.a.getPackageManager().getApplicationInfo(this.f9743b, this.f9744c);
    }
}
