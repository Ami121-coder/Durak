package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Pk {
    public final wo a;

    public Pk(wo woVar) {
        this.a = woVar;
    }

    public final long a() {
        long optLong;
        wo woVar = this.a;
        synchronized (woVar) {
            optLong = woVar.a.a().optLong(Application.s("襤"), -1L);
        }
        long j2 = optLong >= 10000000000L ? 1 + optLong : 10000000000L;
        this.a.b(j2);
        return j2;
    }
}
