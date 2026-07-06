package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* loaded from: classes4.dex */
public final class G4 extends Eh {
    public G4(Af af) {
        super(af, new CounterConfiguration(), new E8(new C0587ql(LoggerStorage.getMainPublicOrAnonymousLogger(), Application.s("\uf75e"))));
        b().setReporterType(CounterConfigurationReporterType.COMMUTATION);
    }

    @Override // io.appmetrica.analytics.impl.Eh
    public final boolean f() {
        return true;
    }
}
