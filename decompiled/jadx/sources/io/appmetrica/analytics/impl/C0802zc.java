package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* renamed from: io.appmetrica.analytics.impl.zc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0802zc extends J2 {
    public C0802zc(Context context, Af af, ReporterConfig reporterConfig, C0708vi c0708vi, N9 n9) {
        this(context, c0708vi, new Eh(af, new CounterConfiguration(reporterConfig), new E8(new C0587ql(LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey), Application.s("﷽"))), reporterConfig.userProfileID), n9, C0215c4.l().n(), new Qn(), new Dg(), new C0721w6(), new C0237d0(), new Je(n9));
    }

    public C0802zc(Context context, C0708vi c0708vi, Eh eh, N9 n9, C0621s6 c0621s6, Qn qn, Dg dg, C0721w6 c0721w6, C0237d0 c0237d0, Je je) {
        super(context, c0708vi, eh, n9, c0621s6, qn, dg, c0721w6, c0237d0, je);
        C0215c4.l().getClass();
    }

    @Override // io.appmetrica.analytics.impl.J2
    public final String j() {
        return Application.s("﷾");
    }
}
