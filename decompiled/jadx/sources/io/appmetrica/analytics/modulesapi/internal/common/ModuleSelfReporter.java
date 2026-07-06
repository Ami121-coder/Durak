package io.appmetrica.analytics.modulesapi.internal.common;

import com.google.android.play.core.common.Application;
import java.util.Map;

/* loaded from: classes4.dex */
public interface ModuleSelfReporter {

    /* loaded from: classes4.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void reportError$default(ModuleSelfReporter moduleSelfReporter, String str, String str2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException(Application.s("ﺠ"));
            }
            if ((i4 & 2) != 0) {
                str2 = null;
            }
            moduleSelfReporter.reportError(str, str2);
        }

        public static /* synthetic */ void reportError$default(ModuleSelfReporter moduleSelfReporter, String str, Throwable th, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException(Application.s("ﺠ"));
            }
            if ((i4 & 2) != 0) {
                th = null;
            }
            moduleSelfReporter.reportError(str, th);
        }
    }

    void reportError(String str, String str2);

    void reportError(String str, Throwable th);

    void reportEvent(int i4, String str, String str2);

    void reportEvent(String str);

    void reportEvent(String str, String str2);

    void reportEvent(String str, Map<String, ? extends Object> map);
}
