package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public final class Eo implements Consumer {
    public final /* synthetic */ String a = Application.s("\uf743");

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        ((PublicLogger) obj).warning(this.a, new Object[0]);
    }
}
