package androidx.datastore.preferences.core;

import androidx.datastore.core.g;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public final class PreferenceDataStore implements g {
    private final g a;

    public PreferenceDataStore(g gVar) {
        p.i(gVar, "delegate");
        this.a = gVar;
    }

    @Override // androidx.datastore.core.g
    public Object a(l7.p pVar, e7.c cVar) {
        return this.a.a(new PreferenceDataStore$updateData$2(pVar, null), cVar);
    }

    @Override // androidx.datastore.core.g
    public kotlinx.coroutines.flow.c getData() {
        return this.a.getData();
    }
}
