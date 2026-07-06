package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class T extends Lambda implements l7.a {
    public final /* synthetic */ U a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fi f10571b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(U u2, Fi fi) {
        super(0);
        this.a = u2;
        this.f10571b = fi;
    }

    public final Object invoke() {
        U u2 = this.a;
        N n4 = u2.f10625h;
        Context context = u2.a;
        Fi fi = this.f10571b;
        n4.getClass();
        return N.a(new M(n4, context, fi));
    }
}
