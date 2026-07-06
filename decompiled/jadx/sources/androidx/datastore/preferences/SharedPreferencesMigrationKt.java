package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.migrations.SharedPreferencesMigration;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.p;
import l7.q;

/* loaded from: classes.dex */
public abstract class SharedPreferencesMigrationKt {
    private static final Set a = new LinkedHashSet();

    public static final SharedPreferencesMigration a(Context context, String str, Set set) {
        p.i(context, "context");
        p.i(str, "sharedPreferencesName");
        p.i(set, "keysToMigrate");
        return set == a ? new SharedPreferencesMigration(context, str, null, e(set), d(), 4, null) : new SharedPreferencesMigration(context, str, set, e(set), d());
    }

    public static /* synthetic */ SharedPreferencesMigration b(Context context, String str, Set set, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            set = a;
        }
        return a(context, str, set);
    }

    public static final Set c() {
        return a;
    }

    private static final q d() {
        return new SharedPreferencesMigrationKt$getMigrationFunction$1(null);
    }

    private static final l7.p e(Set set) {
        return new SharedPreferencesMigrationKt$getShouldRunMigration$1(set, null);
    }
}
