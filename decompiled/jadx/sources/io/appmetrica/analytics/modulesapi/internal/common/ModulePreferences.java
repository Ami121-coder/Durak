package io.appmetrica.analytics.modulesapi.internal.common;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public interface ModulePreferences {

    /* loaded from: classes4.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ int getInt$default(ModulePreferences modulePreferences, String str, int i4, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException(Application.s("ﺝ"));
            }
            if ((i5 & 2) != 0) {
                i4 = 0;
            }
            return modulePreferences.getInt(str, i4);
        }

        public static /* synthetic */ long getLong$default(ModulePreferences modulePreferences, String str, long j2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException(Application.s("ﺞ"));
            }
            if ((i4 & 2) != 0) {
                j2 = 0;
            }
            return modulePreferences.getLong(str, j2);
        }

        public static /* synthetic */ String getString$default(ModulePreferences modulePreferences, String str, String str2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException(Application.s("ﺟ"));
            }
            if ((i4 & 2) != 0) {
                str2 = null;
            }
            return modulePreferences.getString(str, str2);
        }
    }

    boolean getBoolean(String str, boolean z4);

    int getInt(String str, int i4);

    long getLong(String str, long j2);

    String getString(String str, String str2);

    void putBoolean(String str, boolean z4);

    void putInt(String str, int i4);

    void putLong(String str, long j2);

    void putString(String str, String str2);
}
