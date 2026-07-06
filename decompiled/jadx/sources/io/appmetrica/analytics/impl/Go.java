package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class Go {
    public final ArrayList a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public PublicLogger f10167b;

    public final synchronized void a(Consumer consumer) {
        try {
            PublicLogger publicLogger = this.f10167b;
            if (publicLogger == null) {
                this.a.add(consumer);
            } else {
                consumer.consume(publicLogger);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
