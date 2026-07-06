package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.g;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlinx.coroutines.n0;
import l7.l;
import s7.j;

/* loaded from: classes.dex */
public final class PreferenceDataStoreSingletonDelegate implements o7.c {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final m0.b f4865b;

    /* renamed from: c, reason: collision with root package name */
    private final l f4866c;

    /* renamed from: d, reason: collision with root package name */
    private final n0 f4867d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f4868e;

    /* renamed from: f, reason: collision with root package name */
    private volatile g f4869f;

    public PreferenceDataStoreSingletonDelegate(String str, m0.b bVar, l lVar, n0 n0Var) {
        p.i(str, "name");
        p.i(lVar, "produceMigrations");
        p.i(n0Var, "scope");
        this.a = str;
        this.f4865b = bVar;
        this.f4866c = lVar;
        this.f4867d = n0Var;
        this.f4868e = new Object();
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g getValue(Context context, j jVar) {
        g gVar;
        p.i(context, "thisRef");
        p.i(jVar, "property");
        g gVar2 = this.f4869f;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (this.f4868e) {
            try {
                if (this.f4869f == null) {
                    final Context applicationContext = context.getApplicationContext();
                    PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.a;
                    m0.b bVar = this.f4865b;
                    l lVar = this.f4866c;
                    p.h(applicationContext, "applicationContext");
                    this.f4869f = preferenceDataStoreFactory.b(bVar, (List) lVar.invoke(applicationContext), this.f4867d, new l7.a() { // from class: androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$getValue$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
                        public final File m6invoke() {
                            String str;
                            Context context2 = applicationContext;
                            p.h(context2, "applicationContext");
                            str = this.a;
                            return a.a(context2, str);
                        }
                    });
                }
                gVar = this.f4869f;
                p.f(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }
}
