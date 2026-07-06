package androidx.datastore.preferences;

import a7.r;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.w1;
import l7.l;

/* loaded from: classes.dex */
public abstract class PreferenceDataStoreDelegateKt {
    public static final o7.c a(String str, m0.b bVar, l lVar, n0 n0Var) {
        p.i(str, "name");
        p.i(lVar, "produceMigrations");
        p.i(n0Var, "scope");
        return new PreferenceDataStoreSingletonDelegate(str, bVar, lVar, n0Var);
    }

    public static /* synthetic */ o7.c b(String str, m0.b bVar, l lVar, n0 n0Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            bVar = null;
        }
        if ((i4 & 4) != 0) {
            lVar = new l() { // from class: androidx.datastore.preferences.PreferenceDataStoreDelegateKt$preferencesDataStore$1
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final List invoke(Context context) {
                    p.i(context, "it");
                    return r.j();
                }
            };
        }
        if ((i4 & 8) != 0) {
            n0Var = o0.a(a1.b().plus(p2.b((w1) null, 1, (Object) null)));
        }
        return a(str, bVar, lVar, n0Var);
    }
}
