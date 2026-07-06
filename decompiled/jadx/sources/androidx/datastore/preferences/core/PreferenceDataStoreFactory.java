package androidx.datastore.preferences.core;

import androidx.datastore.core.FileStorage;
import androidx.datastore.core.g;
import androidx.datastore.core.h;
import androidx.datastore.core.u;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlinx.coroutines.n0;

/* loaded from: classes.dex */
public final class PreferenceDataStoreFactory {
    public static final PreferenceDataStoreFactory a = new PreferenceDataStoreFactory();

    private PreferenceDataStoreFactory() {
    }

    public final g a(u uVar, m0.b bVar, List list, n0 n0Var) {
        p.i(uVar, "storage");
        p.i(list, "migrations");
        p.i(n0Var, "scope");
        return new PreferenceDataStore(h.a.b(uVar, bVar, list, n0Var));
    }

    public final g b(m0.b bVar, List list, n0 n0Var, final l7.a aVar) {
        p.i(list, "migrations");
        p.i(n0Var, "scope");
        p.i(aVar, "produceFile");
        return new PreferenceDataStore(a(new FileStorage(e.a, null, new l7.a() { // from class: androidx.datastore.preferences.core.PreferenceDataStoreFactory$create$delegate$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final File m7invoke() {
                File file = (File) aVar.invoke();
                if (p.e(j7.e.r(file), "preferences_pb")) {
                    File absoluteFile = file.getAbsoluteFile();
                    p.h(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            }
        }, 2, null), bVar, list, n0Var));
    }
}
