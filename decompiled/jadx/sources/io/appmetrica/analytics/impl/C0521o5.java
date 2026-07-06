package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* renamed from: io.appmetrica.analytics.impl.o5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0521o5 {
    public final PublicLogger a;

    public C0521o5(String str) {
        this.a = LoggerStorage.getOrCreatePublicLogger(str);
    }

    public final int a(int i4) {
        if (i4 < 100) {
            this.a.warning(Application.s("ﲪ") + i4 + Application.s("ﲫ"), new Object[0]);
            return 100;
        }
        if (i4 <= 10000) {
            return i4;
        }
        this.a.warning(Application.s("ﲬ") + i4 + Application.s("ﲭ"), new Object[0]);
        return AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND;
    }
}
