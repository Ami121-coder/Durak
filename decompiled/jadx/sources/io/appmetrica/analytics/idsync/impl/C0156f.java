package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.idsync.impl.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0156f extends SafeRunnable {
    public final /* synthetic */ h a;

    public C0156f(h hVar) {
        this.a = hVar;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        IdSyncConfig idSyncConfig;
        if (this.a.f9867f && (idSyncConfig = this.a.f9866e) != null) {
            this.a.getClass();
            if (h.a(idSyncConfig)) {
                List<RequestConfig> requests = idSyncConfig.getRequests();
                h hVar = this.a;
                Iterator<T> it = requests.iterator();
                while (it.hasNext()) {
                    hVar.f9865d.a((RequestConfig) it.next());
                }
                h hVar2 = this.a;
                IHandlerExecutor iHandlerExecutor = hVar2.f9864c;
                C0156f c0156f = hVar2.f9868g;
                if (c0156f == null) {
                    kotlin.jvm.internal.p.w(Application.s("\uf686"));
                    c0156f = null;
                }
                iHandlerExecutor.executeDelayed(c0156f, this.a.f9863b);
            }
        }
    }
}
