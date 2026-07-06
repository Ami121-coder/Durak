package io.appmetrica.analytics.internal;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public enum CounterConfigurationReporterType {
    MAIN(Application.s("︨")),
    MANUAL(Application.s("︪")),
    SELF_SDK(Application.s("︬")),
    COMMUTATION(Application.s("︮")),
    SELF_DIAGNOSTIC_MAIN(Application.s("︰")),
    SELF_DIAGNOSTIC_MANUAL(Application.s("︲")),
    CRASH(Application.s("︴"));

    public static final Companion Companion = new Companion(null);
    private final String a;

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final CounterConfigurationReporterType fromStringValue(String str) {
            CounterConfigurationReporterType counterConfigurationReporterType;
            CounterConfigurationReporterType[] values = CounterConfigurationReporterType.values();
            int length = values.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    counterConfigurationReporterType = null;
                    break;
                }
                counterConfigurationReporterType = values[i4];
                if (p.e(counterConfigurationReporterType.getStringValue(), str)) {
                    break;
                }
                i4++;
            }
            return counterConfigurationReporterType == null ? CounterConfigurationReporterType.MAIN : counterConfigurationReporterType;
        }
    }

    CounterConfigurationReporterType(String str) {
        this.a = str;
    }

    public static final CounterConfigurationReporterType fromStringValue(String str) {
        return Companion.fromStringValue(str);
    }

    public final String getStringValue() {
        return this.a;
    }
}
