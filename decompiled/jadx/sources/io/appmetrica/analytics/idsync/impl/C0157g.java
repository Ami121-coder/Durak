package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;

/* renamed from: io.appmetrica.analytics.idsync.impl.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0157g implements ActivationBarrierCallback {
    public final /* synthetic */ h a;

    public C0157g(h hVar) {
        this.a = hVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        C0156f c0156f = this.a.f9868g;
        if (c0156f == null) {
            kotlin.jvm.internal.p.w(Application.s("\uf687"));
            c0156f = null;
        }
        c0156f.run();
    }
}
