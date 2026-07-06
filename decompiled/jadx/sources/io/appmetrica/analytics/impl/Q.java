package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Q extends Lambda implements l7.a {
    public final /* synthetic */ U a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(U u2) {
        super(0);
        this.a = u2;
    }

    public final Object invoke() {
        U u2 = this.a;
        N n4 = u2.f10623f;
        Context context = u2.a;
        n4.getClass();
        return N.a(new L(n4, context));
    }
}
